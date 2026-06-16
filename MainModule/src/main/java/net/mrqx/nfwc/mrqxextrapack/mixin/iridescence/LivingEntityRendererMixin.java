package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin {
    @Inject(method = "isShaking", at = @At("RETURN"), cancellable = true)
    private void injectShakeUnderIridescence(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(cir.getReturnValue() || Iridescence.isUnderEffect(entity));
    }
}
