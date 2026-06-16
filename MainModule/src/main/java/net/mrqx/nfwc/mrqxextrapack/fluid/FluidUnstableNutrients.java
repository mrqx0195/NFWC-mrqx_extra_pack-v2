package net.mrqx.nfwc.mrqxextrapack.fluid;

import com.github.elenterius.biomancy.util.ExplosionUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import javax.annotation.Nullable;

public abstract class FluidUnstableNutrients extends ForgeFlowingFluid {
    public static final ForgeFlowingFluid.Properties PROPERTIES =
        new Properties(MrqxFluids.UNSTABLE_NUTRIENTS_TYPE, MrqxFluids.UNSTABLE_NUTRIENTS, MrqxFluids.FLOWING_UNSTABLE_NUTRIENTS)
            .explosionResistance(0)
            .block(MrqxBlocks.UNSTABLE_NUTRIENTS_FLUID_BLOCK)
            .bucket(MrqxItems.UNSTABLE_NUTRIENTS_BUCKET);
    
    public FluidUnstableNutrients() {
        super(PROPERTIES);
    }
    
    @Override
    protected boolean isRandomlyTicking() {
        return true;
    }
    
    @Override
    public void animateTick(Level level, BlockPos pos, FluidState state, RandomSource random) {
        if (!state.isSource() && !state.getValue(FALLING)) {
            if (random.nextInt(64) == 0) {
                level.playLocalSound((double) pos.getX() + 0.5D, (double) pos.getY() + 0.5D, (double) pos.getZ() + 0.5D, SoundEvents.WATER_AMBIENT, SoundSource.BLOCKS, random.nextFloat() * 0.25F + 0.75F, random.nextFloat() + 0.5F, false);
            }
        } else if (random.nextInt(10) == 0) {
            level.addParticle(ParticleTypes.UNDERWATER, (double) pos.getX() + random.nextDouble(), (double) pos.getY() + random.nextDouble(), (double) pos.getZ() + random.nextDouble(), 0.0D, 0.0D, 0.0D);
        }
    }
    
    @Override
    public void randomTick(Level level, BlockPos pos, FluidState state, RandomSource random) {
        super.randomTick(level, pos, state, random);
        if (random.nextInt(2) == 0) {
            Vec3 center = pos.getCenter();
            int amount = this.getAmount(state);
            float radius = 0.5f + amount / 8f * 1.5f;
            if (level.dimensionType().ultraWarm()) {
                radius *= 2;
            }
            if (amount < 8) {
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 11);
            }
            ExplosionUtil.explodeIncendiary(level, null, center.x, center.y, center.z, radius, Level.ExplosionInteraction.BLOCK);
        }
    }
    
    @Override
    @Nullable
    public ParticleOptions getDripParticle() {
        return ParticleTypes.DRIPPING_WATER;
    }
    
    public static class Flowing extends FluidUnstableNutrients {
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
    
    public static class Source extends FluidUnstableNutrients {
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
