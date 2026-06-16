package net.mrqx.nfwc.mrqxextrapack.event;

import com.simibubi.create.content.processing.basin.BasinBlockEntity;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;

import java.util.List;

@Cancelable
public class BasinRecipeEvent extends Event {
    private final BasinRecipe recipe;
    private final BasinBlockEntity basin;
    private final IItemHandler availableItems;
    private final IFluidHandler availableFluids;
    private final List<ItemStack> outputItems;
    private final List<FluidStack> outputFluids;
    private final boolean test;
    
    public BasinRecipeEvent(BasinRecipe recipe, BasinBlockEntity basin,
                            IItemHandler availableItems, IFluidHandler availableFluids,
                            List<ItemStack> outputItems, List<FluidStack> outputFluids,
                            boolean test) {
        this.recipe = recipe;
        this.basin = basin;
        this.availableItems = availableItems;
        this.availableFluids = availableFluids;
        this.outputItems = outputItems;
        this.outputFluids = outputFluids;
        this.test = test;
    }
    
    public BasinRecipe getRecipe() {
        return recipe;
    }
    
    public BasinBlockEntity getBasin() {
        return basin;
    }
    
    public IItemHandler getAvailableItems() {
        return availableItems;
    }
    
    public IFluidHandler getAvailableFluids() {
        return availableFluids;
    }
    
    public List<ItemStack> getOutputItems() {
        return outputItems;
    }
    
    public List<FluidStack> getOutputFluids() {
        return outputFluids;
    }
    
    public boolean isTest() {
        return test;
    }
}
