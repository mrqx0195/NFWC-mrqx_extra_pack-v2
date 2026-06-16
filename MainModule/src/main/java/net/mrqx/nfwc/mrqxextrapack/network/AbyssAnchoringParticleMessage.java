package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.util.ClientUtils;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class AbyssAnchoringParticleMessage {
    public double x;
    public double y;
    public double z;
    public int duration;
    public int r;
    public int g;
    public int b;
    public float a;
    public float start;
    public float inc;
    public float end;
    public boolean flag;
    
    public AbyssAnchoringParticleMessage() {
    }
    
    public AbyssAnchoringParticleMessage(double x, double y, double z, int duration, int r, int g, int b, float a, float start, float inc, float end, boolean flag) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.duration = duration;
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        this.start = start;
        this.inc = inc;
        this.end = end;
        this.flag = flag;
    }
    
    public static AbyssAnchoringParticleMessage decode(FriendlyByteBuf buf) {
        AbyssAnchoringParticleMessage msg = new AbyssAnchoringParticleMessage();
        msg.x = buf.readDouble();
        msg.y = buf.readDouble();
        msg.z = buf.readDouble();
        msg.duration = buf.readInt();
        msg.r = buf.readInt();
        msg.g = buf.readInt();
        msg.b = buf.readInt();
        msg.a = buf.readFloat();
        msg.start = buf.readFloat();
        msg.inc = buf.readFloat();
        msg.end = buf.readFloat();
        msg.flag = buf.readBoolean();
        return msg;
    }
    
    public static void encode(AbyssAnchoringParticleMessage msg, FriendlyByteBuf buf) {
        buf.writeDouble(msg.x);
        buf.writeDouble(msg.y);
        buf.writeDouble(msg.z);
        buf.writeInt(msg.duration);
        buf.writeInt(msg.r);
        buf.writeInt(msg.g);
        buf.writeInt(msg.b);
        buf.writeFloat(msg.a);
        buf.writeFloat(msg.start);
        buf.writeFloat(msg.inc);
        buf.writeFloat(msg.end);
        buf.writeBoolean(msg.flag);
    }
    
    public static void handle(AbyssAnchoringParticleMessage msg, Supplier<NetworkEvent.Context> ctx) {
        Consumer<AbyssAnchoringParticleMessage> handler = DistExecutor.safeCallWhenOn(Dist.CLIENT, () -> ClientUtils::onAbyssAnchoringParticleMessage);
        
        if (handler != null) {
            ctx.get().enqueueWork(() -> handler.accept(msg));
        }
        
        ctx.get().setPacketHandled(true);
    }
}
