package net.mrqx.nfwc.mrqxextrapack.mixin.client;

import net.minecraft.client.renderer.GameRenderer;
import net.mrqx.nfwc.mrqxextrapack.client.shader.ColorlessEffect;
import net.mrqx.nfwc.mrqxextrapack.client.shader.IridescenceShader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {
    @Inject(method = "resize", at = @At("HEAD"))
    private void injectResize(int width, int height, CallbackInfo callbackInfo) {
        ColorlessEffect.onResize(width, height);
        IridescenceShader.onResize(width, height);
    }
    
    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;flush()V",
            shift = At.Shift.AFTER
        )
    )
    private void injectRender(float partialTicks, long nanoTime, boolean renderLevel, CallbackInfo ci) {
        ColorlessEffect.onRenderGuiOverlayEvent(partialTicks);
        IridescenceShader.render(partialTicks);
    }
}
