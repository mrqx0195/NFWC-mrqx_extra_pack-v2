package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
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
@Mixin(KelpBlock.class)
public abstract class KelpBlockMixin extends GrowingPlantHeadBlock {
    protected KelpBlockMixin(Properties properties, net.minecraft.core.Direction growthDirection,
                             net.minecraft.world.phys.shapes.VoxelShape shape, boolean waterloggable,
                             double growChance) {
        super(properties, growthDirection, shape, waterloggable, growChance);
    }
    
    @Inject(method = "getStateForPlacement", at = @At("HEAD"), cancellable = true)
    private void mrqx$placeIridescentKelp(BlockPlaceContext ctx, CallbackInfoReturnable<BlockState> cir) {
        if (Iridescence.isIridescence(ctx.getLevel(), ctx.getClickedPos())) {
            BlockState blockState = ctx.getLevel().getBlockState(ctx.getClickedPos().relative(this.growthDirection));
            if (blockState.is(MrqxBlocks.IRIDESCENT_KELP_PLANT.get())
                || blockState.is(MrqxBlocks.IRIDESCENT_KELP.get())) {
                cir.setReturnValue(MrqxBlocks.IRIDESCENT_KELP_PLANT.get().defaultBlockState());
            }
            cir.setReturnValue(MrqxBlocks.IRIDESCENT_KELP.get().defaultBlockState());
        }
    }
}
