package net.mrqx.nfwc.mrqxextrapack.compat.jei;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public record JeiShopGachaTradeData(String typeName, ItemStack prizeItem, int price,
                                    NonNullList<ItemStack> priceItems) {
}
