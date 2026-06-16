package net.mrqx.nfwc.mrqxextrapack.client.util;

import com.mojang.blaze3d.vertex.VertexConsumer;
import icyllis.modernui.mc.text.GLBakedGlyph;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class TextUtils {
    public static final int MRQX_COLOR = 0x1F1E33;
    
    public static void injectDrawTextRender(Matrix4f matrix, int r, int g, int b, int a, boolean isShadow, int packedLight, VertexConsumer builder, GLBakedGlyph glyph, float rx, float ry, float w, float h, float invDensity, float upSkew, float downSkew) {
        int color = (r << 16) | (g << 8) | b;
        if (color != MRQX_COLOR || isShadow) {
            return;
        }
        
        int outlineR = 0xE0;
        int outlineG = 0xE1;
        int outlineB = 0xCC;
        
        int[] dx = {-1, 0, 1, -1, 1, -1, 0, 1};
        int[] dy = {-1, -1, -1, 0, 0, 1, 1, 1};
        
        for (int i = 0; i < dx.length; i++) {
            float offX = dx[i] * invDensity * 0.6F;
            float offY = dy[i] * invDensity * 0.6F;
            
            float shiftedRx = rx + offX;
            float shiftedRy = ry + offY;
            
            builder.vertex(matrix, shiftedRx + upSkew, shiftedRy, -0.005F)
                .color(outlineR, outlineG, outlineB, a)
                .uv(glyph.u1, glyph.v1)
                .uv2(packedLight)
                .endVertex();
            builder.vertex(matrix, shiftedRx + downSkew, shiftedRy + h, -0.005F)
                .color(outlineR, outlineG, outlineB, a)
                .uv(glyph.u1, glyph.v2)
                .uv2(packedLight)
                .endVertex();
            builder.vertex(matrix, shiftedRx + w + downSkew, shiftedRy + h, -0.005F)
                .color(outlineR, outlineG, outlineB, a)
                .uv(glyph.u2, glyph.v2)
                .uv2(packedLight)
                .endVertex();
            builder.vertex(matrix, shiftedRx + w + upSkew, shiftedRy, -0.005F)
                .color(outlineR, outlineG, outlineB, a)
                .uv(glyph.u2, glyph.v1)
                .uv2(packedLight)
                .endVertex();
        }
    }
}
