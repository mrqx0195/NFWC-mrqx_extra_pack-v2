package net.mrqx.nfwc.mrqxextrapack.elementalinjury;

import net.minecraft.world.entity.LivingEntity;

/**
 * 凋亡损伤（Necrosis Damage）。
 */
public final class NecrosisDamage extends ElementalInjury {
    @Override
    public void onBurst(LivingEntity livingEntity) {
        // TODO: 凋亡损伤爆发效果
    }
    
    @Override
    public long getCooldown(LivingEntity livingEntity) {
        return 15 * 20;
    }
}
