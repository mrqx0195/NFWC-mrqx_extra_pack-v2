package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BottleItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(BottleItem.class)
public abstract class GlassBottleItemMixin {
    @Shadow
    protected abstract ItemStack turnBottleIntoItem(ItemStack bottleStack, Player player, ItemStack filledBottleStack);
    
    @Inject(method = "use", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/level/gameevent/GameEvent;Lnet/minecraft/core/BlockPos;)V",
        shift = At.Shift.AFTER), cancellable = true)
    private void injectFillIridescence(Level level, Player player, InteractionHand hand,
                                       CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        BlockPos pos = player.blockPosition();
        if (Iridescence.isIridescence(level, pos)) {
            cir.setReturnValue(InteractionResultHolder.success(turnBottleIntoItem(player.getItemInHand(hand), player, MrqxItems.IRIDESCENT_POTION.get().getDefaultInstance())));
        }
    }
}
