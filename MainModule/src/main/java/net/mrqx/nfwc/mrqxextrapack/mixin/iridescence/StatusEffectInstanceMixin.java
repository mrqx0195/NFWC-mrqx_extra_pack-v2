package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.nfwc.mrqxextrapack.mobeffect.EffectIridescentCooldown;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(MobEffectInstance.class)
public abstract class StatusEffectInstanceMixin {
    @Shadow
    public abstract MobEffect getEffect();
    
    @Shadow
    private int amplifier;
    
    @Inject(method = "tick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/effect/MobEffectInstance;tickDownDuration()I"),
        locals = LocalCapture.NO_CAPTURE)
    private void mrqx$onTick(LivingEntity entity, Runnable onExpirationRunnable,
                             CallbackInfoReturnable<Boolean> cir) {
        MobEffect effect = getEffect();
        if (effect instanceof EffectIridescentCooldown cooldown) {
            cooldown.applyEffectTick(entity, this.amplifier);
        }
    }
}
