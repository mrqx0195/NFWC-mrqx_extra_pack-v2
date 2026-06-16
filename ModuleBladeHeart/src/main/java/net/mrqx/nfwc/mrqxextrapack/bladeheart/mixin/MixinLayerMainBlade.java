package net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import jp.nyatla.nymmd.MmdMotionPlayerGL2;
import mods.flammpfeil.slashblade.client.renderer.layers.LayerMainBlade;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * TODO: 移入 mrqxSBCore
 */
@Mixin(value = LayerMainBlade.class, remap = false)
public class MixinLayerMainBlade {
    @WrapOperation(method = "lambda$render$4", at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(DD)D", ordinal = 0))
    private double wrapMinSpeedFix(double a, double b, Operation<Double> original, @Local(name = "combo") ComboState combo) {
        return original.call(a, b) / combo.getSpeed();
    }
    
    @WrapOperation(method = "lambda$render$4", at = @At(value = "INVOKE", target = "Ljp/nyatla/nymmd/MmdMotionPlayerGL2;updateMotion(F)V"))
    private void wrapUpdateMotionSpeedFix(MmdMotionPlayerGL2 instance, float v, Operation<Void> original,
                                          @Local(name = "combo") ComboState combo, @Local(name = "start") double start) {
        float speed = combo.getSpeed();
        double elapsed = v - start;
        double adjustedTime = start + elapsed * speed;
        original.call(instance, (float) adjustedTime);
    }
}
