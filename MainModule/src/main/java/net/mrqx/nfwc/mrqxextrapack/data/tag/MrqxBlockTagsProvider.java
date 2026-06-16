package net.mrqx.nfwc.mrqxextrapack.data.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MrqxBlockTagsProvider extends BlockTagsProvider {
    public MrqxBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MrqxExtraPack.MODID, existingFileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
            .add(MrqxBlocks.NETHERSEA_BRAND.get());
        tag(BlockTags.MINEABLE_WITH_AXE)
            .add(MrqxBlocks.NETHERSEA_BRAND.get());
        tag(BlockTags.SWORD_EFFICIENT)
            .add(MrqxBlocks.NETHERSEA_BRAND.get());
        tag(BlockTags.REPLACEABLE_BY_TREES)
            .add(MrqxBlocks.NETHERSEA_BRAND.get());
        
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get());
        tag(BlockTags.NEEDS_DIAMOND_TOOL)
            .add(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get());
    }
}
