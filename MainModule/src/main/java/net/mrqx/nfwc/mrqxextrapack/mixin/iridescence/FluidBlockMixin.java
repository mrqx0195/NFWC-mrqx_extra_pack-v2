package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(LiquidBlock.class)
public class FluidBlockMixin {
    @Inject(method = "neighborChanged", at = @At("HEAD"))
    private void mrqx$onNeighborChanged(BlockState state, Level level, BlockPos pos, Block block,
                                        BlockPos fromPos, boolean isMoving, CallbackInfo ci) {
        FluidState neighborFluid = level.getFluidState(fromPos);
        if (neighborFluid.isEmpty()) {
            return;
        }
        FluidState selfFluid = level.getFluidState(pos);
        if (!Iridescence.isIridescence(selfFluid) || Iridescence.isIridescence(neighborFluid)) {
            return;
        }
        if (!selfFluid.isSource()) {
            level.setBlock(pos, Iridescence.getRandomColorBlock(level, "glazed_terracotta")
                .defaultBlockState(), 3);
        }
    }
}
