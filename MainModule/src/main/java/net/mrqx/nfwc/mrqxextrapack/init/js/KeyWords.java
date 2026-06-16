package net.mrqx.nfwc.mrqxextrapack.init.js;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.*;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.awt.*;

@SuppressWarnings("NoTranslation")
public final class KeyWords {
    public static Component fromOrganScore(ResourceLocation organScore) {
        return createHoverable(Component.translatable("tooltips.kubejs.score_tag." + organScore).withStyle(ChatFormatting.YELLOW).withStyle(ChatFormatting.UNDERLINE),
            Component.translatable("tooltips.kubejs.score_tag." + organScore).withStyle(ChatFormatting.GOLD),
            Component.translatable("tooltips.kubejs.score_tag.hover." + organScore));
    }
    
    private static Component withNewlineBetween(Component... components) {
        MutableComponent result = Component.empty();
        for (int i = 0; i < components.length; i++) {
            result = result.append(components[i]);
            if (i != components.length - 1) {
                result = result.append(NEW_LINE);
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
    
    public static final Component NEW_LINE = Component.literal("\n");
    public static final Component TOOL_SHIFT = Component.translatable("tooltips.kubejs.tool.shift.1");
    public static final Component TOOL_SHIFT_HOLDING = Component.translatable("tooltips.kubejs.tool.shift_holding.1");
    
    public static final Component DEFAULT_SLOT_TYPE = Component.translatable("slot_type.kubejs.default.1")
        .withStyle(styleWithColor("#e0e0e0"));
    public static final Component HIGH_ADAPTABILITY_SLOT_TYPE = Component.translatable("slot_type.kubejs.high_adaptability.1")
        .withStyle(styleWithColor("#00d921"));
    public static final Component IMMUNOSUPPRESSION_SLOT_TYPE = Component.translatable("slot_type.kubejs.immunosuppression_slot.1")
        .withStyle(styleWithColor("#2682fa"));
    public static final Component ROSY_EXPLOSION_SLOT_TYPE = Component.translatable("slot_type.kubejs.rosy_explosion.1")
        .withStyle(styleWithColor("#f26ba8"));
    public static final Component REVOLUTION_FLAME_TYPE = Component.translatable("slot_type.kubejs.revolution_flame.1")
        .withStyle(styleWithColor("#ff672b"));
    public static final Component MACHINARY_LUBRICANT_SLOT_TYPE = Component.translatable("slot_type.kubejs.machinary_lubricant.1")
        .withStyle(styleWithColor("#e69900"));
    public static final Component GULA_SLOT_TYPE = Component.translatable("slot_type.kubejs.gula_slot.1")
        .withStyle(styleWithColor("#ae5dce"));
    public static final Component CONTAINER_SLOT_TYPE = Component.translatable("slot_type.kubejs.container_slot.1")
        .withStyle(styleWithColor("#afbab7"));
    public static final Component DIGEST_SLOT_TYPE = Component.translatable("slot_type.kubejs.digest_slot.1")
        .withStyle(styleWithColor("#d5e05a"));
    
    public static final Component LUCK_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.luck.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.luck.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.luck.1"),
        Component.translatable("tooltips.kubejs.hover.luck.2"),
        Component.translatable("tooltips.kubejs.hover.luck.3")
    );
    
    public static final Component ALWAYS_EAT_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.always_eat.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.always_eat.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.always_eat.1")
    );
    
    public static final Component DIRECTLY_NEARBY_ORGAN_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.directly_nearby_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.directly_nearby_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.directly_nearby_organ.1")
    );
    
