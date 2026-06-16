package net.mrqx.nfwc.mrqxextrapack.compat.kubejs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import net.mrqx.nfwc.mrqxextrapack.util.js.JsFunctionInvoker;
import net.mrqx.nfwc.mrqxextrapack.util.js.OrganRegistrar;
import net.mrqx.nfwc.mrqxextrapack.util.js.ScriptableRegistry;
import net.mrqx.nfwc.mrqxextrapack.util.js.TooltipExporter;

public class MrqxJsPlugin extends KubeJSPlugin {
    public MrqxJsPlugin() {
    }
    
    @Override
    public void registerBindings(BindingsEvent event) {
        event.add("MrqxJsFunctionInvoker", JsFunctionInvoker.class);
        event.add("MrqxScriptableRegistry", ScriptableRegistry.class);
        event.add("MrqxTooltipExporter", TooltipExporter.class);
        event.add("MrqxOrganRegistrar", OrganRegistrar.class);
    }
}
