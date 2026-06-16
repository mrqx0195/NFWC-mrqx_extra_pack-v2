package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.Scriptable;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ScriptableRegistry {
    public static final ScriptableRegistry INSTANCE = new ScriptableRegistry();
    public final Map<String, ScriptableObjectWrapper> objects = new ConcurrentHashMap<>();
    
    public void register(String name, Scriptable obj) {
        objects.put(name, new ScriptableObjectWrapper(obj));
    }
    
    public void register(String name, Scriptable obj, Context cx) {
        objects.put(name, new ScriptableObjectWrapper(obj, cx));
    }
    
    public @Nullable ScriptableObjectWrapper get(String name) {
        return objects.get(name);
    }
    
    public boolean contains(String name) {
        return objects.containsKey(name);
    }
}