package net.mrqx.nfwc.mrqxextrapack.event.handler.organ;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;
import net.mrqx.nfwc.mrqxextrapack.network.ChestCavitySyncMessage;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.organ.paper.OrganDivinePen;
import net.mrqx.nfwc.mrqxextrapack.organ.paper.OrganQuillPen;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import net.mrqx.nfwc.mrqxextrapack.util.QuestUtils;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.ChestCavityInventory;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;
import net.yorunina.maa.compat.kubejs.MAAUtils;

import java.util.Optional;

@Mod.EventBusSubscriber
public final class OrganTickHandler {
    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (!entity.level().isClientSide) {
            Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(entity);
            chestCavityEntity.ifPresent(ccEntity -> {
                ChestCavityInventory inventory = ChestCavityUtils.getChestCavityInventory(ccEntity);
                ChestCavityInstance chestCavity = ccEntity.getChestCavityInstance();
                for (int i = 0; i < inventory.getMaxStackSize(); i++) {
                    ItemStack organ = inventory.getItem(i);
                    if (organ.is(MrqxItems.QUILL_PEN.get())) {
                        MobEffectInstance effect = entity.getEffect(MrqxMobEffects.LOSE_COLOR.get());
                        if (organ.getDamageValue() != 0 && effect != null) {
                            if (organ.getDamageValue() != organ.getMaxDamage()) {
                                ItemStack newOrgan = organ.copy();
                                newOrgan.setDamageValue(newOrgan.getDamageValue() + 1);
                                ChestCavityUtils.setChestCavityOrgan(null, chestCavity, newOrgan,
                                    i, chestCavity.getInventoryTypeData().getSlotType(i), true);
                                float damage = (1 - (float) effect.getDuration() / OrganQuillPen.LOSE_COLOR_CHALLENGE_DURATION) * 0.01F * entity.getMaxHealth();
                                if (entity.hasEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get())) {
                                    damage *= 0.5f;
                                }
                                entity.setHealth(entity.getHealth() - damage);
                                if (organ.getDamageValue() == organ.getMaxDamage() - 10) {
                                    entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 20, 0, true, false));
                                }
                                if (entity.getHealth() < 0) {
                                    organ.setDamageValue(0);
                                    entity.removeEffect(MrqxMobEffects.LOSE_COLOR.get());
                                }
                            } else {
                                ChestCavityUtils.setChestCavityOrgan(null, chestCavity, ItemStack.EMPTY,
                                    i, chestCavity.getInventoryTypeData().getSlotType(i), true);
                                chestCavity.setInventoryType(OrganDivinePen.DESIGNER_CC_INV_TYPE);
                                ChestCavityUtils.setChestCavityOrgan(null, chestCavity, MrqxItems.DIVINE_PEN.get().getDefaultInstance(),
                                    OrganDivinePen.DESIGNER_CHEST_PEN_SLOT_INDEX, chestCavity.getInventoryTypeData().getSlotType(OrganDivinePen.DESIGNER_CHEST_PEN_SLOT_INDEX), true);
                                if (entity instanceof ServerPlayer serverPlayer) {
                                    MAAUtils.INSTANCE.onKubeTaskFinish("mrqx_extra_pack:designer_cc_convert", serverPlayer, QuestUtils::finishTask);
                                }
                                entity.removeEffect(MrqxMobEffects.LOSE_COLOR.get());
                                entity.addEffect(new MobEffectInstance(MobEffects.HEAL, 10, 10, true, false));
                                entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 10, 10, true, false));
                            }
                        } else {
                            organ.setDamageValue(0);
                            entity.removeEffect(MrqxMobEffects.LOSE_COLOR.get());
                        }
                    }
                }
            });
        }
    }
    
    @SubscribeEvent
    public static void onPlayerTickEvent(TickEvent.PlayerTickEvent event) {
        Player entity = event.player;
        if (!entity.level().isClientSide) {
            Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(entity);
            chestCavityEntity.ifPresent(ccEntity -> {
                ChestCavityInstance chestCavity = ccEntity.getChestCavityInstance();
                if (entity instanceof ServerPlayer serverPlayer) {
                    CompoundTag tag = new CompoundTag();
                    chestCavity.toTag(tag, entity);
                    ChestCavitySyncMessage message = new ChestCavitySyncMessage(tag);
                    NetworkManager.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), message);
                }
            });
        }
    }
}
