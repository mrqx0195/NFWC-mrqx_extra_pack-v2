package net.mrqx.nfwc.mrqxextrapack.mixin.container;

import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.util.mixin.MixinSimpleContainerImpl;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SimpleContainer.class)
public abstract class MixinSimpleContainer implements Container, MixinSimpleContainerImpl {
    @Shadow
    @Final
    private NonNullList<ItemStack> items;
    
    @Override
    public void mrqx_extra_pack$setItemNoUpdate(int pIndex, @NotNull ItemStack pStack) {
        this.items.set(pIndex, pStack);
        if (!pStack.isEmpty() && pStack.getCount() > this.getMaxStackSize()) {
            pStack.setCount(this.getMaxStackSize());
        }
    }
}
