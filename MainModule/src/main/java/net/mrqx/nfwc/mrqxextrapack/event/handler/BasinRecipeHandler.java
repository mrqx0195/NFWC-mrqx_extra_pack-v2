package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.items.IItemHandler;
import net.mrqx.nfwc.mrqxextrapack.event.BasinRecipeEvent;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.ChestCavity;

import java.util.List;

@Mod.EventBusSubscriber
public final class BasinRecipeHandler {
    @SubscribeEvent
    public static void onBasinRecipeEvent(BasinRecipeEvent event) {
        if (event.getRecipe().getRollableResults().stream().anyMatch(output -> checkPurificationOrgan(output.getStack()))) {
            List<ItemStack> outputItems = event.getOutputItems();
            outputItems.removeIf(BasinRecipeHandler::checkPurificationOrgan);
            IItemHandler availableItems = event.getAvailableItems();
            for (int i = 0; i < availableItems.getSlots(); i++) {
                ItemStack itemStack = availableItems.getStackInSlot(i).copy();
                if (itemStack.hasTag()) {
                    CompoundTag tag = itemStack.getOrCreateTag();
                    if (tag.contains(ChestCavity.COMPATIBILITY_TAG)) {
                        tag.remove(ChestCavity.COMPATIBILITY_TAG);
                        outputItems.add(itemStack);
                        availableItems.extractItem(i, 1, event.isTest());
                    }
                }
            }
        }
    }
    
    public static boolean checkPurificationOrgan(ItemStack itemStack) {
        return ItemStack.isSameItemSameTags(itemStack, ChestCavityUtils.ORGAN_PURIFICATION_EXAMPLE_ORGAN);
    }
}
