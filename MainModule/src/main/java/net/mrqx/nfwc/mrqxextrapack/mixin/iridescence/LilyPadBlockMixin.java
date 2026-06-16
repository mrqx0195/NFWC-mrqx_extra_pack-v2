package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.WaterlilyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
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
@Mixin(WaterlilyBlock.class)
public class LilyPadBlockMixin {
    @Inject(method = "mayPlaceOn", at = @At("RETURN"), cancellable = true)
    private void injectMayPlaceOn(BlockState state, BlockGetter level, BlockPos pos,
                                  CallbackInfoReturnable<Boolean> cir) {
        if (level.getFluidState(pos).is(FluidTags.WATER)
            && level.getFluidState(pos.above()).getType().equals(Fluids.EMPTY)) {
            cir.setReturnValue(true);
        }
    }
}
