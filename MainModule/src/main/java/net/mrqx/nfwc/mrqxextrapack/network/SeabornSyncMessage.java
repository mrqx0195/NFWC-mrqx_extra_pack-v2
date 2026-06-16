package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.util.ClientUtils;

import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SeabornSyncMessage {
    public int entityId;
    @Nullable
    public CompoundTag tag;
    
    public SeabornSyncMessage() {
    }
    
    public SeabornSyncMessage(int entityId, CompoundTag tag) {
        this.entityId = entityId;
        this.tag = tag;
    }
    
    public static SeabornSyncMessage decode(FriendlyByteBuf buf) {
        SeabornSyncMessage msg = new SeabornSyncMessage();
        msg.entityId = buf.readInt();
        msg.tag = buf.readAnySizeNbt();
        return msg;
    }
    
    public static void encode(SeabornSyncMessage msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityId);
        buf.writeNbt(msg.tag);
    }
    
    public static void handle(SeabornSyncMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<SeabornSyncMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onSeabornSyncMessage);
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        ctx.get().setPacketHandled(true);
    }
}
