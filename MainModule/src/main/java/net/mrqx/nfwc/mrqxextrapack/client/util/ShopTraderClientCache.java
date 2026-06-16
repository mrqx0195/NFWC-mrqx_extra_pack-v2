package net.mrqx.nfwc.mrqxextrapack.client.util;

import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopGachaTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopItemTradeData;

import java.util.Collections;
import java.util.List;

public final class ShopTraderClientCache {
    private static List<JeiShopItemTradeData> itemTrades = Collections.emptyList();
    private static List<JeiShopGachaTradeData> gachaTrades = Collections.emptyList();
    
    private ShopTraderClientCache() {
    }
    
    public static void setData(List<JeiShopItemTradeData> itemTrades, List<JeiShopGachaTradeData> gachaTrades) {
        ShopTraderClientCache.itemTrades = List.copyOf(itemTrades);
        ShopTraderClientCache.gachaTrades = List.copyOf(gachaTrades);
    }
    
    public static List<JeiShopItemTradeData> getItemTrades() {
        return itemTrades;
    }
    
    public static List<JeiShopGachaTradeData> getGachaTrades() {
        return gachaTrades;
    }
}
