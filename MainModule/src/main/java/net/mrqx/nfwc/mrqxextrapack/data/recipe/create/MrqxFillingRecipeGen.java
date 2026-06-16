package net.mrqx.nfwc.mrqxextrapack.data.recipe.create;

import com.github.elenterius.biomancy.init.ModItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;
import com.simibubi.create.content.fluids.potion.PotionFluidHandler;
import io.github.mortuusars.exposure.Exposure;
import io.github.mortuusars.exposure_polaroid.ExposurePolaroid;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.alchemy.Potions;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

@SuppressWarnings("unused")
public class MrqxFillingRecipeGen extends FillingRecipeGen {
    BaseRecipeProvider.GeneratedRecipe paperInk = this
        .create("paper_ink", (b) -> b
            .require(PotionFluidHandler.potionIngredient(Potions.LONG_INVISIBILITY, 1000))
            .require(MrqxItems.HEART_PAPER_WRITTEN.get())
            .output(MrqxItems.PAPER_INK.get())
        );
    BaseRecipeProvider.GeneratedRecipe colorFilm = this
        .create("color_film", (b) -> b
            .require(Exposure.Items.BLACK_AND_WHITE_FILM.get())
            .require(MrqxFluids.IRIDESCENCE_STILL.get(), 100)
            .output(Exposure.Items.COLOR_FILM.get())
        );
    BaseRecipeProvider.GeneratedRecipe highSensitivityColorFilm = this
        .create("high_sensitivity_color_film", (b) -> b
            .require(Exposure.Items.HIGH_SENSITIVITY_BLACK_AND_WHITE_FILM.get())
            .require(MrqxFluids.IRIDESCENCE_STILL.get(), 100)
            .output(Exposure.Items.HIGH_SENSITIVITY_COLOR_FILM.get())
        );
    BaseRecipeProvider.GeneratedRecipe instantColorSlide = this
        .create("instant_color_slide", (b) -> b
            .require(ExposurePolaroid.Items.INSTANT_BLACK_AND_WHITE_SLIDE.get())
            .require(MrqxFluids.IRIDESCENCE_STILL.get(), 100)
            .output(ExposurePolaroid.Items.INSTANT_COLOR_SLIDE.get())
        );
    BaseRecipeProvider.GeneratedRecipe highSensitivityInstantColorSlide = this
        .create("high_sensitivity_instant_color_slide", (b) -> b
            .require(ExposurePolaroid.Items.HIGH_SENSITIVITY_INSTANT_BLACK_AND_WHITE_SLIDE.get())
            .require(MrqxFluids.IRIDESCENCE_STILL.get(), 100)
            .output(ExposurePolaroid.Items.HIGH_SENSITIVITY_INSTANT_COLOR_SLIDE.get())
        );
    BaseRecipeProvider.GeneratedRecipe healingAdditive = this
        .create("healing_additive", (b) -> b
            .require(ModItems.VIAL.get())
            .require(MrqxFluids.HEALING_ADDITIVE.get(), 250)
            .output(ModItems.HEALING_ADDITIVE.get())
        );
    
    public MrqxFillingRecipeGen(PackOutput output) {
        super(output, MrqxExtraPack.MODID);
    }
}
