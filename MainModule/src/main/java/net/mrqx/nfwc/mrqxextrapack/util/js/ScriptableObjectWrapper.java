package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.kubejs.script.ScriptManager;
import dev.latvian.mods.rhino.*;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class ScriptableObjectWrapper {
    private final Scriptable scriptable;
    private final Context cx;
    
    public ScriptableObjectWrapper(Scriptable scriptable) {
        this(scriptable, Objects.requireNonNullElse(ScriptManager.getCurrentContext(), Context.enter()));
    }
    
    public ScriptableObjectWrapper(Scriptable scriptable, Context cx) {
        this.scriptable = scriptable;
        this.cx = cx;
    }
    
    public @Nullable Object get(String name) {
        Object value = scriptable.get(cx, name, scriptable);
        return unwrap(value);
    }
    
    public void put(String name, Object value) {
        scriptable.put(cx, name, scriptable, value);
    }
    
    public boolean has(String name) {
        return scriptable.has(cx, name, scriptable);
    }
    
    public void delete(String name) {
        scriptable.delete(cx, name);
    }
    
    public String[] getPropertyNames() {
        Object[] ids = scriptable.getIds(cx);
        return Arrays.stream(ids)
            .filter(id -> id instanceof String)
            .map(String::valueOf)
            .toArray(String[]::new);
    }
    
    public @Nullable Object callMethod(String methodName, Object... args) {
        Object funcObj = scriptable.get(cx, methodName, scriptable);
        if (!(funcObj instanceof Function func)) {
            throw new IllegalArgumentException("Property '" + methodName + "' is not a function");
        }
        Object result = func.call(cx, scriptable.getParentScope(), scriptable, args);
        return unwrap(result);
    }
    
    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        for (String name : getPropertyNames()) {
            Object value = get(name);
            if (value instanceof Scriptable scriptable1) {
                value = new ScriptableObjectWrapper(scriptable1, cx);
            }
            map.put(name, value);
        }
        return map;
    }
    
    private @Nullable Object unwrap(Object value) {
        if (value.equals(Scriptable.NOT_FOUND) || value.equals(Undefined.instance)) {
            return null;
        }
        if (value instanceof Wrapper wrapper) {
            return wrapper.unwrap();
        }
        return value;
    }
    
    public Scriptable getScriptable() {
        return scriptable;
    }
    
    public Context getContext() {
        return cx;
    }
}