package net.mrqx.nfwc.mrqxextrapack.data.loot;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;

import java.util.List;
import java.util.Set;

public class MrqxBlockLootProvider extends BlockLootSubProvider {
    public MrqxBlockLootProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }
    
    @Override
    protected void generate() {
        this.add(MrqxBlocks.NETHERSEA_BRAND.get(), block -> this.createMultifaceBlockDrops(block, HAS_SHEARS.or(HAS_SILK_TOUCH)));
        this.dropSelf(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get());
    }
    
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return List.of(
            MrqxBlocks.NETHERSEA_BRAND.get(),
            MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get()
        );
    }
}
