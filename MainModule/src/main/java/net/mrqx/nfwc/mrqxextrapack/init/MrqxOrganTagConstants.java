package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.Map;

public final class MrqxOrganTagConstants {
    private static Component tag(String translationKey, ChatFormatting color) {
        return Component.translatable(translationKey).withStyle(color);
    }
    
    private static Component tag(String translationKey, String hexColor) {
        Style style = Style.EMPTY.withColor(TextColor.fromRgb(Integer.parseInt(hexColor.substring(1), 16)));
        return Component.translatable(translationKey).withStyle(style);
    }
    
    public static final Component PAPER = tag("tooltips.mrqx_extra_pack.tag.paper", "#fcfaef");
    public static final Component PEN = tag("tooltips.mrqx_extra_pack.tag.pen", "#4e4d7f");
    
    public static final Map<String, Component> TAG_MAP;
    
    static {
        TAG_MAP = Map.ofEntries(
            Map.entry("mrqx_extra_pack:paper", PAPER),
            Map.entry("mrqx_extra_pack:pen", PEN)
        );
    }
}
