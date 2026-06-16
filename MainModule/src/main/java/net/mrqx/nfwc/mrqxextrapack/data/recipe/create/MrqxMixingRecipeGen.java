package net.mrqx.nfwc.mrqxextrapack.data.recipe.create;

import com.github.elenterius.biomancy.init.ModPotions;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.content.fluids.potion.PotionFluid;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import dev.latvian.mods.kubejs.fluid.FluidStackJS;
import dev.latvian.mods.kubejs.item.ingredient.IngredientJS;
import io.redspace.ironsspellbooks.registries.FluidRegistry;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import io.redspace.ironsspellbooks.registries.PotionRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;

@SuppressWarnings("unused")
public class MrqxMixingRecipeGen extends MixingRecipeGen {
    public final BaseRecipeProvider.GeneratedRecipe commonInk = this
        .create("common_ink", (b) -> b
            .require(Ingredient.of(new ItemStack(Items.INK_SAC, 1)))
            .require(FluidRegistry.COMMON_INK.get(), 100)
            .output(FluidRegistry.COMMON_INK.get(), 200)
            .requiresHeat(HeatCondition.NONE)
        );
    public final BaseRecipeProvider.GeneratedRecipe uncommonInk = this
        .create("uncommon_ink", (b) -> b
            .require(FluidIngredient.fromFluidStack(PotionFluid.of(250, PotionRegistry.INSTANT_MANA_TWO.get(), PotionFluid.BottleType.REGULAR)))
            .require(FluidRegistry.COMMON_INK.get(), 250)
            .output(FluidRegistry.UNCOMMON_INK.get(), 250)
            .requiresHeat(HeatCondition.NONE)
        );
    public final BaseRecipeProvider.GeneratedRecipe epicInk = this
        .create("epic_ink", (b) -> b
            .require(FluidStackJS.of("kubejs:molten_rose_quartz").getFluid(), 125)
            .require(Items.AMETHYST_CLUSTER)
            .require(FluidRegistry.RARE_INK.get(), 250)
            .output(FluidRegistry.EPIC_INK.get(), 250)
            .requiresHeat(HeatCondition.SUPERHEATED)
        );
    public final BaseRecipeProvider.GeneratedRecipe iridescence = this
        .create("iridescence", (b) -> b
            .require(ItemRegistry.DIVINE_SOULSHARD.get())
            .require(ItemRegistry.INK_COMMON.get())
            .require(ItemRegistry.INK_UNCOMMON.get())
            .require(ItemRegistry.INK_RARE.get())
            .require(ItemRegistry.INK_EPIC.get())
            .require(ItemRegistry.INK_LEGENDARY.get())
            .require(FluidRegistry.BLOOD.get(), 250)
            .output(MrqxFluids.IRIDESCENCE_STILL.get(), 100)
            .output(ItemRegistry.DIVINE_SOULSHARD.get())
            .requiresHeat(HeatCondition.SUPERHEATED)
        );
    public final BaseRecipeProvider.GeneratedRecipe organPurification = this
        .create("organ_purification", (b) -> b
            .require(IngredientJS.of(JsTags.Items.KUBEJS_ORGAN))
            .require(MrqxFluids.HEALING_ADDITIVE.get(), 250)
            .output(ChestCavityUtils.ORGAN_PURIFICATION_EXAMPLE_ORGAN)
            .requiresHeat(HeatCondition.HEATED)
        );
    public final BaseRecipeProvider.GeneratedRecipe organPurificationPrimordialInfestation = this
        .create("organ_purification_primordial_infestation", (b) -> b
            .require(IngredientJS.of(JsTags.Items.KUBEJS_ORGAN))
            .require(FluidIngredient.fromFluidStack(PotionFluid.of(250, ModPotions.PRIMORDIAL_INFESTATION.get(), PotionFluid.BottleType.REGULAR)))
            .output(ChestCavityUtils.ORGAN_PURIFICATION_EXAMPLE_ORGAN)
            .requiresHeat(HeatCondition.NONE)
        );
    public final BaseRecipeProvider.GeneratedRecipe organPurificationLongPrimordialInfestation = this
        .create("organ_purification_long_primordial_infestation", (b) -> b
            .require(IngredientJS.of(JsTags.Items.KUBEJS_ORGAN))
            .require(FluidIngredient.fromFluidStack(PotionFluid.of(125, ModPotions.LONG_PRIMORDIAL_INFESTATION.get(), PotionFluid.BottleType.REGULAR)))
            .output(ChestCavityUtils.ORGAN_PURIFICATION_EXAMPLE_ORGAN)
            .requiresHeat(HeatCondition.NONE)
        );
    
    public MrqxMixingRecipeGen(PackOutput output) {
        super(output, MrqxExtraPack.MODID);
    }
}
