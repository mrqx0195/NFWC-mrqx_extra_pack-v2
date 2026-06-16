/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;
import net.mrqx.nfwc.mrqxextrapack.client.shader.IridescenceShader;

import java.util.function.Supplier;

public record IridescenceShaderMessage(boolean load) {
    public static void encode(IridescenceShaderMessage msg, FriendlyByteBuf buf) {
        buf.writeBoolean(msg.load);
    }
    
    public static IridescenceShaderMessage decode(FriendlyByteBuf buf) {
        return new IridescenceShaderMessage(buf.readBoolean());
    }
    
    public static void handle(IridescenceShaderMessage msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() ->
            DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                if (msg.load) {
                    IridescenceShader.load();
                } else {
                    IridescenceShader.unload();
                }
            })
        );
        ctx.get().setPacketHandled(true);
    }
}
