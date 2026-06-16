package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.mobeffect.EffectIridescent;
import net.mrqx.nfwc.mrqxextrapack.mobeffect.EffectIridescentCooldown;

public final class MrqxMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MrqxExtraPack.MODID);
    
    public static final RegistryObject<BaseEffect> WATER_VULNERABILITY = MOB_EFFECTS
        .register("water_vulnerability", () -> new BaseEffect(MobEffectCategory.NEUTRAL, 0x006352));
    public static final RegistryObject<BaseEffect> LOSE_COLOR = MOB_EFFECTS
        .register("lose_color", () -> new BaseEffect(MobEffectCategory.NEUTRAL, 0x777777));
    public static final RegistryObject<BaseEffect> NETHERSEA_BRAND_PARASITE = MOB_EFFECTS
        .register("nethersea_brand_parasite", () -> new BaseEffect(MobEffectCategory.HARMFUL, 0x0151B6));
    public static final RegistryObject<BaseEffect> NETHERSEA_BRAND_ALL_DAMAGE_PROTECTION = MOB_EFFECTS
        .register("nethersea_brand_all_damage_protection", () -> new BaseEffect(MobEffectCategory.BENEFICIAL, 0x0151B6));
    
    /**
     * —————————— 虹彩效果 ——————————
     */
    public static final RegistryObject<EffectIridescent> IRIDESCENT_EFFECT = MOB_EFFECTS.register("iridescence",
        () -> new EffectIridescent(MobEffectCategory.NEUTRAL, 0xFF66FF));
    public static final RegistryObject<EffectIridescent.Setup> IRIDESCENT_SETUP = MOB_EFFECTS.register("iridescent_setup",
        () -> new EffectIridescent.Setup(MobEffectCategory.NEUTRAL, 0xFF00FF));
    public static final RegistryObject<EffectIridescentCooldown> IRIDESCENT_COOLDOWN = MOB_EFFECTS.register("iridescent_cooldown",
        () -> new EffectIridescentCooldown(MobEffectCategory.NEUTRAL, 0x884488));
    public static final RegistryObject<AfterglowEffect> AFTERGLOW = MOB_EFFECTS.register("afterglow",
        () -> new AfterglowEffect(MobEffectCategory.BENEFICIAL, 0xAA77DD));
    
    public static class BaseEffect extends MobEffect {
        public BaseEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }
    
    public static class AfterglowEffect extends MobEffect {
        public AfterglowEffect(MobEffectCategory category, int color) {
            super(category, color);
            addAttributeModifier(Attributes.ATTACK_SPEED,
                "AF8B6E3F-3328-4C0A-AA36-5BA2BB9DBEF4", 0.1F,
                AttributeModifier.Operation.MULTIPLY_TOTAL);
            addAttributeModifier(Attributes.MOVEMENT_SPEED,
                "AF8B6E3F-3328-4C0A-AA36-5BA2BB9DBEF4", 0.2F,
                AttributeModifier.Operation.MULTIPLY_TOTAL);
        }
    }
}
