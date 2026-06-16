/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.KelpBlock;
import net.minecraft.world.level.block.KelpPlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;

public class BlockIridescentKelp extends KelpBlock {
    public BlockIridescentKelp(Properties properties) {
        super(properties);
    }
    
    @Override
    protected boolean canAttachTo(BlockState state) {
        return state.is(MrqxBlocks.IRIDESCENCE.get());
    }
    
    @Override
    public FluidState getFluidState(BlockState state) {
        return MrqxFluids.IRIDESCENCE_STILL.get().getSource(false);
    }
    
    @Override
    protected Block getBodyBlock() {
        return MrqxBlocks.IRIDESCENT_KELP_PLANT.get();
    }
    
    public static class Plant extends KelpPlantBlock {
        public Plant(Properties properties) {
            super(properties);
        }
        
        @Override
        public FluidState getFluidState(BlockState state) {
            return MrqxFluids.IRIDESCENCE_STILL.get().getSource(false);
        }
        
        @Override
        protected GrowingPlantHeadBlock getHeadBlock() {
            return MrqxBlocks.IRIDESCENT_KELP.get();
        }
    }
}
