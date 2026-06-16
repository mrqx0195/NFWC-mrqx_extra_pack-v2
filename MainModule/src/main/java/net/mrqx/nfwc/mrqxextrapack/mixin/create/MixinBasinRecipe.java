package net.mrqx.nfwc.mrqxextrapack.mixin.create;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.processing.basin.BasinBlockEntity;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import net.mrqx.nfwc.mrqxextrapack.event.BasinRecipeEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(BasinRecipe.class)
public abstract class MixinBasinRecipe {
    @WrapOperation(method = "apply(Lcom/simibubi/create/content/processing/basin/BasinBlockEntity;Lnet/minecraft/world/item/crafting/Recipe;Z)Z",
        at = @At(
            value = "INVOKE",
            target = "Lcom/simibubi/create/content/processing/basin/BasinBlockEntity;acceptOutputs(Ljava/util/List;Ljava/util/List;Z)Z",
            remap = false
        ),
        remap = false
    )
    private static boolean wrapApply(BasinBlockEntity instance,
                                     List<ItemStack> outputItems, List<FluidStack> outputFluids,
                                     boolean simulate, Operation<Boolean> original,
                                     @Local(name = "availableItems") IItemHandler availableItems,
                                     @Local(name = "availableFluids") IFluidHandler availableFluids,
                                     @Local(argsOnly = true) Recipe<?> recipe) {
        BasinRecipeEvent event = new BasinRecipeEvent((BasinRecipe) recipe, instance, availableItems, availableFluids, outputItems, outputFluids, simulate);
        MinecraftForge.EVENT_BUS.post(event);
        if (event.isCanceled()) {
            return false;
        }
        return original.call(instance, outputItems, outputFluids, simulate);
    }
}
