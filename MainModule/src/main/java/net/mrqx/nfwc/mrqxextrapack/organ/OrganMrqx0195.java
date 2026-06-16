package net.mrqx.nfwc.mrqxextrapack.organ;

import com.almostreliable.lootjs.kube.LootContextJS;
import com.almostreliable.morejs.features.enchantment.EnchantmentTableServerEventJS;
import com.hollingsworth.arsnouveau.api.event.EffectResolveEvent;
import com.squoshi.irons_spells_js.events.EntitySpellCastEventJS;
import com.squoshi.irons_spells_js.events.SpellOnCastEventJS;
import dev.latvian.mods.kubejs.block.BlockBrokenEventJS;
import dev.latvian.mods.kubejs.block.BlockRightClickedEventJS;
import dev.latvian.mods.kubejs.entity.LivingEntityDeathEventJS;
import dev.latvian.mods.kubejs.item.FoodEatenEventJS;
import dev.latvian.mods.kubejs.item.ItemClickedEventJS;
import dev.latvian.mods.kubejs.item.ItemEntityInteractedEventJS;
import dev.latvian.mods.kubejs.net.NetworkEventJS;
import dev.latvian.mods.kubejs.player.PlayerChatDecorateEventJS;
import io.github.mortuusars.exposure.forge.api.event.FrameAddedEvent;
import io.redspace.ironsspellbooks.api.events.ModifySpellLevelEvent;
import io.redspace.ironsspellbooks.api.magic.SpellSelectionManager;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.ShieldBlockEvent;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.compat.kubejs.events.EvaluateChestCavityJS;
import net.tigereye.chestcavity.compat.kubejs.events.OpenedEntityTickJS;
import net.tigereye.chestcavity.compat.kubejs.events.OrganAddStatusEffectJS;
import net.tigereye.chestcavity.registration.CCOrganScores;

