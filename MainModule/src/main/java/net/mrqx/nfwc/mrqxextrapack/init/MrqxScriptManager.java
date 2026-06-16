package net.mrqx.nfwc.mrqxextrapack.init;

import com.alessandro.astages.api.ARestrictionUtils;
import dev.latvian.mods.kubejs.script.ScriptManager;
import dev.latvian.mods.kubejs.script.ScriptType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.event.js.JsEventHandlerRegister;
import net.mrqx.nfwc.mrqxextrapack.tooltip.TooltipRegistry;
import net.mrqx.nfwc.mrqxextrapack.util.js.ScriptFileInjectManager;

import java.util.List;

public final class MrqxScriptManager {
    public static void onScriptManagerReload(ScriptManager manager, ResourceManager resourceManager, ScriptType scriptType) {
        ScriptFileInjectManager.clearRules();
        MrqxScriptFileInjections.init();
    }
    
    public static void onScriptManagerLoadStart(ScriptManager manager, ScriptType scriptType) {
        if (scriptType.isClient()) {
            TooltipRegistry.get().getOrganTooltips().clear();
            TooltipRegistry.get().getItemTooltips().clear();
            TooltipRegistry.registerOrganTooltips();
            TooltipRegistry.registerItemTooltips();
        }
        if (scriptType.isServer()) {
            ARestrictionUtils.addRestrictionForRecipe("mrqx_extra_pack:recipe/injections/designer_injection",
                "mrqx_extra_pack:ftb_designer_injection_recipe", RecipeType.CRAFTING,
                List.of(MrqxExtraPack.prefix("designer_injection_manual_only")));
        }
        JsEventHandlerRegister.registerHighPriorityEvents(scriptType);
    }
    
    public static void onScriptManagerLoadEnd(ScriptManager manager, ScriptType scriptType) {
        JsEventHandlerRegister.registerLowPriorityEvents(scriptType);
    }
}
