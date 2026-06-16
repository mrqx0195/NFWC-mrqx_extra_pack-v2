package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.block.*;
import net.mrqx.nfwc.mrqxextrapack.block.blockentity.BlockEntityNetherseaBrand;

@SuppressWarnings("DataFlowIssue")
public final class MrqxBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MrqxExtraPack.MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MrqxExtraPack.MODID);
    
    /**
     * —————————— 功能方块 ——————————
     */
    public static final RegistryObject<BlockAbyssalAnchoringSpike> ABYSSAL_ANCHORING_SPIKE = BLOCKS.register("abyssal_anchoring_spike", BlockAbyssalAnchoringSpike::new);
    
    public static final RegistryObject<BlockNetherseaBrand> NETHERSEA_BRAND = BLOCKS.register("nethersea_brand",
        () -> new BlockNetherseaBrand(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLUE).forceSolidOn().noCollission()
            .requiresCorrectToolForDrops()
            .strength(0.2F).sound(SoundType.SCULK_VEIN).pushReaction(PushReaction.DESTROY).randomTicks()));
    
    /**
     * —————————— 流体 ——————————
     */
    public static final RegistryObject<LiquidBlock> UNSTABLE_NUTRIENTS_FLUID_BLOCK = BLOCKS.register("unstable_nutrients_fluid_block",
        () -> new LiquidBlock(MrqxFluids.UNSTABLE_NUTRIENTS, BlockBehaviour.Properties.copy(Blocks.WATER).strength(2).lightLevel(value -> 10)));
    public static final RegistryObject<LiquidBlock> HEALING_ADDITIVE_FLUID_BLOCK = BLOCKS.register("healing_additive_fluid_block",
        () -> new LiquidBlock(MrqxFluids.HEALING_ADDITIVE, BlockBehaviour.Properties.copy(Blocks.WATER)));
    public static final RegistryObject<BlockIridescenceLiquid> IRIDESCENCE = BLOCKS.register("iridescence",
        () -> new BlockIridescenceLiquid(MrqxFluids.IRIDESCENCE_STILL, BlockBehaviour.Properties.copy(Blocks.WATER)));
    
    /**
     * —————————— 虹彩方块 ——————————
     */
    public static final RegistryObject<BlockIridescentKelp> IRIDESCENT_KELP = BLOCKS.register("iridescent_kelp",
        () -> new BlockIridescentKelp(BlockBehaviour.Properties.copy(Blocks.KELP).mapColor(MapColor.COLOR_MAGENTA)));
    public static final RegistryObject<BlockIridescentKelp.Plant> IRIDESCENT_KELP_PLANT = BLOCKS.register("iridescent_kelp_plant",
        () -> new BlockIridescentKelp.Plant(BlockBehaviour.Properties.copy(Blocks.KELP).mapColor(MapColor.COLOR_MAGENTA)));
    public static final RegistryObject<BlockIridescent> IRIDESCENT_WOOL = BLOCKS.register("iridescent_wool",
        () -> new BlockIridescent(BlockBehaviour.Properties.copy(Blocks.MAGENTA_WOOL)));
    public static final RegistryObject<BlockIridescent.Carpet> IRIDESCENT_CARPET = BLOCKS.register("iridescent_carpet",
        () -> new BlockIridescent.Carpet(BlockBehaviour.Properties.copy(Blocks.MAGENTA_CARPET)));
    
    /**
     * —————————— 方块实体 ——————————
     */
    public static final RegistryObject<BlockEntityType<BlockEntityNetherseaBrand>> NETHERSEA_BRAND_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("nethersea_brand",
        () -> BlockEntityType.Builder.of(BlockEntityNetherseaBrand::new, NETHERSEA_BRAND.get()).build(null));
}
