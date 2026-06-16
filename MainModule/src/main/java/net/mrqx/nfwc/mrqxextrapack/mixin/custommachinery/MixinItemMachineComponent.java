package net.mrqx.nfwc.mrqxextrapack.mixin.custommachinery;

import dev.latvian.mods.kubejs.KubeJS;
import fr.frinn.custommachinery.api.component.ComponentIOMode;
import fr.frinn.custommachinery.api.component.IMachineComponentManager;
import fr.frinn.custommachinery.common.component.ItemMachineComponent;
import fr.frinn.custommachinery.common.init.CustomMachineTile;
import fr.frinn.custommachinery.impl.component.AbstractMachineComponent;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxItemTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemMachineComponent.class, remap = false)
public abstract class MixinItemMachineComponent extends AbstractMachineComponent {
    public MixinItemMachineComponent(IMachineComponentManager manager, ComponentIOMode mode) {
        super(manager, mode);
    }
    
    @Shadow
    public abstract String getId();
    
    @Inject(method = "isItemValid(Lnet/minecraft/world/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private void injectIsItemValid(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (this.getManager().getTile() instanceof CustomMachineTile tile
            && tile.getId().equals(KubeJS.id("growth_vat"))
            && !"input_slot".equals(this.getId())) {
            if (stack.is(MrqxItemTags.CULTURE)) {
                cir.setReturnValue(false);
            }
        }
    }
}
