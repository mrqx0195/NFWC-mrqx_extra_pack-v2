package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(MobEffectUtil.class)
public class StatusEffectUtilMixin {
    @Inject(method = "hasDigSpeed", at = @At("RETURN"), cancellable = true)
    private static void mrqx$afterglowHasHaste(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity.hasEffect(MrqxMobEffects.AFTERGLOW.get())) {
            cir.setReturnValue(true);
        }
    }
    
    @Inject(method = "getDigSpeedAmplification", at = @At("RETURN"), cancellable = true)
    private static void mrqx$afterglowHasteAmplifier(LivingEntity entity,
                                                     CallbackInfoReturnable<Integer> cir) {
        if (entity.hasEffect(MrqxMobEffects.AFTERGLOW.get())) {
            cir.setReturnValue(cir.getReturnValue()
                + Objects.requireNonNull(entity.getEffect(MrqxMobEffects.AFTERGLOW.get())).getAmplifier());
        }
    }
}
