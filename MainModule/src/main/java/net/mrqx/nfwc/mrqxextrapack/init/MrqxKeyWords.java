package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.network.chat.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

import java.awt.*;

public final class MrqxKeyWords {
    private static Component withNewlineBetween(Component... components) {
        MutableComponent result = Component.empty();
        for (int i = 0; i < components.length; i++) {
            result = result.append(components[i]);
            if (i != components.length - 1) {
                result = result.append(Component.literal("\n"));
            }
        }
        return result;
    }
    
    private static Component createHoverable(Component display, Component... hoverLines) {
        MutableComponent displayWithUnderline = display.copy().withStyle(style ->
            style.withUnderlined(true));
        Component hoverText = withNewlineBetween(hoverLines);
        HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, hoverText);
        return displayWithUnderline.withStyle(style -> style.withHoverEvent(hoverEvent));
    }
    
    private static Style styleWithColor(String hexColor) {
        return Style.EMPTY.withColor(TextColor.fromRgb(Color.decode(hexColor).getRGB()));
    }
    
    public static MutableComponent createItemComponent(Item item) {
        return item.getDescription().copy().withStyle(style -> item.getRarity(item.getDefaultInstance()).getStyleModifier()
            .apply(style
                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new HoverEvent.ItemStackInfo(item.getDefaultInstance())))
            ));
    }
    
    public static MutableComponent createItemStackComponent(ItemStack item) {
        return item.getItem().getDescription().copy().withStyle(style -> item.getRarity().getStyleModifier()
            .apply(style
                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new HoverEvent.ItemStackInfo(item))))
        );
    }
    
    public static MutableComponent createItemComponent(ResourceLocation resourceLocation) {
        Item item = ForgeRegistries.ITEMS.getValue(resourceLocation);
        if (item != null) {
            return item.getDescription().copy().withStyle(style -> item.getRarity(item.getDefaultInstance()).getStyleModifier()
                .apply(style
                    .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new HoverEvent.ItemStackInfo(item.getDefaultInstance())))
                ));
        } else {
            return Component.empty();
        }
    }
    
    public static final Component PEN_SLOT_TYPE = Component.translatable("slot_type.mrqx_extra_pack.pen_slot.1")
        .withStyle(styleWithColor("#4e4d7f"));
    
    public static final Component DESIGNER_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.mrqx_extra_pack.hover.designer_type.0").withStyle(styleWithColor("#fcfaef")),
        Component.translatable("tooltips.mrqx_extra_pack.hover.designer_type.0").withStyle(styleWithColor("#fcfaef")),
        Component.translatable("tooltips.mrqx_extra_pack.hover.designer_type.1", MrqxOrganTagConstants.PEN),
        Component.translatable("tooltips.mrqx_extra_pack.hover.designer_type.2", MrqxOrganTagConstants.PEN)
    );
}