    public static final Component NEARBY_ORGAN_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.nearby_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.nearby_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.nearby_organ.1")
    );
    
    public static final Component DIAGONAL_ORGAN_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.diagonal_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.diagonal_organ.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.diagonal_organ.1")
    );
    
    public static final Component KEY_ACTIVE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.key_active.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.key_active.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.key_active.1")
    );
    
    public static final Component FROZEN_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.frozen.0").withStyle(ChatFormatting.AQUA),
        Component.translatable("tooltips.kubejs.hover.frozen.0").withStyle(ChatFormatting.AQUA),
        Component.translatable("tooltips.kubejs.hover.frozen.1"),
        Component.translatable("tooltips.kubejs.hover.frozen.2")
    );
    
    public static final Component SOLID_CORE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.solid_core.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.solid_core.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.solid_core.1")
    );
    
    public static final Component VITA_TOXINS_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.vita_toxins.0").withStyle(ChatFormatting.RED),
        Component.translatable("tooltips.kubejs.hover.vita_toxins.0").withStyle(ChatFormatting.RED),
        Component.translatable("tooltips.kubejs.hover.vita_toxins.1"),
        Component.translatable("tooltips.kubejs.hover.vita_toxins.2"),
        Component.translatable("tooltips.kubejs.hover.vita_toxins.3"),
        Component.translatable("tooltips.kubejs.hover.vita_toxins.4")
    );
    
    public static final Component PUTRID_TOXINS_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.putrid_toxins.0").withStyle(ChatFormatting.DARK_GREEN),
        Component.translatable("tooltips.kubejs.hover.putrid_toxins.0").withStyle(ChatFormatting.DARK_GREEN),
        Component.translatable("tooltips.kubejs.hover.putrid_toxins.1"),
        Component.translatable("tooltips.kubejs.hover.putrid_toxins.2"),
        Component.translatable("tooltips.kubejs.hover.putrid_toxins.3")
    );
    
    public static final Component MAGIC_OVERLOAD_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.magic_overload.0").withStyle(ChatFormatting.AQUA),
        Component.translatable("tooltips.kubejs.hover.magic_overload.0").withStyle(ChatFormatting.AQUA),
        Component.translatable("tooltips.kubejs.hover.magic_overload.1")
    );
    
    public static final Component CHESTCAVITY_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.chestcavity_type.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.chestcavity_type.0").withStyle(ChatFormatting.GOLD),
        Component.translatable("tooltips.kubejs.hover.chestcavity_type.1"),
        Component.translatable("tooltips.kubejs.hover.chestcavity_type.2"),
        Component.translatable("tooltips.kubejs.hover.chestcavity_type.3")
    );
    
    public static final Component REVOLUTION_MACHINE_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.revolution_machine_type.0").withStyle(styleWithColor("#f74200")),
        Component.translatable("tooltips.kubejs.hover.revolution_machine_type.0").withStyle(styleWithColor("#f74200")),
        Component.translatable("tooltips.kubejs.hover.revolution_machine_type.1"),
        Component.translatable("tooltips.kubejs.hover.revolution_machine_type.2")
    );
    
    public static final Component FUNCTIONAL_ENTITY_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.functional_entity_type.0").withStyle(ChatFormatting.WHITE),
        Component.translatable("tooltips.kubejs.hover.functional_entity_type.0").withStyle(ChatFormatting.WHITE),
        Component.translatable("tooltips.kubejs.hover.functional_entity_type.1"),
        Component.translatable("tooltips.kubejs.hover.functional_entity_type.2")
    );
    
    public static final Component GULA_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.gula_type.0").withStyle(styleWithColor("#ce00ee")),
        Component.translatable("tooltips.kubejs.hover.gula_type.0").withStyle(styleWithColor("#ce00ee")),
        Component.translatable("tooltips.kubejs.hover.gula_type.1"),
        Component.translatable("tooltips.kubejs.hover.gula_type.2"),
        Component.translatable("tooltips.kubejs.hover.gula_type.3")
    );
    
    public static final Component ROSE_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.rose_type.0").withStyle(styleWithColor("#e85195")),
        Component.translatable("tooltips.kubejs.hover.rose_type.0").withStyle(styleWithColor("#e85195")),
        Component.translatable("tooltips.kubejs.hover.rose_type.1"),
        Component.translatable("tooltips.kubejs.hover.rose_type.2")
    );
    
    public static final Component PLAYER_17_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.player_17_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_17_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_17_type.1")
    );
    
    public static final Component PLAYER_21_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.player_21_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_21_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_21_type.1")
    );
    
    public static final Component PLAYER_25_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.player_25_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_25_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_25_type.1")
    );
    
    public static final Component PLAYER_27_TYPE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.player_27_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_27_type.0").withStyle(ChatFormatting.GRAY),
        Component.translatable("tooltips.kubejs.hover.player_27_type.1")
    );
    
    public static final Component UNSTABLE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.unstable.0").withStyle(ChatFormatting.RED),
        Component.translatable("tooltips.kubejs.hover.unstable.0").withStyle(ChatFormatting.RED),
        Component.translatable("tooltips.kubejs.hover.unstable.1"),
        Component.translatable("tooltips.kubejs.hover.unstable.2")
    );
    
    public static final Component EXTREME_STRENGTH_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.score_tag.kubejs:extreme_strength").withStyle(ChatFormatting.LIGHT_PURPLE),
        Component.translatable("tooltips.kubejs.score_tag.kubejs:extreme_strength").withStyle(ChatFormatting.LIGHT_PURPLE),
        Component.translatable("tooltips.kubejs.score_tag.hover.kubejs:extreme_strength")
    );
    
    public static final Component EXTREME_FITNESS_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.score_tag.kubejs:extreme_fitness").withStyle(ChatFormatting.LIGHT_PURPLE),
        Component.translatable("tooltips.kubejs.score_tag.kubejs:extreme_fitness").withStyle(ChatFormatting.LIGHT_PURPLE),
        Component.translatable("tooltips.kubejs.score_tag.hover.kubejs:extreme_fitness")
    );
    
    public static final Component FROST_SHIELD_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.frost_shield.0").withStyle(ChatFormatting.DARK_AQUA),
        Component.translatable("tooltips.kubejs.hover.frost_shield.0").withStyle(ChatFormatting.DARK_AQUA),
        Component.translatable("tooltips.kubejs.hover.frost_shield.1"),
        Component.translatable("tooltips.kubejs.hover.frost_shield.2")
    );
    
    public static final Component SPECTRAL_FIRE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.spectral_fire.0").withStyle(ChatFormatting.DARK_RED),
        Component.translatable("tooltips.kubejs.hover.spectral_fire.0").withStyle(ChatFormatting.DARK_RED),
        Component.translatable("tooltips.kubejs.hover.spectral_fire.1"),
        Component.translatable("tooltips.kubejs.hover.spectral_fire.2")
    );
    
    public static final Component BASIC_TUMOR_SCORE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.basic_tumor_score.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.basic_tumor_score.0").withStyle(ChatFormatting.GREEN),
        Component.translatable("tooltips.kubejs.hover.basic_tumor_score.1")
    );
    
    public static final Component POTENTIAL_TUMOR_SCORE_HOVER = createHoverable(
        Component.translatable("tooltips.kubejs.hover.potential_tumor_score.0").withStyle(ChatFormatting.DARK_GREEN),
        Component.translatable("tooltips.kubejs.hover.potential_tumor_score.0").withStyle(ChatFormatting.DARK_GREEN),
        Component.translatable("tooltips.kubejs.hover.potential_tumor_score.1")
    );
}