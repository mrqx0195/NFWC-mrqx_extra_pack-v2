package net.mrqx.nfwc.mrqxextrapack.elementalinjury;

import dev.shadowsoffire.attributeslib.api.ALObjects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.IElementalInjuryData;
import net.mrqx.nfwc.mrqxextrapack.entity.ai.NervousImpairmentStunGoal;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * 神经损伤（Nervous Impairment）。
 * <p>
 * <b>爆发效果</b>：
 * <ul>
 *   <li>立刻造成 20 点伤害（10 颗心）。</li>
 *   <li>清除目标的所有仇恨目标（{@code setLastHurtByMob(null)} 等）。</li>
 *   <li>清除 Brain 中的所有记忆（怪物将停止当前 AI 行为）。</li>
 *   <li>重置玩家的攻击冷却进度条。</li>
 *   <li>为生物添加 {@link net.mrqx.nfwc.mrqxextrapack.entity.ai.NervousImpairmentStunGoal 眩晕 AI}，使其无法行动。</li>
 *   <li>对以下属性施加 {@link AttributeModifier.Operation#MULTIPLY_TOTAL -100%} 修正：
 *     <ul>
 *       <li>攻击速度（{@link net.minecraft.world.entity.ai.attributes.Attributes#ATTACK_SPEED ATTACK_SPEED}）</li>
 *       <li>移动速度（{@link net.minecraft.world.entity.ai.attributes.Attributes#MOVEMENT_SPEED MOVEMENT_SPEED}）</li>
 *       <li>飞行速度（{@link net.minecraft.world.entity.ai.attributes.Attributes#FLYING_SPEED FLYING_SPEED}）</li>
 *       <li>索敌范围（{@link net.minecraft.world.entity.ai.attributes.Attributes#FOLLOW_RANGE FOLLOW_RANGE}）</li>
 *       <li>游泳速度（{@link net.minecraftforge.common.ForgeMod#SWIM_SPEED SWIM_SPEED}）</li>
 *       <li>拉弓速度（{@link dev.shadowsoffire.attributeslib.api.ALObjects.Attributes#DRAW_SPEED DRAW_SPEED}）</li>
 *       <li>挖掘速度（{@link dev.shadowsoffire.attributeslib.api.ALObjects.Attributes#MINING_SPEED MINING_SPEED}）</li>
 *     </ul>
 *   </li>
 * </ul>
 * <p>
 * 爆发结束后，上述所有属性修正均被移除，目标恢复正常。
 * <p>
 * <b>冷却时间</b>：10 秒。
 */
@Mod.EventBusSubscriber
public final class NervousImpairment extends ElementalInjury {
    public static final UUID NERVOUS_IMPAIRMENT_ATTACK_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "attack_speed").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_MOVEMENT_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "movement_speed").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_FLYING_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "flying_speed").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_FOLLOW_RANGE_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "follow_range").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_SWIM_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "swim_speed").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_DRAW_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "draw_speed").getBytes());
    public static final UUID NERVOUS_IMPAIRMENT_MINING_SPEED_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + NervousImpairment.class.getName() + "." + "mining_speed").getBytes());
    
    @Override
    public void onBurst(LivingEntity livingEntity) {
        ElementalInjury.causeElementInjuryDamage(livingEntity, 20);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onEntityJoinWorldEvent(EntityJoinLevelEvent event) {
        if (!(event.getEntity() instanceof Mob entity)) {
            return;
        }
        
        entity.goalSelector.addGoal(-1, new NervousImpairmentStunGoal(entity));
    }
    
    @SuppressWarnings("DataFlowIssue")
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onLivingTickEvent(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide || entity.tickCount % 2 != 0) {
            return;
        }
        
        Optional<IElementalInjuryData> elementalInjuryData = entity.getCapability(ElementalInjuryDataCapabilityProvider.ELEMENTAL_INJURY_DATA)
            .filter(data -> data.isBurstCooldown() && Objects.equals(data.getBurstTriggerInjury(), MrqxElementalInjuries.NERVOUS_IMPAIRMENT.get()));
        
        AttributeModifier modifier;
        AttributeInstance attribute;
        if (elementalInjuryData.isPresent()) {
            entity.setLastHurtByMob(null);
            entity.setLastHurtMob(null);
            entity.setLastHurtByPlayer(null);
            entity.getBrain().clearMemories();
            if (entity instanceof Player player) {
                player.resetAttackStrengthTicker();
            }
            
            attribute = entity.getAttribute(Attributes.ATTACK_SPEED);
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_ATTACK_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_ATTACK_SPEED_MODIFIER_UUID,
                    "NervousImpairment AttackSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(Attributes.MOVEMENT_SPEED);
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_MOVEMENT_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_MOVEMENT_SPEED_MODIFIER_UUID,
                    "NervousImpairment MovementSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(Attributes.FLYING_SPEED);
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_FLYING_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_FLYING_SPEED_MODIFIER_UUID,
                    "NervousImpairment FlyingSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(Attributes.FOLLOW_RANGE);
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_FOLLOW_RANGE_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_FOLLOW_RANGE_MODIFIER_UUID,
                    "NervousImpairment FollowRange Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(ForgeMod.SWIM_SPEED.get());
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_SWIM_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_SWIM_SPEED_MODIFIER_UUID,
                    "NervousImpairment SwimSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(ALObjects.Attributes.DRAW_SPEED.get());
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_DRAW_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_DRAW_SPEED_MODIFIER_UUID,
                    "NervousImpairment DrawSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
            attribute = entity.getAttribute(ALObjects.Attributes.MINING_SPEED.get());
            if (attribute != null && attribute.getModifier(NERVOUS_IMPAIRMENT_MINING_SPEED_MODIFIER_UUID) == null) {
                modifier = new AttributeModifier(NERVOUS_IMPAIRMENT_MINING_SPEED_MODIFIER_UUID,
                    "NervousImpairment MiningSpeed Modifier", -1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                attribute.addPermanentModifier(modifier);
            }
        } else {
            attribute = entity.getAttribute(Attributes.ATTACK_SPEED);
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_ATTACK_SPEED_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(Attributes.MOVEMENT_SPEED);
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_MOVEMENT_SPEED_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(Attributes.FLYING_SPEED);
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_FLYING_SPEED_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(Attributes.FOLLOW_RANGE);
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_FOLLOW_RANGE_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(ForgeMod.SWIM_SPEED.get());
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_SWIM_SPEED_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(ALObjects.Attributes.DRAW_SPEED.get());
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_DRAW_SPEED_MODIFIER_UUID);
            }
            attribute = entity.getAttribute(ALObjects.Attributes.MINING_SPEED.get());
            if (attribute != null) {
                attribute.removeModifier(NERVOUS_IMPAIRMENT_MINING_SPEED_MODIFIER_UUID);
            }
        }
    }
}
