package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.kubejs.server.ServerScriptManager;
import dev.latvian.mods.rhino.*;
import io.github.lightman314.lightmanscurrency.api.money.value.MoneyValue;
import io.github.lightman314.lightmanscurrency.api.money.value.builtin.CoinValue;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopGachaTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopItemTradeData;

import java.util.ArrayList;
import java.util.List;

public final class ShopTraderDataExtractor {
    private ShopTraderDataExtractor() {
    }
    
    public static List<JeiShopItemTradeData> extractItemTraderTrades() {
        List<JeiShopItemTradeData> result = new ArrayList<>();
        
        Context cx = ServerScriptManager.getScriptManager().context;
        if (cx == null) {
            return result;
        }
        
        Hashtable entries = ServerScriptObjects.getShopItemTraderType2TradeData();
        if (entries == null) {
            return result;
        }
        
        for (Hashtable.Entry entry : entries) {
            String typeName = (String) entry.key();
            Object value = entries.get(cx, entry.key());
            if (!(value instanceof NativeObject weightRandomModel)) {
                continue;
            }
            
            ScriptableObjectWrapper wrWrapper = new ScriptableObjectWrapper(weightRandomModel, cx);
            Object listObj = wrWrapper.get("weightRandomList");
            if (!(listObj instanceof Scriptable weightRandomList)) {
                continue;
            }
            
            int len = getArrayLength(weightRandomList, cx);
            for (int i = 0; i < len; i++) {
                Object itemObj = getArrayElement(weightRandomList, i, cx);
                if (!(itemObj instanceof Scriptable weightRandomItem)) {
                    continue;
                }
                ScriptableObjectWrapper itemWrapper = new ScriptableObjectWrapper(weightRandomItem, cx);
                Object tradeObj = itemWrapper.get("obj");
                if (!(tradeObj instanceof NativeObject tradeModel)) {
                    continue;
                }
                NonNullList<ItemStack> items = extractItemStacks(tradeModel, cx, "items");
                if (items.isEmpty()) {
                    continue;
                }
                Object priceObj = ScriptableObject.getProperty(tradeModel, "price", cx);
                int price = priceObj instanceof Number num ? num.intValue() : 0;
                int tradeLimit = extractTradeLimit(tradeModel, cx);
                Object tradeDirectionObj = ScriptableObject.getProperty(tradeModel, "tradeDirection", cx);
                String tradeDirection = tradeDirectionObj instanceof String s ? s : "SALE";
                NonNullList<ItemStack> priceItems = convertPriceToCoinItems(price);
                result.add(new JeiShopItemTradeData(typeName, items, price, tradeLimit, tradeDirection, priceItems));
            }
        }
        return result;
    }
    
    public static List<JeiShopGachaTradeData> extractGachaTrades() {
        List<JeiShopGachaTradeData> result = new ArrayList<>();
        
        Context cx = ServerScriptManager.getScriptManager().context;
        if (cx == null) {
            return result;
        }
        
        Hashtable entries = ServerScriptObjects.getShopGachaTraderType2TradeData();
        if (entries == null) {
            return result;
        }
        
        for (Hashtable.Entry entry : entries) {
            String typeName = (String) entry.key();
            Object value = entries.get(cx, entry.key());
            if (!(value instanceof NativeObject weightRandomModel)) {
                continue;
            }
            
            ScriptableObjectWrapper wrWrapper = new ScriptableObjectWrapper(weightRandomModel, cx);
            Object priceObj = wrWrapper.get("price");
            int price;
            if (priceObj instanceof NativeObject priceModel) {
                Object valueObj = ScriptableObject.getProperty(priceModel, "value", cx);
                price = valueObj instanceof Number num ? num.intValue() : 30;
            } else if (priceObj instanceof Number num) {
                price = num.intValue();
            } else {
                price = 30;
            }
            Object listObj = wrWrapper.get("weightRandomList");
            if (!(listObj instanceof Scriptable weightRandomList)) {
                continue;
            }
            
            int len = getArrayLength(weightRandomList, cx);
            for (int i = 0; i < len; i++) {
                Object itemObj = getArrayElement(weightRandomList, i, cx);
                if (!(itemObj instanceof Scriptable weightRandomItem)) {
                    continue;
                }
                
                ScriptableObjectWrapper itemWrapper = new ScriptableObjectWrapper(weightRandomItem, cx);
                Object prizeObj = itemWrapper.get("obj");
                
                if (prizeObj != null) {
                    ItemStack prizeItem = convertToItemStack(prizeObj);
                    if (!prizeItem.isEmpty()) {
                        NonNullList<ItemStack> priceItems = convertPriceToCoinItems(price);
                        result.add(new JeiShopGachaTradeData(typeName, prizeItem, price, priceItems));
                    }
                }
            }
        }
        return result;
    }
    
    private static NonNullList<ItemStack> convertPriceToCoinItems(int price) {
        if (price <= 0) {
            return NonNullList.create();
        }
        try {
            MoneyValue mv = CoinValue.fromNumber("main", price);
            if (mv instanceof CoinValue cv && !cv.isEmpty()) {
                List<ItemStack> items = cv.getAsItemList();
                NonNullList<ItemStack> result = NonNullList.create();
                result.addAll(items);
                return result;
            }
        } catch (Exception ignored) {
        }
        return NonNullList.create();
    }
    
    
    private static NonNullList<ItemStack> extractItemStacks(NativeObject parent, Context cx, String propertyName) {
        NonNullList<ItemStack> items = NonNullList.create();
        Object arrayObj = ScriptableObject.getProperty(parent, propertyName, cx);
        if (!(arrayObj instanceof Scriptable array)) {
            return items;
        }
        
        int len = getArrayLength(array, cx);
        for (int i = 0; i < len; i++) {
            Object elem = getArrayElement(array, i, cx);
            ItemStack stack = convertToItemStack(elem);
            if (!stack.isEmpty()) {
                items.add(stack);
            }
        }
        return items;
    }
    
    private static ItemStack convertToItemStack(Object obj) {
        if (obj instanceof NativeJavaObject nativeJavaObject) {
            Object unwrapped = nativeJavaObject.unwrap();
            if (unwrapped instanceof ItemStack itemStack) {
                return itemStack;
            }
        } else if (obj instanceof ItemStack itemStack) {
            return itemStack;
        }
        return ItemStack.EMPTY;
    }
    
    private static int extractTradeLimit(NativeObject tradeModel, Context cx) {
        Object ruleDataObj = ScriptableObject.getProperty(tradeModel, "ruleData", cx);
        if (ruleDataObj instanceof Scriptable ruleData) {
            int ruleLen = getArrayLength(ruleData, cx);
            if (ruleLen > 0) {
                Object firstRule = getArrayElement(ruleData, 0, cx);
                if (firstRule instanceof Scriptable ruleObj) {
                    Object limitObj = ScriptableObject.getProperty(ruleObj, "limit", cx);
                    if (limitObj instanceof Number num) {
                        return num.intValue();
                    }
                }
            }
        }
        return 0;
    }
    
    private static int getArrayLength(Scriptable array, Context cx) {
        Object length = ScriptableObject.getProperty(array, "length", cx);
        if (length instanceof Number num) {
            return num.intValue();
        }
        return 0;
    }
    
    private static Object getArrayElement(Scriptable array, int index, Context cx) {
        return ScriptableObject.getProperty(array, index, cx);
    }
}
