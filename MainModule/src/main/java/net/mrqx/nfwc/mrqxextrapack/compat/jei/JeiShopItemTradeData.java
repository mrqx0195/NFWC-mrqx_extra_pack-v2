package net.mrqx.nfwc.mrqxextrapack.compat.jei;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public record JeiShopItemTradeData(String typeName, NonNullList<ItemStack> outputItems, int price, int tradeLimit,
                                   @Nullable String tradeDirection, NonNullList<ItemStack> priceItems) {
}
