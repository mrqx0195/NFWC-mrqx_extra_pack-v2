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

public class ElementalInjurySyncMessage {
    public int entityId;
    @Nullable
    public CompoundTag tag;
    
    public ElementalInjurySyncMessage() {
    }
    
    public ElementalInjurySyncMessage(int entityId, CompoundTag tag) {
        this.entityId = entityId;
        this.tag = tag;
    }
    
    public static ElementalInjurySyncMessage decode(FriendlyByteBuf buf) {
        ElementalInjurySyncMessage msg = new ElementalInjurySyncMessage();
        msg.entityId = buf.readInt();
        msg.tag = buf.readAnySizeNbt();
        return msg;
    }
    
    public static void encode(ElementalInjurySyncMessage msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.entityId);
        buf.writeNbt(msg.tag);
    }
    
    public static void handle(ElementalInjurySyncMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<ElementalInjurySyncMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onElementalInjurySyncMessage);
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        ctx.get().setPacketHandled(true);
    }
}
