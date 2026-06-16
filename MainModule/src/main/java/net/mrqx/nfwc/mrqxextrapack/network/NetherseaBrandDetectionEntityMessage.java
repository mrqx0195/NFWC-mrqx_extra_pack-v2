package net.mrqx.nfwc.mrqxextrapack.network;

import it.unimi.dsi.fastutil.ints.Int2BooleanMap;
import it.unimi.dsi.fastutil.ints.Int2BooleanRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntRBTreeMap;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.util.ClientUtils;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class NetherseaBrandDetectionEntityMessage {
    public static final Int2BooleanMap ENTITY_FLAG_MAP = new Int2BooleanRBTreeMap();
    public static final Int2IntMap ENTITY_TICK_MAP = new Int2IntRBTreeMap();
    
    public int entityId;
    
    public NetherseaBrandDetectionEntityMessage() {
    }
    
    public NetherseaBrandDetectionEntityMessage(int entityId) {
        this.entityId = entityId;
    }
    
    public static NetherseaBrandDetectionEntityMessage decode(FriendlyByteBuf buf) {
        NetherseaBrandDetectionEntityMessage msg = new NetherseaBrandDetectionEntityMessage();
        msg.entityId = buf.readInt();
        return msg;
    }
    
    public static void encode(NetherseaBrandDetectionEntityMessage msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityId);
    }
    
    public static void handle(NetherseaBrandDetectionEntityMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<NetherseaBrandDetectionEntityMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onNetherseaBrandDetectionEntityMessage);
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        ctx.get().setPacketHandled(true);
    }
}
