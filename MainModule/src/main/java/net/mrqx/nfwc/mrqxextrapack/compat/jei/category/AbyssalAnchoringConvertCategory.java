package net.mrqx.nfwc.mrqxextrapack.compat.jei.category;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import mezz.jei.common.Internal;
import mezz.jei.common.gui.textures.Textures;
import mezz.jei.library.util.RecipeUtil;
import net.minecraft.network.chat.Component;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.MrqxJeiPlugin;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

public class AbyssalAnchoringConvertCategory extends AbstractRecipeCategory<RecipeAbyssalAnchoringConvert> {
    public AbyssalAnchoringConvertCategory(IGuiHelper guiHelper) {
        super(
            MrqxJeiPlugin.ABYSSAL_ANCHORING_CONVERT_JEI_TYPE,
            Component.translatable("gui.jei.category.mrqx_extra_pack.abyssal_anchoring_convert"),
            guiHelper.createDrawableItemLike(ModBlocks.ALTAR_OF_ABYSS.get().asItem()),
            106,
            54
        );
    }
    
    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeAbyssalAnchoringConvert recipe, IFocusGroup group) {
        builder.addInputSlot(15, 11).setStandardSlotBackground().addIngredients(recipe.getIngredients().get(0));
        builder.addOutputSlot(75, 19).setStandardSlotBackground().addItemStack(RecipeUtil.getResultItem(recipe));
        
        builder.addOutputSlot(45, 2).addItemStack(MrqxItems.ABYSSAL_ANCHORING_SPIKE.get().getDefaultInstance());
        builder.addOutputSlot(45, 36).addItemStack(ModBlocks.ALTAR_OF_ABYSS.get().asItem().getDefaultInstance());
        builder.addOutputSlot(15, 27).addItemStack(BlockRegistry.ARCANE_PEDESTAL.get().asItem().getDefaultInstance());
    }
    
    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeAbyssalAnchoringConvert recipe, IFocusGroup focuses) {
        Textures textures = Internal.getTextures();
        builder.addDrawable(textures.getRecipeArrow(), 42, 19);
    }
}