public class OrganMrqx0195 extends BaseOrgan {
    @SuppressWarnings("unused")
    public OrganMrqx0195() {
        super(MrqxItems.MRQX0195);
        {
            this.addScore(CCOrganScores.SPEED, 0)
                .addScore(CCOrganScores.NERVES, 1)
                .addScore(CCOrganScores.LUCK, 9)
                .addScore(CCOrganScores.HEALTH, 5)
                .addOnlyStrategy("ars_effect_resolve_post", (customData, eventObj, organ, organIndex, slotType) -> {
                    EffectResolveEvent.Post event = (EffectResolveEvent.Post) eventObj;
                    debugLog("ars_effect_resolve_post: {}", event);
                })
                .addOnlyStrategy("ars_effect_resolve_pre", (customData, eventObj, organ, organIndex, slotType) -> {
                    EffectResolveEvent.Pre event = (EffectResolveEvent.Pre) eventObj;
                    debugLog("ars_effect_resolve_pre: {}", event);
                })
                .addOnlyStrategy("block_broken", (customData, eventObj, organ, organIndex, slotType) -> {
                    BlockBrokenEventJS event = (BlockBrokenEventJS) eventObj;
                    debugLog("block_broken: {}", event);
                })
                .addOnlyStrategy("block_right_clicked", (customData, eventObj, organ, organIndex, slotType) -> {
                    BlockRightClickedEventJS event = (BlockRightClickedEventJS) eventObj;
                    debugLog("block_right_clicked: {}", event);
                })
                .addOnlyStrategy("decorate_chat", (customData, eventObj, organ, organIndex, slotType) -> {
                    PlayerChatDecorateEventJS event = (PlayerChatDecorateEventJS) eventObj;
                    debugLog("decorate_chat: {}", event);
                })
                .addOnlyStrategy("chest_cavity_update", (customData, eventObj, organ, organIndex, slotType) -> {
                    EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                    debugLog("chest_cavity_update: {}", event);
                })
                .addOnlyStrategy("organ_take_on", (customData, eventObj, organ, organIndex, slotType) -> {
                    EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                    debugLog("organ_take_on: {}", event);
                })
                .addOnlyStrategy("organ_take_off", (customData, eventObj, organ, organIndex, slotType) -> {
                    EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                    debugLog("organ_take_off: {}", event);
                })
                .addOnlyStrategy("chest_loot", (customData, eventObj, organ, organIndex, slotType) -> {
                    LootContextJS event = (LootContextJS) eventObj;
                    debugLog("chest_loot: {}", event);
                    event.removeLoot(itemStack -> true);
                })
                .addOnlyStrategy("entity_be_hurt", (customData, eventObj, organ, organIndex, slotType) -> {
                    LivingDamageEvent event = (LivingDamageEvent) eventObj;
                    debugLog("entity_be_hurt: {}", event);
                    event.setAmount(0);
                })
                .addOnlyStrategy("entity_death", (customData, eventObj, organ, organIndex, slotType) -> {
                    LivingEntityDeathEventJS event = (LivingEntityDeathEventJS) eventObj;
                    debugLog("entity_death: {}", event);
                })
                .addOnlyStrategy("entity_kill", (customData, eventObj, organ, organIndex, slotType) -> {
                    LivingEntityDeathEventJS event = (LivingEntityDeathEventJS) eventObj;
                    debugLog("entity_kill: {}", event);
                })
                .addOnlyStrategy("entity_do_damage", (customData, eventObj, organ, organIndex, slotType) -> {
                    LivingHurtEvent event = (LivingHurtEvent) eventObj;
                    debugLog("entity_do_damage: {}", event);
                    event.setAmount(0);
                })
                .addOnlyStrategy("entity_be_interacted", (customData, eventObj, organ, organIndex, slotType) -> {
                    ItemEntityInteractedEventJS event = (ItemEntityInteractedEventJS) eventObj;
                    debugLog("entity_be_interacted: {}", event);
                })
                .addOnlyStrategy("entity_interact", (customData, eventObj, organ, organIndex, slotType) -> {
                    ItemEntityInteractedEventJS event = (ItemEntityInteractedEventJS) eventObj;
                    debugLog("entity_interact: {}", event);
                })
                .addOnlyStrategy("entity_loot", (customData, eventObj, organ, organIndex, slotType) -> {
                    LootContextJS event = (LootContextJS) eventObj;
                    debugLog("entity_loot: {}", event);
                    event.removeLoot(itemStack -> true);
                })
                .addOnlyStrategy("entity_tick", (customData, eventObj, organ, organIndex, slotType) -> {
                    OpenedEntityTickJS event = (OpenedEntityTickJS) eventObj;
                    debugLog("entity_tick: {}", event);
                })
                .addOnlyStrategy("exposure_frame_added", (customData, eventObj, organ, organIndex, slotType) -> {
                    FrameAddedEvent event = (FrameAddedEvent) eventObj;
                    debugLog("exposure_frame_added: {}", event);
                })
                .addOnlyStrategy("food_eaten", (customData, eventObj, organ, organIndex, slotType) -> {
                    FoodEatenEventJS event = (FoodEatenEventJS) eventObj;
                    debugLog("food_eaten: {}", event);
                })
                .addOnlyStrategy("iss_entity_spell_cast", (customData, eventObj, organ, organIndex, slotType) -> {
                    EntitySpellCastEventJS event = (EntitySpellCastEventJS) eventObj;
                    debugLog("iss_entity_spell_cast: {}", event);
                })
                .addOnlyStrategy("iss_player_spell_cast", (customData, eventObj, organ, organIndex, slotType) -> {
                    SpellOnCastEventJS event = (SpellOnCastEventJS) eventObj;
                    debugLog("iss_player_spell_cast: {}", event);
                })
                .addOnlyStrategy("iss_spell_level_modify", (customData, eventObj, organ, organIndex, slotType) -> {
                    ModifySpellLevelEvent event = (ModifySpellLevelEvent) eventObj;
                    debugLog("iss_spell_level_modify: {}", event);
                })
                .addOnlyStrategy("iss_spell_selection", (customData, eventObj, organ, organIndex, slotType) -> {
                    SpellSelectionManager.SpellSelectionEvent event = (SpellSelectionManager.SpellSelectionEvent) eventObj;
                    debugLog("iss_spell_selection: {}", event);
                })
                .addOnlyStrategy("item_right_clicked", (customData, eventObj, organ, organIndex, slotType) -> {
                    ItemClickedEventJS event = (ItemClickedEventJS) eventObj;
                    debugLog("item_right_clicked: {}", event);
                })
                .addOnlyStrategy("key_active", (customData, eventObj, organ, organIndex, slotType) -> {
                    NetworkEventJS event = (NetworkEventJS) eventObj;
                    debugLog("key_active: {}", event);
                })
                .addOnlyStrategy("organ_add_status_effect", (customData, eventObj, organ, organIndex, slotType) -> {
                    OrganAddStatusEffectJS event = (OrganAddStatusEffectJS) eventObj;
                    debugLog("organ_add_status_effect: {}", event);
                })
                .addOnlyStrategy("player_enchant", (customData, eventObj, organ, organIndex, slotType) -> {
                    EnchantmentTableServerEventJS event = (EnchantmentTableServerEventJS) eventObj;
                    debugLog("player_enchant: {}", event);
                })
                .addOnlyStrategy("shield_block", (customData, eventObj, organ, organIndex, slotType) -> {
                    ShieldBlockEvent event = (ShieldBlockEvent) eventObj;
                    debugLog("shield_block_added: {}", event);
                })
            ;
        }
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.default.1").withStyle(ChatFormatting.GRAY))
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.default.2").withStyle(ChatFormatting.GRAY))
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.default.3").withStyle(ChatFormatting.GRAY))
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.default.4").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.alt.2"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.alt.3"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.alt.4"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mrqx0195.alt.5"));
        
        this.texturePathPrefix = "organs/";
    }
    
    private static final boolean DEBUG_ENABLED = false;
    
    private static boolean isDebugEnabled() {
        return DEBUG_ENABLED;
    }
    
    private static void debugLog(String message, Object arg) {
        if (isDebugEnabled()) {
            MrqxExtraPack.LOGGER.debug(message, arg);
        }
    }
}