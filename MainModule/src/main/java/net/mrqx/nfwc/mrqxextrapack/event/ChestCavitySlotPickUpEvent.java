package net.mrqx.nfwc.mrqxextrapack.event;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import net.tigereye.chestcavity.ui.ChestCavitySlot;

@Cancelable
public class ChestCavitySlotPickUpEvent extends Event {
    private final Player playerIn;
    private final ChestCavitySlot chestCavitySlot;
    private final int index;
    
    public ChestCavitySlotPickUpEvent(Player playerIn, ChestCavitySlot chestCavitySlot, int index) {
        this.playerIn = playerIn;
        this.chestCavitySlot = chestCavitySlot;
        this.index = index;
    }
    
    public Player getPlayerIn() {
        return playerIn;
    }
    
    public ChestCavitySlot getChestCavitySlot() {
        return chestCavitySlot;
    }
    
    public int getIndex() {
        return index;
    }
}
