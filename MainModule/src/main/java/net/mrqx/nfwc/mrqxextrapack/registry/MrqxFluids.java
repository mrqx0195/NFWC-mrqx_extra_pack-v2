package net.mrqx.nfwc.mrqxextrapack.registry;

import com.github.elenterius.biomancy.fluid.TintedFluidType;
import com.github.elenterius.biomancy.util.ExplosionUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FastColor;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fluids.FluidInteractionRegistry;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.fluid.FluidHealingAdditive;
import net.mrqx.nfwc.mrqxextrapack.fluid.FluidIridescence;
import net.mrqx.nfwc.mrqxextrapack.fluid.FluidUnstableNutrients;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;

import java.util.function.Consumer;

public final class MrqxFluids {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, MrqxExtraPack.MODID);
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(ForgeRegistries.FLUIDS, MrqxExtraPack.MODID);
    
    /**
     * —————————— 营养液 ——————————
     */
    public static final RegistryObject<TintedFluidType> UNSTABLE_NUTRIENTS_TYPE = FLUID_TYPES.register("unstable_nutrients", () -> new TintedFluidType(FluidType.Properties.create()
        .canSwim(false)
        .canDrown(false)
        .pathType(BlockPathTypes.LAVA)
        .adjacentPathType(null)
        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
        .lightLevel(10)
        .density(1700)
        .viscosity(2500)
        .temperature(350),
        0xDDFFAC2A));
    public static final RegistryObject<ForgeFlowingFluid> UNSTABLE_NUTRIENTS = FLUIDS.register("unstable_nutrients", FluidUnstableNutrients.Source::new);
    public static final RegistryObject<ForgeFlowingFluid> FLOWING_UNSTABLE_NUTRIENTS = FLUIDS.register("flowing_unstable_nutrients", FluidUnstableNutrients.Flowing::new);
    
    /**
     * —————————— 治愈添加物 ——————————
     */
    public static final RegistryObject<TintedFluidType> HEALING_ADDITIVE_TYPE = FLUID_TYPES.register("healing_additive", () -> new TintedFluidType(FluidType.Properties.create()
        .fallDistanceModifier(0F)
        .canExtinguish(true)
        .canConvertToSource(true)
        .supportsBoating(true)
        .canSwim(true)
        .canHydrate(true)
        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
        .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
        .pathType(BlockPathTypes.WATER)
        .adjacentPathType(BlockPathTypes.WATER),
        0xDD2CD758));
    public static final RegistryObject<ForgeFlowingFluid> HEALING_ADDITIVE = FLUIDS.register("healing_additive", FluidHealingAdditive.Source::new);
    public static final RegistryObject<ForgeFlowingFluid> FLOWING_HEALING_ADDITIVE = FLUIDS.register("flowing_healing_additive", FluidHealingAdditive.Flowing::new);
    
    /**
     * —————————— 虹彩流体 ——————————
     */
    public static final RegistryObject<FluidType> IRIDESCENCE_TYPE = FLUID_TYPES.register("iridescence", () -> new FluidType(FluidType.Properties.create()
        .descriptionId("fluid.mrqx_extra_pack.iridescence")
        .fallDistanceModifier(0F)
        .canExtinguish(true)
        .canConvertToSource(true)
        .supportsBoating(true)
        .canSwim(true)
        .canHydrate(true)
        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
        .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH)
        .pathType(BlockPathTypes.WATER)
        .adjacentPathType(BlockPathTypes.WATER)) {
        @Override
        public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
            consumer.accept(new IClientFluidTypeExtensions() {
                private static final ResourceLocation IRIDESCENCE = MrqxExtraPack.prefix("block/iridescence");
                
                @Override
                public ResourceLocation getStillTexture() {
                    return IRIDESCENCE;
                }
                
                @Override
                public ResourceLocation getFlowingTexture() {
                    return IRIDESCENCE;
                }
                
                @Override
                public int getTintColor(FluidState state, BlockAndTintGetter getter, BlockPos pos) {
                    return FastColor.ABGR32.opaque(Iridescence.getPosBasedColor(pos));
                }
            });
        }
    });
    public static final RegistryObject<ForgeFlowingFluid> IRIDESCENCE_STILL = FLUIDS.register("iridescence", FluidIridescence.Source::new);
    public static final RegistryObject<ForgeFlowingFluid> IRIDESCENCE_FLOWING = FLUIDS.register("flowing_iridescence", FluidIridescence.Flowing::new);
    
    public static void registerInteractions() {
        FluidInteractionRegistry.addInteraction(UNSTABLE_NUTRIENTS_TYPE.get(), new FluidInteractionRegistry.InteractionInformation((level, currentPos, relativePos, currentState) -> {
            FluidState fluidState = level.getFluidState(relativePos);
            return !fluidState.isEmpty() && fluidState.isSource() && !fluidState.getFluidType().equals(UNSTABLE_NUTRIENTS_TYPE.get());
        },
            (level, currentPos, relativePos, currentState) -> {
                level.levelEvent(1501, currentPos, 0);
                Vec3 center = currentPos.getCenter();
                int amount = currentState.getAmount();
                float radius = 0.5f + amount / 8f * 1.5f;
                if (level.dimensionType().ultraWarm()) {
                    radius *= 2;
                }
                if (amount < 8) {
                    level.setBlockAndUpdate(currentPos, ForgeEventFactory.fireFluidPlaceBlockEvent(level, currentPos, currentPos, Blocks.AIR.defaultBlockState()));
                }
                level.setBlockAndUpdate(relativePos, ForgeEventFactory.fireFluidPlaceBlockEvent(level, currentPos, currentPos, Blocks.AIR.defaultBlockState()));
                ExplosionUtil.explodeIncendiary(level, null, center.x, center.y, center.z, radius, Level.ExplosionInteraction.BLOCK);
            }));
        FluidInteractionRegistry.addInteraction(ForgeMod.LAVA_TYPE.get(), new FluidInteractionRegistry.InteractionInformation(
            HEALING_ADDITIVE_TYPE.get(),
            fluidState -> fluidState.isSource() ? Blocks.OBSIDIAN.defaultBlockState() : Blocks.COBBLESTONE.defaultBlockState()
        ));
        FluidInteractionRegistry.addInteraction(ForgeMod.LAVA_TYPE.get(), new FluidInteractionRegistry.InteractionInformation(
            IRIDESCENCE_TYPE.get(),
            fluidState -> fluidState.isSource() ? Blocks.OBSIDIAN.defaultBlockState() : Blocks.COBBLESTONE.defaultBlockState()
        ));
    }
}
