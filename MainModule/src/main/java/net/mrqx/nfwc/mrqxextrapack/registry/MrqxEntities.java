package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.entity.EntityAbyssalAnchoringSpikeFallingBlock;

public final class MrqxEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MrqxExtraPack.MODID);
    
    public static final RegistryObject<EntityType<EntityAbyssalAnchoringSpikeFallingBlock>> ABYSSAL_ANCHORING_SPIKE_FALLING_BLOCK =
        ENTITIES.register("abyssal_anchoring_spike_falling_block",
            () -> EntityType.Builder.<EntityAbyssalAnchoringSpikeFallingBlock>of(EntityAbyssalAnchoringSpikeFallingBlock::new, MobCategory.MISC)
                .sized(0.98F, 0.98F)
                .clientTrackingRange(10)
                .updateInterval(20)
                .build("abyssal_anchoring_spike_falling_block"));
}
