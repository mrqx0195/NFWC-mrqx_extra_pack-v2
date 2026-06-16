package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public final class MrqxExtraTags {
    public static final TagKey<Block> IRIDESCENT_BLOCKS = BlockTags.create(MrqxExtraPack.prefix("iridescent"));
    public static final TagKey<Fluid> IRIDESCENCE_FLUID = FluidTags.create(MrqxExtraPack.prefix("iridescence"));
}
