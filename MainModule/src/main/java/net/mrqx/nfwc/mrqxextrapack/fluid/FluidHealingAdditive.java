package net.mrqx.nfwc.mrqxextrapack.fluid;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import javax.annotation.Nullable;

public abstract class FluidHealingAdditive extends ForgeFlowingFluid {
    public static final Properties PROPERTIES =
        new Properties(MrqxFluids.HEALING_ADDITIVE_TYPE, MrqxFluids.HEALING_ADDITIVE, MrqxFluids.FLOWING_HEALING_ADDITIVE)
            .block(MrqxBlocks.HEALING_ADDITIVE_FLUID_BLOCK)
            .bucket(MrqxItems.HEALING_ADDITIVE_BUCKET);
    
    public FluidHealingAdditive() {
        super(PROPERTIES);
    }
    
    @Override
    @Nullable
    public ParticleOptions getDripParticle() {
        return ParticleTypes.DRIPPING_WATER;
    }
    
    public static class Flowing extends FluidHealingAdditive {
        public Flowing() {
            super();
            this.registerDefaultState(this.getStateDefinition().any().setValue(LEVEL, 7));
        }
        
        @Override
        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }
        
        @Override
        public int getAmount(FluidState state) {
            return state.getValue(LEVEL);
        }
        
        @Override
        public boolean isSource(FluidState state) {
            return false;
        }
    }
    
    public static class Source extends FluidHealingAdditive {
        public Source() {
            super();
        }
        
        @Override
        public int getAmount(FluidState state) {
            return 8;
        }
        
        @Override
        public boolean isSource(FluidState state) {
            return true;
        }
    }
}
