package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.rhino.NativeObject;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.tooltip.BaseTooltip;
import net.mrqx.nfwc.mrqxextrapack.tooltip.TooltipRegistry;

import java.util.LinkedHashMap;
import java.util.Map;

@SuppressWarnings("unused")
public class TooltipExporter {
    public static Map<String, Map<String, Object>> exportOrganTooltipData() {
        NativeObject organTagMap = (NativeObject) JsUtils.getClientScriptObject("OrganTagMap");
        if (organTagMap != null) {
            MrqxOrganTagConstants.TAG_MAP.forEach((s, component) ->
                organTagMap.put(organTagMap.localContext, s, organTagMap, component));
        }
        Map<String, Map<String, Object>> result = new LinkedHashMap<>();
        for (BaseTooltip tooltip : TooltipRegistry.get().getOrganTooltips().values()) {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("default", tooltip.getDefaultTooltips());
            data.put("ctrl", tooltip.getCtrlTooltips());
            data.put("shift", tooltip.getShiftTooltips());
            data.put("alt", tooltip.getAltTooltips());
            data.put("shiftDesc", tooltip.getShiftDescription());
            data.put("shiftHoldingDesc", tooltip.getShiftHoldingDescription());
            data.put("ctrlDesc", tooltip.getCtrlDescription());
            data.put("ctrlHoldingDesc", tooltip.getCtrlHoldingDescription());
            data.put("altDesc", tooltip.getAltDescription());
            data.put("altHoldingDesc", tooltip.getAltHoldingDescription());
            result.put(tooltip.getItemId(), data);
        }
        return result;
    }
    
    public static Map<String, Map<String, Object>> exportItemTooltipData() {
        Map<String, Map<String, Object>> result = new LinkedHashMap<>();
        for (BaseTooltip tooltip : TooltipRegistry.get().getItemTooltips().values()) {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("default", tooltip.getDefaultTooltips());
            data.put("ctrl", tooltip.getCtrlTooltips());
            data.put("shift", tooltip.getShiftTooltips());
            data.put("alt", tooltip.getAltTooltips());
            data.put("shiftDesc", tooltip.getShiftDescription());
            data.put("shiftHoldingDesc", tooltip.getShiftHoldingDescription());
            data.put("ctrlDesc", tooltip.getCtrlDescription());
            data.put("ctrlHoldingDesc", tooltip.getCtrlHoldingDescription());
            data.put("altDesc", tooltip.getAltDescription());
            data.put("altHoldingDesc", tooltip.getAltHoldingDescription());
            result.put(tooltip.getItemId(), data);
        }
        return result;
    }
}