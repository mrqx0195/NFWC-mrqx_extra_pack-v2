package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.util.ClientUtils;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopGachaTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopItemTradeData;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public record ShopTraderSyncMessage(List<JeiShopItemTradeData> itemTrades, List<JeiShopGachaTradeData> gachaTrades) {
    private static final String KEY_ITEM_TRADES = "ItemTrades";
    private static final String KEY_GACHA_TRADES = "GachaTrades";
    private static final String KEY_TYPE_NAME = "TypeName";
    private static final String KEY_PRICE = "Price";
    private static final String KEY_GACHA_PRICE = "GachaPrice";
    private static final String KEY_TRADE_LIMIT = "TradeLimit";
    private static final String KEY_TRADE_DIRECTION = "TradeDirection";
    private static final String KEY_OUTPUT_ITEMS = "OutputItems";
    private static final String KEY_PRICE_ITEMS = "PriceItems";
    private static final String KEY_PRIZE_ITEM = "PrizeItem";
    
    public ShopTraderSyncMessage() {
        this(List.of(), List.of());
    }
    
    public static ShopTraderSyncMessage decode(FriendlyByteBuf buf) {
        CompoundTag tag = buf.readAnySizeNbt();
        if (tag == null) {
            return new ShopTraderSyncMessage();
        }
        
        List<JeiShopItemTradeData> itemTrades = new ArrayList<>();
        ListTag itemTradesList = tag.getList(KEY_ITEM_TRADES, Tag.TAG_COMPOUND);
        for (int i = 0; i < itemTradesList.size(); i++) {
            CompoundTag tradeTag = itemTradesList.getCompound(i);
            String typeName = tradeTag.getString(KEY_TYPE_NAME);
            int price = tradeTag.getInt(KEY_PRICE);
            int tradeLimit = tradeTag.getInt(KEY_TRADE_LIMIT);
            String tradeDirection = tradeTag.contains(KEY_TRADE_DIRECTION) ? tradeTag.getString(KEY_TRADE_DIRECTION) : "SALE";
            ListTag itemsList = tradeTag.getList(KEY_OUTPUT_ITEMS, Tag.TAG_COMPOUND);
            NonNullList<ItemStack> items = NonNullList.create();
            for (int j = 0; j < itemsList.size(); j++) {
                items.add(ItemStack.of(itemsList.getCompound(j)));
            }
            ListTag priceItemsList = tradeTag.getList(KEY_PRICE_ITEMS, Tag.TAG_COMPOUND);
            NonNullList<ItemStack> priceItems = NonNullList.create();
            for (int j = 0; j < priceItemsList.size(); j++) {
                priceItems.add(ItemStack.of(priceItemsList.getCompound(j)));
            }
            itemTrades.add(new JeiShopItemTradeData(typeName, items, price, tradeLimit, tradeDirection, priceItems));
        }
        
        List<JeiShopGachaTradeData> gachaTrades = new ArrayList<>();
        ListTag gachaTradesList = tag.getList(KEY_GACHA_TRADES, Tag.TAG_COMPOUND);
        for (int i = 0; i < gachaTradesList.size(); i++) {
            CompoundTag gachaTag = gachaTradesList.getCompound(i);
            String typeName = gachaTag.getString(KEY_TYPE_NAME);
            int gachaPrice = gachaTag.getInt(KEY_GACHA_PRICE);
            ItemStack prizeItem = ItemStack.of(gachaTag.getCompound(KEY_PRIZE_ITEM));
            ListTag gachaPriceItemsList = gachaTag.getList(KEY_PRICE_ITEMS, Tag.TAG_COMPOUND);
            NonNullList<ItemStack> gachaPriceItems = NonNullList.create();
            for (int j = 0; j < gachaPriceItemsList.size(); j++) {
                gachaPriceItems.add(ItemStack.of(gachaPriceItemsList.getCompound(j)));
            }
            gachaTrades.add(new JeiShopGachaTradeData(typeName, prizeItem, gachaPrice, gachaPriceItems));
        }
        
        return new ShopTraderSyncMessage(itemTrades, gachaTrades);
    }
    
    public static void encode(ShopTraderSyncMessage msg, FriendlyByteBuf buf) {
        CompoundTag tag = new CompoundTag();
        
        ListTag itemTradesList = new ListTag();
        for (JeiShopItemTradeData trade : msg.itemTrades) {
            CompoundTag tradeTag = new CompoundTag();
            tradeTag.putString(KEY_TYPE_NAME, trade.typeName());
            tradeTag.putInt(KEY_PRICE, trade.price());
            tradeTag.putInt(KEY_TRADE_LIMIT, trade.tradeLimit());
            if (trade.tradeDirection() != null) {
                tradeTag.putString(KEY_TRADE_DIRECTION, trade.tradeDirection());
            }
            ListTag itemsList = new ListTag();
            for (ItemStack stack : trade.outputItems()) {
                itemsList.add(stack.save(new CompoundTag()));
            }
            tradeTag.put(KEY_OUTPUT_ITEMS, itemsList);
            ListTag priceItemsList = new ListTag();
            for (ItemStack stack : trade.priceItems()) {
                priceItemsList.add(stack.save(new CompoundTag()));
            }
            tradeTag.put(KEY_PRICE_ITEMS, priceItemsList);
            itemTradesList.add(tradeTag);
        }
        tag.put(KEY_ITEM_TRADES, itemTradesList);
        
        ListTag gachaTradesList = new ListTag();
        for (JeiShopGachaTradeData gacha : msg.gachaTrades) {
            CompoundTag gachaTag = new CompoundTag();
            gachaTag.putString(KEY_TYPE_NAME, gacha.typeName());
            gachaTag.putInt(KEY_GACHA_PRICE, gacha.price());
            gachaTag.put(KEY_PRIZE_ITEM, gacha.prizeItem().save(new CompoundTag()));
            ListTag gachaPriceItemsList = new ListTag();
            for (ItemStack stack : gacha.priceItems()) {
                gachaPriceItemsList.add(stack.save(new CompoundTag()));
            }
            gachaTag.put(KEY_PRICE_ITEMS, gachaPriceItemsList);
            gachaTradesList.add(gachaTag);
        }
        tag.put(KEY_GACHA_TRADES, gachaTradesList);
        
        buf.writeNbt(tag);
    }
    
    public static void handle(ShopTraderSyncMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<ShopTraderSyncMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onShopTraderSyncMessage);
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        ctx.get().setPacketHandled(true);
    }
}
