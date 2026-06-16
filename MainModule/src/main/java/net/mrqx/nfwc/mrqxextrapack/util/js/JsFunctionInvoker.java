package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.kubejs.script.ScriptManager;
import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.NativeFunction;
import dev.latvian.mods.rhino.RhinoException;
import dev.latvian.mods.rhino.Scriptable;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class JsFunctionInvoker {
    public static final JsFunctionInvoker INSTANCE = new JsFunctionInvoker();
    public final Map<String, NativeFunction> functions = new ConcurrentHashMap<>();
    
    public void registerFunction(String name, NativeFunction func) {
        functions.put(name, func);
    }
    
    public Object invoke(String name, Object... args) throws RhinoException {
        NativeFunction func = functions.get(name);
        if (func == null) {
            throw new IllegalArgumentException("Function not registered: " + name);
        }
        
        Context cx = ScriptManager.getCurrentContext();
        Scriptable scope = func.getParentScope();
        if (scope == null) {
            throw new IllegalStateException("Function has no parent scope. Make sure it was created in a scope.");
        }
        @SuppressWarnings("UnnecessaryLocalVariable") Scriptable thisObj = scope;
        
        return func.call(cx, scope, thisObj, args);
    }
    
    public void registerAll(Map<String, NativeFunction> functionMap) {
        functionMap.forEach(this::registerFunction);
    }
    
    public boolean containsFunction(String name) {
        return functions.containsKey(name);
    }
}