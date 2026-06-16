package net.mrqx.nfwc.mrqxextrapack.elementalinjury;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

import java.util.UUID;

/**
 * 侵蚀损伤（Corrosion Damage）。
 * <p>
 * <b>爆发效果</b>：
 * <ul>
 *   <li>立刻造成 18 点伤害（9 颗心）。</li>
 *   <li>每次爆发为目标施加 {@link AttributeModifier.Operation#ADDITION -2.4 点} 护甲降低修正（每 2 点护甲 = 1 个护甲图标）。</li>
 *   <li>该修正会<b>叠加累积</b>：每次爆发在前一次的基础上继续降低护甲。</li>
 *   <li>该修正为永久性，不会自动恢复。</li>
 * </ul>
 * <p>
 * <b>冷却时间</b>：8 秒。
 */
public final class CorrosionDamage extends ElementalInjury {
    public static final UUID CORROSION_DAMAGE_ARMOR_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + CorrosionDamage.class.getName() + "." + "armor").getBytes());
    
    @Override
    public void onBurst(LivingEntity livingEntity) {
        ElementalInjury.causeElementInjuryDamage(livingEntity, 18);
        AttributeInstance attribute = livingEntity.getAttribute(Attributes.ARMOR);
        if (attribute != null) {
            double amount = -2.4;
            AttributeModifier modifier = attribute.getModifier(CORROSION_DAMAGE_ARMOR_MODIFIER_UUID);
            if (modifier != null) {
                amount += modifier.getAmount();
                attribute.removeModifier(CORROSION_DAMAGE_ARMOR_MODIFIER_UUID);
            }
            modifier = new AttributeModifier(CORROSION_DAMAGE_ARMOR_MODIFIER_UUID, "CorrosionDamage Armor Modifier", amount, AttributeModifier.Operation.ADDITION);
            attribute.addPermanentModifier(modifier);
        }
    }
    
    @Override
    public long getCooldown(LivingEntity livingEntity) {
        return 8 * 20;
    }
}
