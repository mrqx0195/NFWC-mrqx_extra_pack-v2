package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.animal.AbstractFish;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(targets = "net.minecraft.world.entity.animal.AbstractFish$FishMoveControl")
public class FishMoveControlMixin extends MoveControl {
    @Final
    @Shadow
    private AbstractFish fish;
    
    public FishMoveControlMixin(Mob entity) {
        super(entity);
    }
    
    @ModifyArg(method = "tick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/util/Mth;atan2(DD)D"), index = 0)
    private double mrqx$invertAtan2Y(double y) {
        if (Iridescence.isUnderEffect(fish)) {
            return -y;
        }
        return y;
    }
    
    @ModifyArg(method = "tick", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/util/Mth;atan2(DD)D"), index = 1)
    private double mrqx$invertAtan2X(double x) {
        if (Iridescence.isUnderEffect(fish)) {
            return -x;
        }
        return x;
    }
}
