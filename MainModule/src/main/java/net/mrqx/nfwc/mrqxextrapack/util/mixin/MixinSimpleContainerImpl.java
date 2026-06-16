package net.mrqx.nfwc.mrqxextrapack.util.mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Unique;

public interface MixinSimpleContainerImpl {
    @Unique
    void mrqx_extra_pack$setItemNoUpdate(int pIndex, ItemStack pStack);
}
