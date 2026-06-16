package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(PostChain.class)
public abstract class PostEffectProcessorMixin {
    @Shadow
    private float time;
    @Final
    @Shadow
    private String name;
    @Final
    @Shadow
    private List<PostPass> passes;
    @Shadow
    private float lastStamp;
    
    @Inject(method = "process", at = @At("HEAD"), cancellable = true)
    private void mrqx$customShaderTiming(float partialTicks, CallbackInfo ci) {
        if (this.name.contains("mrqx_extra_pack")) {
            if (partialTicks < this.lastStamp) {
                this.time += 1.0F - this.lastStamp;
                this.time += partialTicks;
            } else {
                this.time += partialTicks - this.lastStamp;
            }
            this.lastStamp = partialTicks;
            while (this.time > 2.0F) {
                this.time -= 4000.0F;
            }
            for (PostPass pass : this.passes) {
                pass.process(this.time / 4000.0F);
            }
            ci.cancel();
        }
    }
}
