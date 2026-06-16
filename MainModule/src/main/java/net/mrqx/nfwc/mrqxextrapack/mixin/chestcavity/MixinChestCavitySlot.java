package net.mrqx.nfwc.mrqxextrapack.mixin.chestcavity;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.mrqx.nfwc.mrqxextrapack.event.ChestCavitySlotPickUpEvent;
import net.tigereye.chestcavity.ui.ChestCavitySlot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestCavitySlot.class)
public abstract class MixinChestCavitySlot {
    @Shadow(remap = false)
    @Final
    private int index;
    
    @Inject(method = "mayPickup(Lnet/minecraft/world/entity/player/Player;)Z", at = @At("RETURN"), cancellable = true)
    private void injectMayPickup(Player playerIn, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            ChestCavitySlotPickUpEvent event = new ChestCavitySlotPickUpEvent(playerIn, (ChestCavitySlot) (Object) this, index);
            MinecraftForge.EVENT_BUS.post(event);
            if (event.isCanceled()) {
                cir.setReturnValue(false);
            }
        }
    }
}
