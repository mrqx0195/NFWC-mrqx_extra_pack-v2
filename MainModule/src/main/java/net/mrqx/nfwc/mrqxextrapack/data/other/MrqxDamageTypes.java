package net.mrqx.nfwc.mrqxextrapack.data.other;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public class MrqxDamageTypes {
    public static final ResourceKey<DamageType>
        NETHERSEA_BRAND_THORNS = ResourceKey.create(Registries.DAMAGE_TYPE, MrqxExtraPack.prefix("nethersea_brand_thorns")),
        ELEMENT_INJURY_DAMAGE = ResourceKey.create(Registries.DAMAGE_TYPE, MrqxExtraPack.prefix("element_injury_damage"));
    
    public static void register(BootstapContext<DamageType> context) {
        registerDamageType(context, NETHERSEA_BRAND_THORNS, DamageScaling.ALWAYS, 40, DamageEffects.THORNS);
        registerDamageType(context, ELEMENT_INJURY_DAMAGE, DamageScaling.ALWAYS, 0, DamageEffects.HURT);
    }
    
    private static void registerDamageType(BootstapContext<DamageType> context, ResourceKey<DamageType> damageType, float exhaustion) {
        registerDamageType(context, damageType, DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, exhaustion, DamageEffects.HURT);
    }
    
    private static void registerDamageType(BootstapContext<DamageType> context, ResourceKey<DamageType> damageType, DamageScaling scaling, float exhaustion, DamageEffects effects) {
        context.register(damageType, new DamageType(damageType.location().toLanguageKey(), scaling, exhaustion, effects));
    }
}
