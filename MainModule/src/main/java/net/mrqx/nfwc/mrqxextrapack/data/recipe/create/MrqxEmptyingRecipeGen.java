package net.mrqx.nfwc.mrqxextrapack.data.recipe.create;

import com.github.elenterius.biomancy.init.ModItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.api.data.recipe.EmptyingRecipeGen;
import net.minecraft.data.PackOutput;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;

@SuppressWarnings("unused")
public class MrqxEmptyingRecipeGen extends EmptyingRecipeGen {
    BaseRecipeProvider.GeneratedRecipe healingAdditive = this
        .create("healing_additive", (b) -> b
            .require(ModItems.HEALING_ADDITIVE.get())
            .output(MrqxFluids.HEALING_ADDITIVE.get(), 250)
            .output(ModItems.VIAL.get())
        );
    
    public MrqxEmptyingRecipeGen(PackOutput output) {
        super(output, MrqxExtraPack.MODID);
    }
}
