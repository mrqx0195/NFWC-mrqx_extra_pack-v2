package net.mrqx.nfwc.mrqxextrapack.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexConsumer;
import icyllis.modernui.mc.text.GLBakedGlyph;
import icyllis.modernui.mc.text.TextLayout;
import net.minecraft.client.renderer.MultiBufferSource;
import net.mrqx.nfwc.mrqxextrapack.client.util.TextUtils;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextLayout.class)
public abstract class MixinTextLayout {
    @Inject(
        method = "drawText(Lorg/joml/Matrix4f;Lnet/minecraft/client/renderer/MultiBufferSource;FFIIIIZIZFII)F",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;endVertex()V",
            ordinal = 3,
            shift = At.Shift.AFTER,
            remap = false
        ),
        remap = false
    )
    private void injectDrawText(
        Matrix4f matrix,
        MultiBufferSource source,
        float x, float top, int r, int g, int b, int a,
        boolean isShadow, int preferredMode, boolean polygonOffset,
        float uniformScale, int bgColor, int packedLight,
        CallbackInfoReturnable<Float> cir,
        @Local(name = "builder") VertexConsumer builder,
        @Local(name = "glyph") GLBakedGlyph glyph,
        @Local(name = "rx") float rx,
        @Local(name = "ry") float ry,
        @Local(name = "w") float w,
        @Local(name = "h") float h,
        @Local(name = "invDensity") float invDensity,
        @Local(name = "upSkew") float upSkew,
        @Local(name = "downSkew") float downSkew
    ) {
        TextUtils.injectDrawTextRender(matrix, r, g, b, a, isShadow, packedLight, builder, glyph, rx, ry, w, h, invDensity, upSkew, downSkew);
    }
}