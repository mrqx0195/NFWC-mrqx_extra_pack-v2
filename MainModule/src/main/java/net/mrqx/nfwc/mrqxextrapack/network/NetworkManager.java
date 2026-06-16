package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public class NetworkManager {
    private static final String PROTOCOL_VERSION = FMLLoader.getLoadingModList().getModFileById(MrqxExtraPack.MODID).versionString();
    
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
        MrqxExtraPack.prefix("main_channel"), () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
    
    public static void register() {
        int id = 0;
        INSTANCE.registerMessage(id++, ChestCavitySyncMessage.class, ChestCavitySyncMessage::encode, ChestCavitySyncMessage::decode,
            ChestCavitySyncMessage::handle);
        INSTANCE.registerMessage(id++, AbyssAnchoringParticleMessage.class, AbyssAnchoringParticleMessage::encode, AbyssAnchoringParticleMessage::decode,
            AbyssAnchoringParticleMessage::handle);
        INSTANCE.registerMessage(id++, SeabornSyncMessage.class, SeabornSyncMessage::encode, SeabornSyncMessage::decode,
            SeabornSyncMessage::handle);
        INSTANCE.registerMessage(id++, ElementalInjurySyncMessage.class, ElementalInjurySyncMessage::encode, ElementalInjurySyncMessage::decode,
            ElementalInjurySyncMessage::handle);
        INSTANCE.registerMessage(id++, NetherseaBrandDetectionEntityMessage.class, NetherseaBrandDetectionEntityMessage::encode, NetherseaBrandDetectionEntityMessage::decode,
            NetherseaBrandDetectionEntityMessage::handle);
        INSTANCE.registerMessage(id++, IridescenceShaderMessage.class, IridescenceShaderMessage::encode, IridescenceShaderMessage::decode,
            IridescenceShaderMessage::handle);
        INSTANCE.registerMessage(id++, ShopTraderSyncMessage.class, ShopTraderSyncMessage::encode, ShopTraderSyncMessage::decode,
            ShopTraderSyncMessage::handle);
    }
    
    public static void sendShaderReload(ServerPlayer player, boolean load) {
        INSTANCE.sendTo(new IridescenceShaderMessage(load), player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    }
}
