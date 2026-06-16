package net.mrqx.nfwc.mrqxextrapack.init.js;

import dev.latvian.mods.kubejs.KubeJS;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

public final class JsTags {
    @SuppressWarnings("unused")
    public static class Items {
        public static final TagKey<Item> KUBEJS_APPENDIX = ItemTags.create(KubeJS.id("appendix"));
        public static final TagKey<Item> KUBEJS_HEART = ItemTags.create(KubeJS.id("heart"));
        public static final TagKey<Item> KUBEJS_INTESTINE = ItemTags.create(KubeJS.id("intestine"));
        public static final TagKey<Item> KUBEJS_KIDNEY = ItemTags.create(KubeJS.id("kidney"));
        public static final TagKey<Item> KUBEJS_LIVER = ItemTags.create(KubeJS.id("liver"));
        public static final TagKey<Item> KUBEJS_LUNG = ItemTags.create(KubeJS.id("lung"));
        public static final TagKey<Item> KUBEJS_MUSCLE = ItemTags.create(KubeJS.id("muscle"));
        public static final TagKey<Item> KUBEJS_BONE = ItemTags.create(KubeJS.id("bone"));
        public static final TagKey<Item> KUBEJS_GEM = ItemTags.create(KubeJS.id("gem"));
        public static final TagKey<Item> KUBEJS_SPINE = ItemTags.create(KubeJS.id("spine"));
        public static final TagKey<Item> KUBEJS_SPLEEN = ItemTags.create(KubeJS.id("spleen"));
        public static final TagKey<Item> KUBEJS_PANCREAS = ItemTags.create(KubeJS.id("pancreas"));
        public static final TagKey<Item> KUBEJS_STOMACH = ItemTags.create(KubeJS.id("stomach"));
        public static final TagKey<Item> KUBEJS_MACHINE = ItemTags.create(KubeJS.id("machine"));
        public static final TagKey<Item> KUBEJS_MAGIC = ItemTags.create(KubeJS.id("magic"));
        public static final TagKey<Item> KUBEJS_CANDY = ItemTags.create(KubeJS.id("candy"));
        public static final TagKey<Item> KUBEJS_ROSE = ItemTags.create(KubeJS.id("rose"));
        public static final TagKey<Item> KUBEJS_RESOURCE = ItemTags.create(KubeJS.id("resource"));
        public static final TagKey<Item> KUBEJS_REVOLUTION = ItemTags.create(KubeJS.id("revolution"));
        public static final TagKey<Item> KUBEJS_RELIC = ItemTags.create(KubeJS.id("relic"));
        public static final TagKey<Item> KUBEJS_LEGEND = ItemTags.create(KubeJS.id("legend"));
        public static final TagKey<Item> KUBEJS_NATURE = ItemTags.create(KubeJS.id("nature"));
        public static final TagKey<Item> KUBEJS_EVOLUTION = ItemTags.create(KubeJS.id("evolution"));
        public static final TagKey<Item> KUBEJS_FOOD = ItemTags.create(KubeJS.id("food"));
        public static final TagKey<Item> KUBEJS_HUGE = ItemTags.create(KubeJS.id("huge"));
        public static final TagKey<Item> KUBEJS_WARP = ItemTags.create(KubeJS.id("warp"));
        public static final TagKey<Item> KUBEJS_PREHISTORY = ItemTags.create(KubeJS.id("prehistory"));
        public static final TagKey<Item> KUBEJS_DRAGON = ItemTags.create(KubeJS.id("dragon"));
        public static final TagKey<Item> KUBEJS_ENDER = ItemTags.create(KubeJS.id("ender"));
        public static final TagKey<Item> KUBEJS_NETHER = ItemTags.create(KubeJS.id("nether"));
        public static final TagKey<Item> KUBEJS_INFECTED = ItemTags.create(KubeJS.id("infected"));
        public static final TagKey<Item> KUBEJS_BOTANY = ItemTags.create(KubeJS.id("botany"));
        public static final TagKey<Item> KUBEJS_FANTASY = ItemTags.create(KubeJS.id("fantasy"));
        public static final TagKey<Item> KUBEJS_VOID = ItemTags.create(KubeJS.id("void"));
        public static final TagKey<Item> KUBEJS_PLANT = ItemTags.create(KubeJS.id("plant"));
        public static final TagKey<Item> CHESTCAVITY_SALVAGEABLE = ItemTags.create(ResourceLocation.fromNamespaceAndPath("chestcavity", "salvageable"));
        public static final TagKey<Item> KUBEJS_ITEM_RIGHT_CLICKED_ONLY = ItemTags.create(KubeJS.id("item_right_clicked_only"));
        public static final TagKey<Item> KUBEJS_ITEM_RIGHT_CLICKED = ItemTags.create(KubeJS.id("item_right_clicked"));
        public static final TagKey<Item> KUBEJS_PLAYER_TICK_ONLY = ItemTags.create(KubeJS.id("player_tick_only"));
        public static final TagKey<Item> KUBEJS_PLAYER_TICK = ItemTags.create(KubeJS.id("player_tick"));
        public static final TagKey<Item> KUBEJS_KEY_ACTIVE = ItemTags.create(KubeJS.id("key_active"));
        public static final TagKey<Item> KUBEJS_ENTITY_DO_DAMAGE_ONLY = ItemTags.create(KubeJS.id("entity_do_damage_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_DO_DAMAGE = ItemTags.create(KubeJS.id("entity_do_damage"));
        public static final TagKey<Item> KUBEJS_CHEST_CAVITY_UPDATE = ItemTags.create(KubeJS.id("chest_cavity_update"));
        public static final TagKey<Item> KUBEJS_CHEST_CAVITY_UPDATE_ONLY = ItemTags.create(KubeJS.id("chest_cavity_update_only"));
        public static final TagKey<Item> KUBEJS_FOOD_EATEN_ONLY = ItemTags.create(KubeJS.id("food_eaten_only"));
        public static final TagKey<Item> KUBEJS_FOOD_EATEN = ItemTags.create(KubeJS.id("food_eaten"));
        public static final TagKey<Item> KUBEJS_BLOCK_BROKEN_ONLY = ItemTags.create(KubeJS.id("block_broken_only"));
        public static final TagKey<Item> KUBEJS_BLOCK_BROKEN = ItemTags.create(KubeJS.id("block_broken"));
        public static final TagKey<Item> KUBEJS_ENTITY_BE_HURT_ONLY = ItemTags.create(KubeJS.id("entity_be_hurt_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_BE_HURT = ItemTags.create(KubeJS.id("entity_be_hurt"));
        public static final TagKey<Item> KUBEJS_PLAYER_ENCHANT_ONLY = ItemTags.create(KubeJS.id("player_enchant_only"));
        public static final TagKey<Item> KUBEJS_PLAYER_ENCHANT = ItemTags.create(KubeJS.id("player_enchant"));
        public static final TagKey<Item> KUBEJS_ENTITY_LOOT = ItemTags.create(KubeJS.id("entity_loot"));
        public static final TagKey<Item> KUBEJS_ENTITY_LOOT_ONLY = ItemTags.create(KubeJS.id("entity_loot_only"));
        public static final TagKey<Item> KUBEJS_CHEST_LOOT = ItemTags.create(KubeJS.id("chest_loot"));
        public static final TagKey<Item> KUBEJS_CHEST_LOOT_ONLY = ItemTags.create(KubeJS.id("chest_loot_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_TICK = ItemTags.create(KubeJS.id("entity_tick"));
        public static final TagKey<Item> KUBEJS_ENTITY_TICK_ONLY = ItemTags.create(KubeJS.id("entity_tick_only"));
        public static final TagKey<Item> KUBEJS_ISS_PLAYER_SPELL_CAST = ItemTags.create(KubeJS.id("iss_player_spell_cast"));
        public static final TagKey<Item> KUBEJS_ISS_PLAYER_SPELL_CAST_ONLY = ItemTags.create(KubeJS.id("iss_player_spell_cast_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_KILL = ItemTags.create(KubeJS.id("entity_kill"));
        public static final TagKey<Item> KUBEJS_ENTITY_KILL_ONLY = ItemTags.create(KubeJS.id("entity_kill_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_INTERACT = ItemTags.create(KubeJS.id("entity_interact"));
        public static final TagKey<Item> KUBEJS_ENTITY_INTERACT_ONLY = ItemTags.create(KubeJS.id("entity_interact_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_BE_INTERACTED = ItemTags.create(KubeJS.id("entity_be_interacted"));
        public static final TagKey<Item> KUBEJS_ENTITY_BE_INTERACTED_ONLY = ItemTags.create(KubeJS.id("entity_be_interacted_only"));
        public static final TagKey<Item> KUBEJS_BLOCK_RIGHT_CLICKED = ItemTags.create(KubeJS.id("block_right_clicked"));
        public static final TagKey<Item> KUBEJS_BLOCK_RIGHT_CLICKED_ONLY = ItemTags.create(KubeJS.id("block_right_clicked_only"));
        public static final TagKey<Item> KUBEJS_ORGAN_ADD_STATUS_EFFECT = ItemTags.create(KubeJS.id("organ_add_status_effect"));
        public static final TagKey<Item> KUBEJS_ORGAN_ADD_STATUS_EFFECT_ONLY = ItemTags.create(KubeJS.id("organ_add_status_effect_only"));
        public static final TagKey<Item> KUBEJS_EXPOSURE_FRAME_ADDED = ItemTags.create(KubeJS.id("exposure_frame_added"));
        public static final TagKey<Item> KUBEJS_EXPOSURE_FRAME_ADDED_ONLY = ItemTags.create(KubeJS.id("exposure_frame_added_only"));
        public static final TagKey<Item> KUBEJS_SHIELD_BLOCK = ItemTags.create(KubeJS.id("shield_block"));
        public static final TagKey<Item> KUBEJS_SHIELD_BLOCK_ONLY = ItemTags.create(KubeJS.id("shield_block_only"));
        public static final TagKey<Item> KUBEJS_ENTITY_DEATH = ItemTags.create(KubeJS.id("entity_death"));
        public static final TagKey<Item> KUBEJS_ENTITY_DEATH_ONLY = ItemTags.create(KubeJS.id("entity_death_only"));
        public static final TagKey<Item> KUBEJS_ORGAN = ItemTags.create(KubeJS.id("organ"));
    }
    
    @SuppressWarnings("unused")
    public static class Fluids {
        public static final TagKey<Fluid> NUTRIENTS_FLUID = FluidTags.create(KubeJS.id("nutrients_fluid"));
    }
}
