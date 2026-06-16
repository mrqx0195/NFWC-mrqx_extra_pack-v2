package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxItemTags;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "getTooltipLines", at = @At(value = "INVOKE",
        target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0)
    )
    private void mrqx$colorTooltip(Player player, TooltipFlag isAdvanced,
                                   CallbackInfoReturnable<List<Component>> cir,
                                   @Local(name = "mutablecomponent") MutableComponent mutableText) {
        ItemStack self = (ItemStack) (Object) this;
        if (self.is(MrqxItemTags.IRIDESCENT)) {
            mutableText.setStyle(Style.EMPTY.withColor(Iridescence.getTimeBasedColor()));
        }
    }
}
