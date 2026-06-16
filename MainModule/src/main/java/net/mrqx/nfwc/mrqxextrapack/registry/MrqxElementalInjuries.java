package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.*;

import java.util.function.Supplier;

public final class MrqxElementalInjuries {
    public static final DeferredRegister<ElementalInjury> ELEMENTAL_INJURIES =
        DeferredRegister.create(ElementalInjury.REGISTRY_KEY, MrqxExtraPack.MODID);
    
    public static final Supplier<IForgeRegistry<ElementalInjury>> REGISTRY =
        ELEMENTAL_INJURIES.makeRegistry(() -> new RegistryBuilder<ElementalInjury>().hasTags());
    
    // —————————— 损伤类型注册 ——————————
    
    /**
     * 神经损伤
     */
    public static final RegistryObject<ElementalInjury> NERVOUS_IMPAIRMENT =
        ELEMENTAL_INJURIES.register("nervous_impairment", NervousImpairment::new);
    
    /**
     * 侵蚀损伤
     */
    public static final RegistryObject<ElementalInjury> CORROSION_DAMAGE =
        ELEMENTAL_INJURIES.register("corrosion_damage", CorrosionDamage::new);
    
    /**
     * 灼燃损伤
     */
    public static final RegistryObject<ElementalInjury> BURN_DAMAGE =
        ELEMENTAL_INJURIES.register("burn_damage", BurnDamage::new);
    
    /**
     * 凋亡损伤
     */
    public static final RegistryObject<ElementalInjury> NECROSIS_DAMAGE =
        ELEMENTAL_INJURIES.register("necrosis_damage", NecrosisDamage::new);
}
