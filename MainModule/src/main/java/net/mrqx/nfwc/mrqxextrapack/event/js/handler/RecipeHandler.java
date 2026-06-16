package net.mrqx.nfwc.mrqxextrapack.event.js.handler;

import com.github.elenterius.biomancy.init.ModItems;
import dev.latvian.mods.kubejs.create.ProcessingRecipeSchema;
import dev.latvian.mods.kubejs.event.EventJS;
import dev.latvian.mods.kubejs.item.InputItem;
import dev.latvian.mods.kubejs.item.OutputItem;
import dev.latvian.mods.kubejs.item.ingredient.IngredientJS;
import dev.latvian.mods.kubejs.recipe.RecipesEventJS;
import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.ChestCavity;

import javax.annotation.Nullable;

public final class RecipeHandler {
    @Nullable
    public static Object onRecipesEvent(EventJS e) {
        RecipesEventJS event = (RecipesEventJS) e;
        event.forEachRecipe(recipe -> recipe.kjs$getMod().equals(IronsSpellbooks.MODID), recipe -> {
            if (recipe instanceof ProcessingRecipeSchema.ProcessingRecipeJS) {
                event.addRecipe(recipe.id(MrqxExtraPack.prefix(recipe.id.getPath())), false);
            }
        });
        
        event.shapeless.createRecipe(new Object[]{
            OutputItem.of(ChestCavityUtils.ORGAN_PURIFICATION_EXAMPLE_ORGAN),
            new InputItem[]{
                InputItem.of(ModItems.HEALING_ADDITIVE.get().getDefaultInstance()),
                InputItem.of(IngredientJS.of(JsTags.Items.KUBEJS_ORGAN))
            },
        }).modifyResult((context, item) -> context.findAll().stream()
            .filter(itemStack -> itemStack.is(JsTags.Items.KUBEJS_ORGAN))
            .peek(organ -> {
                if (organ.hasTag()) {
                    CompoundTag tag = organ.getOrCreateTag();
                    if (tag.contains(ChestCavity.COMPATIBILITY_TAG)) {
                        tag.remove(ChestCavity.COMPATIBILITY_TAG);
                    }
                }
            }).findFirst().orElse(ItemStack.EMPTY));
        return null;
    }
}
