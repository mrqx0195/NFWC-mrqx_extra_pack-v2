package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockCollisions;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import net.mrqx.nfwc.mrqxextrapack.block.NetherseaBrandCollisionContext;
import net.mrqx.nfwc.mrqxextrapack.block.blockentity.BlockEntityNetherseaBrand;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.IElementalInjuryData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.ISeabornData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.data.other.MrqxDamageTypes;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorBlockCollisions;
import net.mrqx.nfwc.mrqxextrapack.network.ElementalInjurySyncMessage;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.network.SeabornSyncMessage;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxCustomStat;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import net.mrqx.nfwc.mrqxextrapack.util.DamageUtils;
import net.mrqx.nfwc.mrqxextrapack.util.EntityUtils;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

@Mod.EventBusSubscriber
public final class TickHandler {
    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        Level level = entity.level();
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        chestCavityTick(entity);
        seabornTick(serverLevel, entity);
        elementalInjuryTick(entity);
        fluidTick(entity);
    }
    
    public static void fluidTick(LivingEntity entity) {
        if (!entity.isSpectator()) {
            if (entity.tickCount % 5 == 0) {
                if (entity.isInFluidType(MrqxFluids.HEALING_ADDITIVE_TYPE.get())) {
                    entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1));
                }
            }
        }
    }
    
    private static void elementalInjuryTick(LivingEntity entity) {
        entity.getCapability(ElementalInjuryDataCapabilityProvider.ELEMENTAL_INJURY_DATA).ifPresent(data -> {
            data.tick(entity);
            if (data.isDirty()) {
                CompoundTag tag = IElementalInjuryData.serializeNBT(data);
                ElementalInjurySyncMessage msg = new ElementalInjurySyncMessage(entity.getId(), tag);
                NetworkManager.INSTANCE.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), msg);
                if (entity instanceof ServerPlayer serverPlayer) {
                    NetworkManager.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), msg);
                }
                data.setDirty(false);
            }
        });
    }
    
    private static void seabornTick(ServerLevel serverLevel, LivingEntity entity) {
        entity.getCapability(SeabornDataCapabilityProvider.SEABORN_DATA).ifPresent(data -> {
            data.tick(entity);
            if (entity instanceof ServerPlayer serverPlayer) {
                if (data.isDirty()) {
                    CompoundTag tag = ISeabornData.serializeNBT(data);
                    SeabornSyncMessage msg = new SeabornSyncMessage(entity.getId(), tag);
                    NetworkManager.INSTANCE.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), msg);
                    NetworkManager.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), msg);
                    data.setDirty(false);
                }
                serverPlayer.getStats().setValue(serverPlayer, Stats.CUSTOM.get(MrqxCustomStat.NETHERSEA_BRAND_COUNT), data.getNetherseaBrandCount());
            }
            data.setPrepareToClearNetherseaBrandCount(true);
        });
        BlockCollisions<BlockPos.MutableBlockPos> collisions = new BlockCollisions<>(serverLevel, entity, entity.getBoundingBox().inflate(0.1), false, (blockPos, voxelShape) -> blockPos);
        ((AccessorBlockCollisions) collisions).setContext(new NetherseaBrandCollisionContext(entity));
        collisions.forEachRemaining(blockPos -> {
            if (serverLevel.getBlockEntity(blockPos) instanceof BlockEntityNetherseaBrand netherseaBrand) {
                BlockEntityNetherseaBrand.onEntityCollisionTick(serverLevel, blockPos, netherseaBrand, entity);
            }
        });
        MobEffectInstance effect = entity.getEffect(MrqxMobEffects.NETHERSEA_BRAND_PARASITE.get());
        if (effect != null && effect.getAmplifier() >= 1) {
            DamageSource damageSource = new DamageSource(DamageUtils.getDamageTypeHolder(serverLevel, MrqxDamageTypes.NETHERSEA_BRAND_THORNS));
            entity.hurt(damageSource, effect.getAmplifier() / 2f);
        }
    }
    
    public static void chestCavityTick(LivingEntity entity) {
        if (!(entity instanceof ChestCavityEntity ccEntity)) {
            return;
        }
        ChestCavityInstance cc = ccEntity.getChestCavityInstance();
        
        tickHydroallergenic(entity, cc);
        tickHydrophobia(entity, cc);
    }
    
    public static void tickHydroallergenic(LivingEntity entity, ChestCavityInstance cc) {
        if (!entity.level().isClientSide()) {
            float hydroallergy = cc.getOrganScore(MrqxOrganScores.HYDROALLERGENIC);
            if (hydroallergy > 0.0F) {
                MobEffect effect = MrqxMobEffects.WATER_VULNERABILITY.get();
                if (!entity.hasEffect(effect)) {
                    if (entity.isInWaterOrBubble()) {
                        entity.hurt(entity.damageSources().magic(), 10.0F);
                        entity.addEffect(new MobEffectInstance(effect, (int) (260.0F / hydroallergy), 0, false, false, true));
                        
                    } else if (entity.isInWaterOrRain()) {
                        entity.hurt(entity.damageSources().magic(), 1.0F);
                        entity.addEffect(new MobEffectInstance(effect, (int) (260.0F / hydroallergy), 0, false, false, true));
                    }
                }
            }
        }
    }
    
    public static void tickHydrophobia(LivingEntity entity, ChestCavityInstance cc) {
        float hydrophobia = cc.getOrganScore(MrqxOrganScores.HYDROPHOBIA);
        if (hydrophobia > 0.0F && cc.getChestCavityType().getDefaultOrganScore(MrqxOrganScores.HYDROPHOBIA) == 0.0F && entity.isInWaterOrRain()) {
            EntityUtils.teleportRandomly(entity, hydrophobia * 32.0F);
        }
    }
}
