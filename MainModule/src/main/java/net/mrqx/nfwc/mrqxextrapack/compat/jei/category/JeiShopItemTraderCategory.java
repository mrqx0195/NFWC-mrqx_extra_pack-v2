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
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopItemTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.MrqxJeiPlugin;

import javax.annotation.Nullable;
import java.util.List;

public class JeiShopItemTraderCategory extends AbstractRecipeCategory<JeiShopItemTradeData> {
    public JeiShopItemTraderCategory(IGuiHelper guiHelper) {
        super(
            MrqxJeiPlugin.SHOP_ITEM_TRADER_TYPE,
            Component.translatable("gui.jei.category.mrqx_extra_pack.shop_item_trader"),
            guiHelper.createDrawableItemLike(ModItems.COIN_GOLD.get()),
            128,
            28
        );
    }
    
    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, JeiShopItemTradeData recipe, IFocusGroup group) {
        NonNullList<ItemStack> priceItems = recipe.priceItems();
        if (priceItems.isEmpty()) {
            priceItems = NonNullList.withSize(1, ModItems.COIN_GOLD.get().getDefaultInstance());
        }
        builder.addInputSlot(26, 5)
            .setStandardSlotBackground()
            .addItemStacks(priceItems)
            .addRichTooltipCallback((slotIndex, tooltip) -> {
                tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_item_trader.price", recipe.price())
                    .withStyle(ChatFormatting.GOLD));
                if (recipe.tradeLimit() > 0) {
                    tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_item_trader.limit", recipe.tradeLimit())
                        .withStyle(ChatFormatting.DARK_GRAY));
                }
                @Nullable String tradeDir = recipe.tradeDirection();
                if (tradeDir != null) {
                    tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_item_trader.direction", tradeDir)
                        .withStyle(ChatFormatting.GRAY));
                }
            });
        
        List<ItemStack> items = recipe.outputItems();
        int slots = items.size();
        for (int i = 0; i < slots; i++) {
            builder.addOutputSlot(86 + i * 18, 5)
                .setStandardSlotBackground()
                .addItemStack(items.get(i))
                .addRichTooltipCallback((slotIndex, tooltip) ->
                    tooltip.add(Component.translatable("gui.jei.category.mrqx_extra_pack.shop_type", recipe.typeName())
                        .withStyle(ChatFormatting.DARK_GRAY))
                );
        }
    }
    
    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, JeiShopItemTradeData recipe, IFocusGroup focuses) {
        Textures textures = Internal.getTextures();
        builder.addDrawable(textures.getRecipeArrow(), 53, 5);
    }
}
