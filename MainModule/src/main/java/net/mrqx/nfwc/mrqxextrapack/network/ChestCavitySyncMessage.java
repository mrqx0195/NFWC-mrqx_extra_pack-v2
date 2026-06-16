package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.util.ClientUtils;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ChestCavitySyncMessage {
    @Nullable
    public CompoundTag chestCavityInstance;
    
    public ChestCavitySyncMessage() {
    }
    
    public ChestCavitySyncMessage(CompoundTag chestCavityInstance) {
        this.chestCavityInstance = chestCavityInstance;
    }
    
    public static ChestCavitySyncMessage decode(FriendlyByteBuf buf) {
        ChestCavitySyncMessage msg = new ChestCavitySyncMessage();
        msg.chestCavityInstance = Objects.requireNonNull(buf.readAnySizeNbt());
        return msg;
    }
    
    public static void encode(ChestCavitySyncMessage msg, FriendlyByteBuf buf) {
        buf.writeNbt(msg.chestCavityInstance);
    }
    
    public static void handle(ChestCavitySyncMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<ChestCavitySyncMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onChestCavitySyncMessage);
        
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        
        ctx.get().setPacketHandled(true);
    }
}
