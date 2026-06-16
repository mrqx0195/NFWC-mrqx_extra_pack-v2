/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.client.shader;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

import javax.annotation.Nullable;

@OnlyIn(Dist.CLIENT)
public final class IridescenceShader {
    private static final Minecraft MINECRAFT = Minecraft.getInstance();
    @Nullable
    private static PostChain postChain;
    
    public static void load() {
        if (postChain != null) {
            postChain.close();
            postChain = null;
        }
        try {
            postChain = new PostChain(
                MINECRAFT.getTextureManager(),
                MINECRAFT.getResourceManager(),
                MINECRAFT.getMainRenderTarget(),
                MrqxExtraPack.prefix("shaders/post/iridescence.json")
            );
            postChain.resize(MINECRAFT.getWindow().getWidth(), MINECRAFT.getWindow().getHeight());
        } catch (Exception e) {
            MrqxExtraPack.LOGGER.error("Failed to load iridescence shader", e);
        }
    }
    
    public static void unload() {
        if (postChain != null) {
            postChain.close();
            postChain = null;
        }
    }
    
    public static void render(float partialTicks) {
        if (postChain != null) {
            postChain.process(partialTicks);
            MINECRAFT.getMainRenderTarget().bindWrite(true);
        }
    }
    
    public static void onResize(int width, int height) {
        if (postChain != null) {
            postChain.resize(width, height);
        }
    }
}
