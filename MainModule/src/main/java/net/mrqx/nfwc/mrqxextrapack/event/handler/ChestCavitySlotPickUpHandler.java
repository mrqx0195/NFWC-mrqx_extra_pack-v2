package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.event.ChestCavitySlotPickUpEvent;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

@Mod.EventBusSubscriber
public final class ChestCavitySlotPickUpHandler {
    @SubscribeEvent
    public static void onChestCavitySlotPickUpEvent(ChestCavitySlotPickUpEvent event) {
        ItemStack item = event.getChestCavitySlot().getItem();
        if (item.is(MrqxItems.QUILL_PEN.get()) && item.getDamageValue() != 0) {
            event.setCanceled(true);
        }
    }
}
