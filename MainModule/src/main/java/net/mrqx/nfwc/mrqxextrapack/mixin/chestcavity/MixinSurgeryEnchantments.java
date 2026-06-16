package net.mrqx.nfwc.mrqxextrapack.mixin.chestcavity;

import net.tigereye.chestcavity.enchantments.AdvanceSurgery;
import net.tigereye.chestcavity.enchantments.PainlessSurgery;
import net.tigereye.chestcavity.enchantments.SafeSurgery;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = {
    AdvanceSurgery.class,
    PainlessSurgery.class,
    SafeSurgery.class
}, remap = false
)
public class MixinSurgeryEnchantments {
    @Inject(method = "isDiscoverable()Z", at = @At("RETURN"), cancellable = true)
    private void injectIsDiscoverable(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
