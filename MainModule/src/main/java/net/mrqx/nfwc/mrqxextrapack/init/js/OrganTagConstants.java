package net.mrqx.nfwc.mrqxextrapack.init.js;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.Map;

public final class OrganTagConstants {
    private static Component tag(String translationKey, ChatFormatting color) {
        return Component.translatable(translationKey).withStyle(color);
    }
    
    private static Component tag(String translationKey, String hexColor) {
        Style style = Style.EMPTY.withColor(TextColor.fromRgb(Integer.parseInt(hexColor.substring(1), 16)));
        return Component.translatable(translationKey).withStyle(style);
    }
    
    public static final Component KUBEJS_APPENDIX = tag("tooltips.kubejs.tag.kubejs:appendix", ChatFormatting.AQUA);
    public static final Component KUBEJS_HEART = tag("tooltips.kubejs.tag.kubejs:heart", ChatFormatting.AQUA);
    public static final Component KUBEJS_INTESTINE = tag("tooltips.kubejs.tag.kubejs:intestine", ChatFormatting.AQUA);
    public static final Component KUBEJS_KIDNEY = tag("tooltips.kubejs.tag.kubejs:kidney", ChatFormatting.AQUA);
    public static final Component KUBEJS_LIVER = tag("tooltips.kubejs.tag.kubejs:liver", ChatFormatting.AQUA);
    public static final Component KUBEJS_LUNG = tag("tooltips.kubejs.tag.kubejs:lung", ChatFormatting.AQUA);
    public static final Component KUBEJS_MUSCLE = tag("tooltips.kubejs.tag.kubejs:muscle", ChatFormatting.AQUA);
    public static final Component KUBEJS_BONE = tag("tooltips.kubejs.tag.kubejs:bone", ChatFormatting.GRAY);
    public static final Component KUBEJS_SPINE = tag("tooltips.kubejs.tag.kubejs:spine", "#cff9ff");
    public static final Component KUBEJS_SPLEEN = tag("tooltips.kubejs.tag.kubejs:spleen", ChatFormatting.AQUA);
    public static final Component KUBEJS_PANCREAS = tag("tooltips.kubejs.tag.kubejs:pancreas", ChatFormatting.AQUA);
    public static final Component KUBEJS_STOMACH = tag("tooltips.kubejs.tag.kubejs:stomach", ChatFormatting.AQUA);
    public static final Component KUBEJS_MACHINE = tag("tooltips.kubejs.tag.kubejs:machine", ChatFormatting.GRAY);
    public static final Component KUBEJS_MAGIC = tag("tooltips.kubejs.tag.kubejs:magic", "#00eded");
    public static final Component KUBEJS_CANDY = tag("tooltips.kubejs.tag.kubejs:candy", "#e8a0dc");
    public static final Component KUBEJS_ROSE = tag("tooltips.kubejs.tag.kubejs:rose", ChatFormatting.DARK_RED);
    public static final Component KUBEJS_RESOURCE = tag("tooltips.kubejs.tag.kubejs:resource", ChatFormatting.GOLD);
    public static final Component KUBEJS_REVOLUTION = tag("tooltips.kubejs.tag.kubejs:revolution", "#deaa00");
    public static final Component KUBEJS_RELIC = tag("tooltips.kubejs.tag.kubejs:relic", "#ffe100");
    public static final Component KUBEJS_LEGEND = tag("tooltips.kubejs.tag.kubejs:legend", "#d6e5ff");
    public static final Component KUBEJS_NATURE = tag("tooltips.kubejs.tag.kubejs:nature", "#84e45b");
    public static final Component KUBEJS_EVOLUTION = tag("tooltips.kubejs.tag.kubejs:evolution", ChatFormatting.GREEN);
    public static final Component KUBEJS_FOOD = tag("tooltips.kubejs.tag.kubejs:food", "#f1b500");
    public static final Component KUBEJS_HUGE = tag("tooltips.kubejs.tag.kubejs:huge", "#a900fd");
    public static final Component KUBEJS_WARP = tag("tooltips.kubejs.tag.kubejs:warp", ChatFormatting.DARK_PURPLE);
    public static final Component KUBEJS_PREHISTORY = tag("tooltips.kubejs.tag.kubejs:prehistory", "#d6d124");
    public static final Component KUBEJS_DRAGON = tag("tooltips.kubejs.tag.kubejs:dragon", "#bc00bc");
    public static final Component KUBEJS_ENDER = tag("tooltips.kubejs.tag.kubejs:ender", "#913dd1");
    public static final Component KUBEJS_NETHER = tag("tooltips.kubejs.tag.kubejs:nether", "#d43c00");
    public static final Component KUBEJS_VOID = tag("tooltips.kubejs.tag.kubejs:void", "#c2bec2");
    public static final Component KUBEJS_FANTASY = tag("tooltips.kubejs.tag.kubejs:fantasy", "#cd9b9b");
    public static final Component KUBEJS_INFECTED = tag("tooltips.kubejs.tag.kubejs:infected", "#00ba03");
    public static final Component KUBEJS_BOTANY = tag("tooltips.kubejs.tag.kubejs:botany", "#0ed400");
    public static final Component KUBEJS_ENTITY_LOOT = tag("tooltips.kubejs.tag.kubejs:entity_loot", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_LOOT_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_loot_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_CHEST_LOOT = tag("tooltips.kubejs.tag.kubejs:chest_loot", ChatFormatting.GOLD);
    public static final Component KUBEJS_CHEST_LOOT_ONLY = tag("tooltips.kubejs.tag.kubejs:chest_loot_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_CHEST_CAVITY_UPDATE_ONLY = tag("tooltips.kubejs.tag.kubejs:chest_cavity_update_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_CHEST_CAVITY_UPDATE = tag("tooltips.kubejs.tag.kubejs:chest_cavity_update", ChatFormatting.GOLD);
    public static final Component KUBEJS_ITEM_RIGHT_CLICKED_ONLY = tag("tooltips.kubejs.tag.kubejs:item_right_clicked_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ITEM_RIGHT_CLICKED = tag("tooltips.kubejs.tag.kubejs:item_right_clicked", ChatFormatting.GOLD);
    public static final Component KUBEJS_KEY_ACTIVE = tag("tooltips.kubejs.tag.kubejs:key_active", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_DO_DAMAGE_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_do_damage_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_DO_DAMAGE = tag("tooltips.kubejs.tag.kubejs:entity_do_damage", ChatFormatting.GOLD);
    public static final Component KUBEJS_FOOD_EATEN_ONLY = tag("tooltips.kubejs.tag.kubejs:food_eaten_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_FOOD_EATEN = tag("tooltips.kubejs.tag.kubejs:food_eaten", ChatFormatting.GOLD);
    public static final Component KUBEJS_BLOCK_BROKEN_ONLY = tag("tooltips.kubejs.tag.kubejs:block_broken_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_BLOCK_BROKEN = tag("tooltips.kubejs.tag.kubejs:block_broken", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_BE_HURT_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_be_hurt_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_BE_HURT = tag("tooltips.kubejs.tag.kubejs:entity_be_hurt", ChatFormatting.GOLD);
    public static final Component KUBEJS_PLAYER_ENCHANT_ONLY = tag("tooltips.kubejs.tag.kubejs:player_enchant_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_PLAYER_ENCHANT = tag("tooltips.kubejs.tag.kubejs:player_enchant", ChatFormatting.GOLD);
    public static final Component CHESTCAVITY_SALVAGEABLE = tag("tooltips.kubejs.tag.chestcavity:salvageable", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_TICK_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_tick_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_TICK = tag("tooltips.kubejs.tag.kubejs:entity_tick", ChatFormatting.GOLD);
    public static final Component KUBEJS_ISS_PLAYER_SPELL_CAST_ONLY = tag("tooltips.kubejs.tag.kubejs:iss_player_spell_cast_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ISS_PLAYER_SPELL_CAST = tag("tooltips.kubejs.tag.kubejs:iss_player_spell_cast", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_KILL_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_kill_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_KILL = tag("tooltips.kubejs.tag.kubejs:entity_kill", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_INTERACT_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_interact_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_INTERACT = tag("tooltips.kubejs.tag.kubejs:entity_interact", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_BE_INTERACTED_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_be_interacted_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_BE_INTERACTED = tag("tooltips.kubejs.tag.kubejs:entity_be_interacted", ChatFormatting.GOLD);
    public static final Component KUBEJS_BLOCK_RIGHT_CLICKED_ONLY = tag("tooltips.kubejs.tag.kubejs:block_right_clicked_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_BLOCK_RIGHT_CLICKED = tag("tooltips.kubejs.tag.kubejs:block_right_clicked", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_DEATH_ONLY = tag("tooltips.kubejs.tag.kubejs:entity_death_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ENTITY_DEATH = tag("tooltips.kubejs.tag.kubejs:entity_death", ChatFormatting.GOLD);
    public static final Component KUBEJS_PLANT = tag("tooltips.kubejs.tag.kubejs:plant", ChatFormatting.GREEN);
    public static final Component KUBEJS_ORGAN_ADD_STATUS_EFFECT_ONLY = tag("tooltips.kubejs.tag.kubejs:organ_add_status_effect_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_ORGAN_ADD_STATUS_EFFECT = tag("tooltips.kubejs.tag.kubejs:organ_add_status_effect", ChatFormatting.GOLD);
    public static final Component KUBEJS_EXPOSURE_FRAME_ADDED_ONLY = tag("tooltips.kubejs.tag.kubejs:exposure_frame_added_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_EXPOSURE_FRAME_ADDED = tag("tooltips.kubejs.tag.kubejs:exposure_frame_added", ChatFormatting.GOLD);
    public static final Component KUBEJS_SHIELD_BLOCK_ONLY = tag("tooltips.kubejs.tag.kubejs:shield_block_only", ChatFormatting.GOLD);
    public static final Component KUBEJS_SHIELD_BLOCK = tag("tooltips.kubejs.tag.kubejs:shield_block", ChatFormatting.GOLD);
    
    public static final Map<String, Component> TAG_MAP;
    
    static {
        TAG_MAP = Map.<String, Component>ofEntries(
            Map.entry("kubejs:appendix", KUBEJS_APPENDIX),
            Map.entry("kubejs:heart", KUBEJS_HEART),
            Map.entry("kubejs:intestine", KUBEJS_INTESTINE),
            Map.entry("kubejs:kidney", KUBEJS_KIDNEY),
            Map.entry("kubejs:liver", KUBEJS_LIVER),
            Map.entry("kubejs:lung", KUBEJS_LUNG),
            Map.entry("kubejs:muscle", KUBEJS_MUSCLE),
            Map.entry("kubejs:bone", KUBEJS_BONE),
            Map.entry("kubejs:spine", KUBEJS_SPINE),
            Map.entry("kubejs:spleen", KUBEJS_SPLEEN),
            Map.entry("kubejs:pancreas", KUBEJS_PANCREAS),
            Map.entry("kubejs:stomach", KUBEJS_STOMACH),
            Map.entry("kubejs:machine", KUBEJS_MACHINE),
            Map.entry("kubejs:magic", KUBEJS_MAGIC),
            Map.entry("kubejs:candy", KUBEJS_CANDY),
            Map.entry("kubejs:rose", KUBEJS_ROSE),
            Map.entry("kubejs:resource", KUBEJS_RESOURCE),
            Map.entry("kubejs:revolution", KUBEJS_REVOLUTION),
            Map.entry("kubejs:relic", KUBEJS_RELIC),
            Map.entry("kubejs:legend", KUBEJS_LEGEND),
            Map.entry("kubejs:nature", KUBEJS_NATURE),
            Map.entry("kubejs:evolution", KUBEJS_EVOLUTION),
            Map.entry("kubejs:food", KUBEJS_FOOD),
            Map.entry("kubejs:huge", KUBEJS_HUGE),
            Map.entry("kubejs:warp", KUBEJS_WARP),
            Map.entry("kubejs:prehistory", KUBEJS_PREHISTORY),
            Map.entry("kubejs:dragon", KUBEJS_DRAGON),
            Map.entry("kubejs:ender", KUBEJS_ENDER),
            Map.entry("kubejs:nether", KUBEJS_NETHER),
            Map.entry("kubejs:void", KUBEJS_VOID),
            Map.entry("kubejs:fantasy", KUBEJS_FANTASY),
            Map.entry("kubejs:infected", KUBEJS_INFECTED),
            Map.entry("kubejs:botany", KUBEJS_BOTANY),
            Map.entry("kubejs:entity_loot", KUBEJS_ENTITY_LOOT),
            Map.entry("kubejs:entity_loot_only", KUBEJS_ENTITY_LOOT_ONLY),
            Map.entry("kubejs:chest_loot", KUBEJS_CHEST_LOOT),
            Map.entry("kubejs:chest_loot_only", KUBEJS_CHEST_LOOT_ONLY),
            Map.entry("kubejs:chest_cavity_update_only", KUBEJS_CHEST_CAVITY_UPDATE_ONLY),
            Map.entry("kubejs:chest_cavity_update", KUBEJS_CHEST_CAVITY_UPDATE),
            Map.entry("kubejs:item_right_clicked_only", KUBEJS_ITEM_RIGHT_CLICKED_ONLY),
            Map.entry("kubejs:item_right_clicked", KUBEJS_ITEM_RIGHT_CLICKED),
            Map.entry("kubejs:key_active", KUBEJS_KEY_ACTIVE),
            Map.entry("kubejs:entity_do_damage_only", KUBEJS_ENTITY_DO_DAMAGE_ONLY),
            Map.entry("kubejs:entity_do_damage", KUBEJS_ENTITY_DO_DAMAGE),
            Map.entry("kubejs:food_eaten_only", KUBEJS_FOOD_EATEN_ONLY),
            Map.entry("kubejs:food_eaten", KUBEJS_FOOD_EATEN),
            Map.entry("kubejs:block_broken_only", KUBEJS_BLOCK_BROKEN_ONLY),
            Map.entry("kubejs:block_broken", KUBEJS_BLOCK_BROKEN),
            Map.entry("kubejs:entity_be_hurt_only", KUBEJS_ENTITY_BE_HURT_ONLY),
            Map.entry("kubejs:entity_be_hurt", KUBEJS_ENTITY_BE_HURT),
            Map.entry("kubejs:player_enchant_only", KUBEJS_PLAYER_ENCHANT_ONLY),
            Map.entry("kubejs:player_enchant", KUBEJS_PLAYER_ENCHANT),
            Map.entry("chestcavity:salvageable", CHESTCAVITY_SALVAGEABLE),
            Map.entry("kubejs:entity_tick_only", KUBEJS_ENTITY_TICK_ONLY),
            Map.entry("kubejs:entity_tick", KUBEJS_ENTITY_TICK),
            Map.entry("kubejs:iss_player_spell_cast_only", KUBEJS_ISS_PLAYER_SPELL_CAST_ONLY),
            Map.entry("kubejs:iss_player_spell_cast", KUBEJS_ISS_PLAYER_SPELL_CAST),
            Map.entry("kubejs:entity_kill_only", KUBEJS_ENTITY_KILL_ONLY),
            Map.entry("kubejs:entity_kill", KUBEJS_ENTITY_KILL),
            Map.entry("kubejs:entity_interact_only", KUBEJS_ENTITY_INTERACT_ONLY),
            Map.entry("kubejs:entity_interact", KUBEJS_ENTITY_INTERACT),
            Map.entry("kubejs:entity_be_interacted_only", KUBEJS_ENTITY_BE_INTERACTED_ONLY),
            Map.entry("kubejs:entity_be_interacted", KUBEJS_ENTITY_BE_INTERACTED),
            Map.entry("kubejs:block_right_clicked_only", KUBEJS_BLOCK_RIGHT_CLICKED_ONLY),
            Map.entry("kubejs:block_right_clicked", KUBEJS_BLOCK_RIGHT_CLICKED),
            Map.entry("kubejs:entity_death_only", KUBEJS_ENTITY_DEATH_ONLY),
            Map.entry("kubejs:entity_death", KUBEJS_ENTITY_DEATH),
            Map.entry("kubejs:plant", KUBEJS_PLANT),
            Map.entry("kubejs:organ_add_status_effect_only", KUBEJS_ORGAN_ADD_STATUS_EFFECT_ONLY),
            Map.entry("kubejs:organ_add_status_effect", KUBEJS_ORGAN_ADD_STATUS_EFFECT),
            Map.entry("kubejs:exposure_frame_added_only", KUBEJS_EXPOSURE_FRAME_ADDED_ONLY),
            Map.entry("kubejs:exposure_frame_added", KUBEJS_EXPOSURE_FRAME_ADDED),
            Map.entry("kubejs:shield_block_only", KUBEJS_SHIELD_BLOCK_ONLY),
            Map.entry("kubejs:shield_block", KUBEJS_SHIELD_BLOCK)
        );
    }
}