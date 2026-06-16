package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.kubejs.KubeJS;
import dev.latvian.mods.kubejs.script.ScriptManager;
import dev.latvian.mods.kubejs.script.ScriptPack;
import dev.latvian.mods.kubejs.server.ServerScriptManager;
import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.NativeFunction;
import dev.latvian.mods.rhino.Scriptable;

import javax.annotation.Nullable;

@SuppressWarnings("UnusedReturnValue")
public final class JsUtils {
    public static @Nullable Object getScriptObject(String name, ScriptManager manager, String packName) {
        if (manager.topLevelScope == null) {
            return null;
        }
        
        Context cx = manager.context;
        if (cx == null) {
            cx = Context.enter();
        }
        
        ScriptPack pack = manager.packs.get(packName);
        Scriptable scope = pack.scope;
        if (scope != null && scope.has(cx, name, scope)) {
            return scope.get(cx, name, scope);
        }
        return null;
    }
    
    public static @Nullable Object getClientScriptObject(String key) {
        return getScriptObject(key, KubeJS.getClientScriptManager(), "client_scripts");
    }
    
    public static @Nullable Object getServerScriptObject(String key) {
        return getScriptObject(key, ServerScriptManager.getScriptManager(), "server_scripts");
    }
    
    public static @Nullable Object callFunction(NativeFunction func, Context cx, Object... args) {
        return callFunction(func, cx, null, args);
    }
    
    public static @Nullable Object callFunction(NativeFunction func, Context cx, @Nullable Scriptable thisObj, Object... args) {
        Scriptable scope = func.getParentScope();
        if (thisObj == null) {
            thisObj = scope;
        }
        return func.call(cx, scope, thisObj, args);
    }
}
