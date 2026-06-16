package net.mrqx.nfwc.mrqxextrapack.event.handler;

import com.github.elenterius.biomancy.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.tigereye.chestcavity.ChestCavity;

@Mod.EventBusSubscriber
public final class ItemUseHandler {
    @SubscribeEvent
    public static void onItemUseEvent(PlayerInteractEvent.RightClickItem event) {
        ItemStack itemStack = event.getItemStack();
        if (itemStack.is(ModItems.HEALING_ADDITIVE.get())) {
            useHealingAdditive(event);
        }
    }
    
    public static void useHealingAdditive(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        if (player != null && !event.getLevel().isClientSide()) {
            ItemStack organ = event.getHand().equals(InteractionHand.MAIN_HAND) ? player.getOffhandItem() : player.getMainHandItem();
            if (organ.hasTag()) {
                CompoundTag tag = organ.getOrCreateTag();
                if (tag.contains(ChestCavity.COMPATIBILITY_TAG)) {
                    tag.remove(ChestCavity.COMPATIBILITY_TAG);
                    event.getItemStack().shrink(1);
                    player.swing(event.getHand());
                    player.addItem(ModItems.VIAL.get().getDefaultInstance());
                    player.sendSystemMessage(Component.translatable("mrqx_extra_pack.tooltips.organ_purification.success",
                            MrqxKeyWords.createItemStackComponent(organ))
                        .withStyle(ChatFormatting.GREEN));
                    return;
                }
            }
            player.sendSystemMessage(Component.translatable("mrqx_extra_pack.tooltips.organ_purification.fail")
                .withStyle(ChatFormatting.RED));
        }
    }
}
