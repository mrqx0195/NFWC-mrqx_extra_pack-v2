package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.ElementalInjury;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public final class MrqxAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
        DeferredRegister.create(ForgeRegistries.ATTRIBUTES, MrqxExtraPack.MODID);
    
    public static final Map<ElementalInjury, Attribute> ELEMENTAL_INJURY_MAX_ATTRIBUTE_MAP = new HashMap<>();
    public static final Map<ElementalInjury, Attribute> ELEMENTAL_INJURY_RECOVERY_ATTRIBUTE_MAP = new HashMap<>();
    public static final Map<ElementalInjury, Attribute> ELEMENTAL_INJURY_RESISTANCE_ATTRIBUTE_MAP = new HashMap<>();
    
    @SubscribeEvent
    public static void onRegisterEvent(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.ATTRIBUTES, helper ->
            MrqxElementalInjuries.REGISTRY.get().getEntries().forEach(entry -> {
                ResourceLocation injuryLocation = entry.getKey().location();
                String languageKey = injuryLocation.toLanguageKey();
                
                Attribute maxAttribute = registerMax(languageKey);
                Attribute recoveryAttribute = registerRecovery(languageKey);
                Attribute resistanceAttribute = registerResistance(languageKey);
                
                ELEMENTAL_INJURY_MAX_ATTRIBUTE_MAP.put(entry.getValue(), maxAttribute);
                ELEMENTAL_INJURY_RECOVERY_ATTRIBUTE_MAP.put(entry.getValue(), recoveryAttribute);
                ELEMENTAL_INJURY_RESISTANCE_ATTRIBUTE_MAP.put(entry.getValue(), resistanceAttribute);
                
                helper.register(languageKey + ".max", maxAttribute);
                helper.register(languageKey + ".recovery", maxAttribute);
                helper.register(languageKey + ".resistance", maxAttribute);
            }));
    }
    
    private static Attribute registerMax(String languageKey) {
        return new RangedAttribute(
            "attribute." + MrqxExtraPack.MODID + ".elemental_injury." + languageKey + ".max",
            1000.0, 0.0, Double.MAX_VALUE)
            .setSyncable(true);
    }
    
    private static Attribute registerRecovery(String languageKey) {
        return new RangedAttribute(
            "attribute." + MrqxExtraPack.MODID + ".elemental_injury." + languageKey + ".recovery",
            0.0, 0.0, Double.MAX_VALUE)
            .setSyncable(true);
    }
    
    private static Attribute registerResistance(String languageKey) {
        return new RangedAttribute(
            "attribute." + MrqxExtraPack.MODID + ".elemental_injury." + languageKey + ".resistance",
            0.0, 0.0, 100.0)
            .setSyncable(true);
    }
}
