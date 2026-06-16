package net.mrqx.nfwc.mrqxextrapack.registry;

import com.github.L_Ender.cataclysm.init.ModEffect;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public final class MrqxPotions {
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(ForgeRegistries.Keys.POTIONS, MrqxExtraPack.MODID);
    
    public static final RegistryObject<Potion> ABYSS_RAGE = POTIONS.register("abyss_rage", () -> new Potion(
        new MobEffectInstance(ModEffect.EFFECTABYSSAL_BURN.get(), 400, 2),
        new MobEffectInstance(ModEffect.EFFECTABYSSAL_CURSE.get(), 400, 2),
        new MobEffectInstance(ModEffect.EFFECTABYSSAL_FEAR.get(), 400, 2)
    ));
    public static final RegistryObject<Potion> ABYSS_BLESS = POTIONS.register("abyss_bless", () -> new Potion(
        new MobEffectInstance(MobEffectRegistry.ABYSSAL_SHROUD.get(), 800, 2)
    ));
}
