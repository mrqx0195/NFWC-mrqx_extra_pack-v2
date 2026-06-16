package net.mrqx.nfwc.mrqxextrapack.event.js;

import com.almostreliable.morejs.core.Events;
import com.whisent.kubeloader.event.kjs.ItemEntityEvents;
import dev.ftb.mods.ftbxmodcompat.ftbquests.kubejs.FTBQuestsKubeJSEvents;
import dev.latvian.mods.kubejs.bindings.event.ServerEvents;
import dev.latvian.mods.kubejs.script.ScriptType;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.ItemEntityEventHandler;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.PlayerEnchantHandler;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.RecipeHandler;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest.DifficultyQuestHandler;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest.SeabornQuestHandler;

public final class JsEventHandlerRegister {
    public static void registerHighPriorityEvents(ScriptType scriptType) {
        // server
        if (ServerEvents.RECIPES.scriptTypePredicate.test(scriptType)) {
            ServerEvents.RECIPES.listenJava(scriptType, null, RecipeHandler::onRecipesEvent);
        }
    }
    
    public static void registerLowPriorityEvents(ScriptType scriptType) {
        // server
        if (Events.ENCHANTMENT_TABLE_ENCHANT.scriptTypePredicate.test(scriptType)) {
            Events.ENCHANTMENT_TABLE_ENCHANT.listenJava(scriptType, null, PlayerEnchantHandler::onPlayerEnchantEvent);
        }
        if (Events.ENCHANTMENT_TABLE_CHANGED.scriptTypePredicate.test(scriptType)) {
            Events.ENCHANTMENT_TABLE_CHANGED.listenJava(scriptType, null, PlayerEnchantHandler::onEnchantmentTableChanged);
        }
        if (ItemEntityEvents.ITEM_ENTITY_HURT.scriptTypePredicate.test(scriptType)) {
            ItemEntityEvents.ITEM_ENTITY_HURT.listenJava(scriptType, null, ItemEntityEventHandler::onItemEntityHurt);
        }
        if (FTBQuestsKubeJSEvents.CUSTOM_REWARD.scriptTypePredicate.test(scriptType)) {
            FTBQuestsKubeJSEvents.CUSTOM_REWARD.listenJava(scriptType, null, SeabornQuestHandler::onCustomRewardEvent);
            FTBQuestsKubeJSEvents.CUSTOM_REWARD.listenJava(scriptType, null, DifficultyQuestHandler::onCustomRewardEvent);
        }
        
        // client
        if (Events.ENCHANTMENT_TABLE_TOOLTIP.scriptTypePredicate.test(scriptType)) {
            Events.ENCHANTMENT_TABLE_TOOLTIP.listenJava(scriptType, null, PlayerEnchantHandler::onEnchantmentTableTooltipEvent);
        }
        
        // common
        if (ItemEntityEvents.ITEM_ENTITY_TICK.scriptTypePredicate.test(scriptType)) {
            ItemEntityEvents.ITEM_ENTITY_TICK.listenJava(scriptType, null, ItemEntityEventHandler::onItemEntityTick);
        }
    }
}
