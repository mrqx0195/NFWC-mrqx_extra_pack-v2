package net.mrqx.nfwc.mrqxextrapack.block.blockentity;

import com.github.elenterius.biomancy.block.ownable.OwnableBlockEntity;
import net.kai_nulled.potioncore.effects.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.MultifaceSpreader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.network.PacketDistributor;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.ISeabornData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornSkill;
import net.mrqx.nfwc.mrqxextrapack.data.other.MrqxDamageTypes;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.ElementalInjury;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorExperienceOrb;
import net.mrqx.nfwc.mrqxextrapack.network.NetherseaBrandDetectionEntityMessage;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import net.mrqx.nfwc.mrqxextrapack.util.DamageUtils;
import net.mrqx.nfwc.mrqxextrapack.util.ModelUtils;
import net.tigereye.chestcavity.interfaces.CCStatusEffectInstance;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BlockEntityNetherseaBrand extends OwnableBlockEntity {
    protected float nutrition = 0;
    @Nullable
    protected ISeabornData cachedSeabornData;
    @Nullable
    protected Entity cachedOwner;
    protected long tickCount = 0;
    protected long lastCacheTick = -1;
    
    protected BlockEntityNetherseaBrand(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }
    
    public BlockEntityNetherseaBrand(BlockPos pos, BlockState state) {
        this(MrqxBlocks.NETHERSEA_BRAND_BLOCK_ENTITY.get(), pos, state);
    }
    
    public static void tick(Level level, BlockPos pos, BlockState state, BlockEntityNetherseaBrand blockEntity) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        blockEntity.tickCount++;
        Entity owner = getOwnerAndCacheSeabornData(blockEntity, serverLevel);
        if (owner == null) {
            return;
        }
        ISeabornData seabornData = blockEntity.cachedSeabornData;
        if (seabornData == null) {
            return;
        }
        seabornData.clearAndAddNetherseaBrandCount();
        
        /* —————————— 增殖策略 —————————— */
        boolean strongActive = seabornData.isSkillActive(SeabornSkill.PROLIFERATION_STRONG_ACTIVE);
        boolean activeProliferation = seabornData.isSkillActive(SeabornSkill.PROLIFERATION_WEAK_ACTIVE) || strongActive;
        RandomSource random = serverLevel.random;
        
        if (seabornData.isSkillActive(SeabornSkill.PROLIFERATION_PASSIVE) || activeProliferation) {
            int proliferationLevel = seabornData.getSkillLevel(SeabornSkill.EVOLUTION_PROLIFERATION) * seabornData.getSkillLevel(SeabornSkill.EVOLUTION_STRATEGY);
            if (activeProliferation) {
                blockEntity.nutrition += 0.001f * proliferationLevel * (strongActive ? 2 : 1);
            }
            if (activeProliferation || blockEntity.nutrition > 1) {
                float nutritionCost = 2f / proliferationLevel;
                BlockPos ownerPos = owner.getOnPos();
                if (blockEntity.nutrition >= (activeProliferation ? strongActive ? 1 : 3 : 10)
                    && ((blockEntity.nutrition >= nutritionCost * 2 && random.nextFloat() < 0.05 * proliferationLevel && (strongActive || pos.distSqr(ownerPos) <= 64))
                    || (activeProliferation && blockEntity.nutrition >= nutritionCost))) {
                    blockEntity.nutrition -= nutritionCost;
                    MultifaceSpreader spreader = MrqxBlocks.NETHERSEA_BRAND.get().netherseaBrandSpreader;
                    if (strongActive) {
                        long count = spreader.spreadAll(state, level, pos, false);
                        if (count <= 0) {
                            shareNutrition(pos, serverLevel, nutritionCost);
                        }
                    } else {
                        Optional<MultifaceSpreader.SpreadPos> spreadPos = spreader.spreadFromRandomFaceTowardRandomDirection(state, level, pos, random);
                        if (spreadPos.isEmpty()) {
                            shareNutrition(pos, serverLevel, nutritionCost);
                        }
                    }
                }
            }
        } else if (blockEntity.nutrition > 10) {
            float nutritionCost = 2f / Mth.sqrt(blockEntity.nutrition);
            blockEntity.nutrition -= nutritionCost;
            shareNutrition(pos, serverLevel, nutritionCost);
        }
    }
    
    public static void onEntityCollisionTick(ServerLevel level, BlockPos pos, BlockEntityNetherseaBrand blockEntity, LivingEntity entity) {
        LivingEntity livingOwner = null;
        Entity owner = getOwnerAndCacheSeabornData(blockEntity, level);
        if (owner == null) {
            return;
        }
        if (entity.equals(owner)) {
            livingOwner = entity;
        } else {
            LivingEntity tempEntity = entity;
            while (tempEntity instanceof OwnableEntity ownableEntity) {
                if (owner.equals(ownableEntity.getOwner())) {
                    livingOwner = entity;
                    break;
                } else if (ownableEntity.getOwner() != null) {
                    tempEntity = ownableEntity.getOwner();
                } else {
                    break;
                }
            }
        }
        ISeabornData seabornData = blockEntity.cachedSeabornData;
        if (seabornData == null) {
            return;
        }
        if (livingOwner != null) {
            /* —————————— 保护策略 —————————— */
            if (blockEntity.nutrition > 1) {
                int protectionLevel = seabornData.getSkillLevel(SeabornSkill.EVOLUTION_PROTECTION);
                boolean advanceEffect = protectionLevel >= 3;
                final boolean[] costNutrition = {false};
                if (livingOwner instanceof Player player) {
                    FoodData foodData = player.getFoodData();
                    if (seabornData.isSkillActive(SeabornSkill.PROTECTION_NOURISH) && foodData.getFoodLevel() < 20) {
                        costNutrition[0] = true;
                        foodData.eat(protectionLevel * seabornData.getSkillLevel(SeabornSkill.EVOLUTION_STRATEGY), advanceEffect ? 0.25f : 0);
                    }
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_GUARD) && (!livingOwner.hasEffect(MobEffects.DAMAGE_RESISTANCE) && !livingOwner.hasEffect(MrqxMobEffects.NETHERSEA_BRAND_ALL_DAMAGE_PROTECTION.get()))) {
                    costNutrition[0] = true;
                    livingOwner.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE,
                        100, protectionLevel - 1, true, false, true));
                    if (advanceEffect) {
                        livingOwner.addEffect(new MobEffectInstance(MrqxMobEffects.NETHERSEA_BRAND_ALL_DAMAGE_PROTECTION.get(),
                            100, protectionLevel - 2, true, false, true));
                    }
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_RESIST)) {
                    livingOwner.getActiveEffects().forEach(effect -> {
                        if (effect.getEffect().getCategory().equals(MobEffectCategory.HARMFUL)) {
                            costNutrition[0] = true;
                            ((CCStatusEffectInstance) effect).CC_setDuration(effect.getDuration() - (protectionLevel - 2));
                        }
                    });
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_SPEED)) {
                    costNutrition[0] = true;
                    livingOwner.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,
                        100, protectionLevel - 2, true, false, true));
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_POWER)) {
                    costNutrition[0] = true;
                    livingOwner.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST,
                        100, protectionLevel - 2, true, false, true));
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_CLIMB)) {
                    costNutrition[0] = true;
                    livingOwner.addEffect(new MobEffectInstance(ModEffects.CLIMB.get(),
                        100, protectionLevel - 2, true, false, true));
                }
                if (seabornData.isSkillActive(SeabornSkill.PROTECTION_HEAL) && livingOwner.getHealth() < livingOwner.getMaxHealth()) {
                    costNutrition[0] = true;
                    livingOwner.setHealth(livingOwner.getHealth() + protectionLevel - 3);
                }
                if (costNutrition[0]) {
                    blockEntity.nutrition -= 1;
                }
            }
        } else {
            /* —————————— 防御策略 —————————— */
            if (seabornData.isSkillActive(SeabornSkill.DEFENSE_THORNS)) {
                int defenseLevel = seabornData.getSkillLevel(SeabornSkill.EVOLUTION_DEFENSE);
                int baseDamage = defenseLevel * 2 * seabornData.getSkillLevel(SeabornSkill.EVOLUTION_STRATEGY);
                DamageSource damageSource = new DamageSource(DamageUtils.getDamageTypeHolder(level, MrqxDamageTypes.NETHERSEA_BRAND_THORNS),
                    blockEntity.getBlockState().getShape(level, pos).closestPointTo(entity.position()).orElse(pos.getCenter()));
                float preHealth = entity.getHealth();
                if (entity.hurt(damageSource, baseDamage)) {
                    float finalDamage = preHealth - entity.getHealth();
                    float nutritionAddition = finalDamage / 5;
                    int defenseLevelAmplifier = defenseLevel - 2;
                    float elementalInjuryAmount = baseDamage * defenseLevelAmplifier * 2;
                    
                    if (finalDamage > 0) {
                        blockEntity.nutrition += nutritionAddition * (defenseLevelAmplifier + 1);
                    }
                    
                    if (seabornData.isSkillActive(SeabornSkill.WEAKEN_SLOWDOWN)) {
                        entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN,
                            100, defenseLevelAmplifier, true, false, true));
                    }
                    if (seabornData.isSkillActive(SeabornSkill.WEAKEN_WEAK)) {
                        entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS,
                            100, defenseLevelAmplifier, true, false, true));
                    }
                    
                    if (seabornData.isSkillActive(SeabornSkill.DAMAGE_CORROSION)
                        && seabornData.isSkillActive(SeabornSkill.DAMAGE_NERVOUS)) {
                        elementalInjuryAmount *= 2;
                        if (level.random.nextBoolean()) {
                            ElementalInjury.causeElementalDamage(entity, MrqxElementalInjuries.CORROSION_DAMAGE.get(), elementalInjuryAmount, null);
                        } else {
                            ElementalInjury.causeElementalDamage(entity, MrqxElementalInjuries.NERVOUS_IMPAIRMENT.get(), elementalInjuryAmount, null);
                        }
                    } else if (seabornData.isSkillActive(SeabornSkill.DAMAGE_CORROSION)) {
                        ElementalInjury.causeElementalDamage(entity, MrqxElementalInjuries.CORROSION_DAMAGE.get(), elementalInjuryAmount, null);
                    } else if (seabornData.isSkillActive(SeabornSkill.DAMAGE_NERVOUS)) {
                        ElementalInjury.causeElementalDamage(entity, MrqxElementalInjuries.NERVOUS_IMPAIRMENT.get(), elementalInjuryAmount, null);
                    }
                    
                    if (seabornData.isSkillActive(SeabornSkill.PROLIFERATION_PARASITE)) {
                        entity.addEffect(new MobEffectInstance(MrqxMobEffects.NETHERSEA_BRAND_PARASITE.get(), 100,
                            seabornData.isSkillActive(SeabornSkill.DEFENSE_PERSISTENT_INFECTION)
                                ? defenseLevel
                                : 0,
                            true, false, true));
                    }
                }
            }
            if (seabornData.isSkillActive(SeabornSkill.DETECTION_ENTITY) && blockEntity.tickCount % 10 == 0 && owner instanceof ServerPlayer serverPlayer) {
                NetworkManager.INSTANCE.send(PacketDistributor.PLAYER.with(() -> serverPlayer), new NetherseaBrandDetectionEntityMessage(entity.getId()));
            }
        }
    }
    
    public static void onExperienceOrbCollisionTick(ServerLevel level, BlockEntityNetherseaBrand blockEntity, ExperienceOrb orb) {
        getOwnerAndCacheSeabornData(blockEntity, level);
        ISeabornData seabornData = blockEntity.cachedSeabornData;
        if (seabornData == null || !(orb instanceof AccessorExperienceOrb accessor)) {
            return;
        }
        blockEntity.nutrition += orb.value;
        accessor.setCount(accessor.getCount() - 1);
        if (accessor.getCount() == 0) {
            orb.discard();
        }
    }
    
    public static @Nullable Entity getOwnerAndCacheSeabornData(BlockEntityNetherseaBrand blockEntity, ServerLevel serverLevel) {
        if (blockEntity.tickCount == blockEntity.lastCacheTick) {
            return blockEntity.cachedOwner;
        }
        
        Entity entity = null;
        Optional<UUID> optionalUUID = blockEntity.getOptionalOwnerUUID();
        if (optionalUUID.isPresent()) {
            UUID ownerUUID = optionalUUID.get();
            entity = serverLevel.getEntity(ownerUUID);
            if (entity != null) {
                entity.getCapability(SeabornDataCapabilityProvider.SEABORN_DATA).ifPresent(data -> {
                    if (!data.equals(blockEntity.cachedSeabornData)) {
                        blockEntity.cachedSeabornData = data;
                    }
                });
            }
        } else {
            serverLevel.removeBlock(blockEntity.getBlockPos(), false);
        }
        blockEntity.cachedOwner = entity;
        blockEntity.lastCacheTick = blockEntity.tickCount;
        return entity;
    }
    
    public static void shareNutrition(BlockPos pos, ServerLevel serverLevel, float sharedNutrition) {
        if (!(serverLevel.getBlockEntity(pos) instanceof BlockEntityNetherseaBrand self)) {
            return;
        }
        List<BlockEntityNetherseaBrand> neighbors = new ArrayList<>(6);
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = pos.relative(direction);
            if (!serverLevel.getBlockState(neighborPos).is(MrqxBlocks.NETHERSEA_BRAND.get())) {
                continue;
            }
            if (serverLevel.getBlockEntity(neighborPos) instanceof BlockEntityNetherseaBrand neighbor
                && self.nutrition > neighbor.nutrition) {
                neighbors.add(neighbor);
            }
        }
        int size = neighbors.size();
        if (size == 0) {
            return;
        }
        float nutrition = sharedNutrition - size * 0.1f;
        if (nutrition <= 0) {
            return;
        }
        float share = nutrition / size;
        for (BlockEntityNetherseaBrand neighbor : neighbors) {
            neighbor.nutrition += share;
        }
    }
    
    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putFloat("nutrition", this.nutrition);
    }
    
    @Override
    protected void saveForSyncToClient(CompoundTag tag) {
        super.saveForSyncToClient(tag);
        tag.putFloat("nutrition", this.nutrition);
    }
    
    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        if (tag.contains("nutrition")) {
            this.nutrition = tag.getFloat("nutrition");
        }
    }
    
    @Override
    public ModelData getModelData() {
        return ModelData.builder()
            .with(ModelUtils.POS_PROPERTY, this.getBlockPos())
            .build();
    }
}
