package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.rhino.Hashtable;
import dev.latvian.mods.rhino.NativeMap;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorNativeMap;

import javax.annotation.Nullable;

public final class ServerScriptObjects {
    public static @Nullable NativeMap UnformedTumorFluidConfigMap;
    public static @Nullable NativeMap ShopItemTraderType2TradeData;
    public static @Nullable NativeMap ShopGachaTraderType2TradeData;
    
    public static @Nullable Hashtable getUnformedTumorFluidConfigs() {
        if (UnformedTumorFluidConfigMap == null) {
            UnformedTumorFluidConfigMap = (NativeMap) JsUtils.getServerScriptObject("UnformedTumorFluidConfigMap");
        }
        if (UnformedTumorFluidConfigMap instanceof AccessorNativeMap accessorNativeMap) {
            return accessorNativeMap.getEntries();
        }
        return null;
    }
    
    public static @Nullable Hashtable getShopItemTraderType2TradeData() {
        if (ShopItemTraderType2TradeData == null) {
            ShopItemTraderType2TradeData = (NativeMap) JsUtils.getServerScriptObject("ShopItemTraderType2TradeData");
        }
        if (ShopItemTraderType2TradeData instanceof AccessorNativeMap accessorNativeMap) {
            return accessorNativeMap.getEntries();
        }
        return null;
    }
    
    public static @Nullable Hashtable getShopGachaTraderType2TradeData() {
        if (ShopGachaTraderType2TradeData == null) {
            ShopGachaTraderType2TradeData = (NativeMap) JsUtils.getServerScriptObject("ShopGachaTraderType2TradeData");
        }
        if (ShopGachaTraderType2TradeData instanceof AccessorNativeMap accessorNativeMap) {
            return accessorNativeMap.getEntries();
        }
        return null;
    }
}
