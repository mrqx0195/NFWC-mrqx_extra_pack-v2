package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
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
@Mixin(PathNavigation.class)
public class MobNavigationMixin {
    @Shadow
    @Final
    protected Level level;
    
    @Inject(method = "isStableDestination", at = @At("RETURN"), cancellable = true)
    private void injectAllowIridescencePathfinding(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue()) {
            return;
        }
        BlockState state = level.getBlockState(pos);
        if (state.getFluidState().is(net.minecraft.tags.FluidTags.WATER)) {
            cir.setReturnValue(true);
        }
    }
}
