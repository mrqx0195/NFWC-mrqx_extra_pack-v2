package net.mrqx.nfwc.mrqxextrapack.client.shader;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorPostChain;

import javax.annotation.Nullable;
import java.util.List;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(Dist.CLIENT)
public final class ColorlessEffect {
    public static float saturationLevel = 1.0f;
    
    @Nullable
    private static PostChain postChain;
    private static final Minecraft MINECRAFT = Minecraft.getInstance();
    
    public static void loadPostChain() {
        if (postChain != null) {
            postChain.close();
            postChain = null;
        }
        
        try {
            postChain = new PostChain(
                MINECRAFT.getTextureManager(),
                MINECRAFT.getResourceManager(),
                MINECRAFT.getMainRenderTarget(),
                ResourceLocation.withDefaultNamespace("shaders/post/desaturate.json")
            );
            onResize(MINECRAFT.getWindow().getWidth(), MINECRAFT.getWindow().getHeight());
        } catch (Exception e) {
            MrqxExtraPack.LOGGER.error("Failed to load post chain.", e);
        }
    }
    
    public static void onRenderGuiOverlayEvent(float partialTicks) {
        if (postChain == null || saturationLevel >= 1f) {
            return;
        }
        
        if (postChain instanceof AccessorPostChain accessorPostChain) {
            List<PostPass> passes = accessorPostChain.getPasses();
            
            if (!passes.isEmpty()) {
                PostPass firstPass = passes.get(0);
                float clampedValue = Mth.clamp(saturationLevel, 0.0f, 1.0f);
                firstPass.getEffect().safeGetUniform("Saturation").set(clampedValue);
            }
            
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.resetTextureMatrix();
            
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