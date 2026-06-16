package net.mrqx.nfwc.mrqxextrapack.data.tag;

import io.redspace.ironsspellbooks.registries.FluidRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.tags.FluidTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MrqxFluidTagsProvider extends FluidTagsProvider {
    public MrqxFluidTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, provider, MrqxExtraPack.MODID, existingFileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(FluidTags.WATER)
            .add(MrqxFluids.HEALING_ADDITIVE.get())
            .add(MrqxFluids.UNSTABLE_NUTRIENTS.get())
            .add(MrqxFluids.IRIDESCENCE_FLOWING.get())
            .add(MrqxFluids.IRIDESCENCE_STILL.get())
        ;
        this.tag(JsTags.Fluids.NUTRIENTS_FLUID)
            .add(MrqxFluids.UNSTABLE_NUTRIENTS.get())
            .add(FluidRegistry.COMMON_INK.get())
            .add(FluidRegistry.UNCOMMON_INK.get())
            .add(FluidRegistry.RARE_INK.get())
            .add(FluidRegistry.EPIC_INK.get())
            .add(FluidRegistry.LEGENDARY_INK.get())
            .add(FluidRegistry.BLOOD.get())
        ;
    }
}
