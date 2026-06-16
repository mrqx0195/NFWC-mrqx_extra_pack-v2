package net.mrqx.nfwc.mrqxextrapack.event.js.handler;

import com.almostreliable.morejs.features.enchantment.EnchantmentTableChangedJS;
import com.almostreliable.morejs.features.enchantment.EnchantmentTableTooltipEventJS;
import com.almostreliable.morejs.features.enchantment.PlayerEnchantEventJS;
import dev.latvian.mods.kubejs.event.EventJS;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorEnchantmentTableEventJS;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import javax.annotation.Nullable;
import java.util.List;

public final class PlayerEnchantHandler {
    @Nullable
    public static Object onPlayerEnchantEvent(EventJS e) {
        PlayerEnchantEventJS event = (PlayerEnchantEventJS) e;
        if (event.getItem().is(MrqxItems.QUILL_PEN.get()) && event.getLevel().random.nextInt(3) <= event.getClickedButton()) {
            event.setItem(MrqxItems.ENCHANTED_QUILL_PEN.get().getDefaultInstance());
        }
        return null;
    }
    
    @Nullable
    public static Object onEnchantmentTableTooltipEvent(EventJS e) {
        EnchantmentTableTooltipEventJS event = (EnchantmentTableTooltipEventJS) e;
        if (event.getItem().is(MrqxItems.QUILL_PEN.get())) {
            List<Object> lines = event.getLines();
            lines.clear();
            lines.add(Component.translatable("tooltips.mrqx_extra_pack.enchanted_quill_pen.enchant_table")
                .withStyle(ChatFormatting.LIGHT_PURPLE)
                .withStyle(ChatFormatting.ITALIC));
        }
        return null;
    }
    
    @Nullable
    public static Object onEnchantmentTableChanged(EventJS e) {
        EnchantmentTableChangedJS event = (EnchantmentTableChangedJS) e;
        if (event.getItem().is(MrqxItems.QUILL_PEN.get())) {
            if (event instanceof AccessorEnchantmentTableEventJS accessor) {
                for (int i = 0; i < event.getSize(); i++) {
                    accessor.getMenu().costs[i] = i * 10 + 10;
                }
            }
        }
        return null;
    }
    
}
