package net.mrqx.nfwc.mrqxextrapack.compat.jei.category;

import io.github.lightman314.lightmanscurrency.common.core.ModItems;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import mezz.jei.common.Internal;
import mezz.jei.common.gui.textures.Textures;
import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopGachaTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.MrqxJeiPlugin;

public class JeiShopGachaTraderCategory extends AbstractRecipeCategory<JeiShopGachaTradeData> {
    public JeiShopGachaTraderCategory(IGuiHelper guiHelper) {
        super(
            MrqxJeiPlugin.SHOP_GACHA_TRADER_TYPE,
            Component.translatable("gui.jei.category.mrqx_extra_pack.shop_gacha_trader"),
            guiHelper.createDrawableItemLike(ModItems.COIN_DIAMOND.get()),
            128,
            28
        );
    }
    
    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, JeiShopGachaTradeData recipe, IFocusGroup group) {
        NonNullList<ItemStack> priceItems = recipe.priceItems();
        if (priceItems.isEmpty()) {
            priceItems = NonNullList.withSize(1, ModItems.COIN_GOLD.get().getDefaultInstance());
        }
        builder.addInputSlot(26, 5)
            .setStandardSlotBackground()
            .addItemStacks(priceItems)
            .addRichTooltipCallback((slotIndex, tooltip) ->
                tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_gacha_trader.price", recipe.price())
                    .withStyle(ChatFormatting.GOLD))
            );
        builder.addOutputSlot(86, 5)
            .setStandardSlotBackground()
            .addItemStack(recipe.prizeItem())
            .addRichTooltipCallback((slotIndex, tooltip) ->
                tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_type", recipe.typeName())
                    .withStyle(ChatFormatting.DARK_GRAY))
            );
    }
    
    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, JeiShopGachaTradeData recipe, IFocusGroup focuses) {
        Textures textures = Internal.getTextures();
        builder.addDrawable(textures.getRecipeArrow(), 53, 5);
    }
}
