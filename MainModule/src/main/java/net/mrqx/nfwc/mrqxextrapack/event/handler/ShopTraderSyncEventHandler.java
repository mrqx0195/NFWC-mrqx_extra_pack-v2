package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkDirection;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopGachaTradeData;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.JeiShopItemTradeData;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.network.ShopTraderSyncMessage;
import net.mrqx.nfwc.mrqxextrapack.util.js.ShopTraderDataExtractor;

import java.util.List;

@Mod.EventBusSubscriber
public final class ShopTraderSyncEventHandler {
    @SubscribeEvent
    public static void onPlayerLoggedInEvent(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer serverPlayer)) {
            return;
        }
        
        List<JeiShopItemTradeData> itemTrades = ShopTraderDataExtractor.extractItemTraderTrades();
        List<JeiShopGachaTradeData> gachaTrades = ShopTraderDataExtractor.extractGachaTrades();
        
        NetworkManager.INSTANCE.sendTo(
            new ShopTraderSyncMessage(itemTrades, gachaTrades),
            serverPlayer.connection.connection,
            NetworkDirection.PLAY_TO_CLIENT
        );
    }
}
