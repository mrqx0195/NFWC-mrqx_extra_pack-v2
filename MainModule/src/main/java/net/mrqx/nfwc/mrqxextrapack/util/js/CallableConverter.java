package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.rhino.Callable;
import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.Scriptable;
import dev.latvian.mods.rhino.Undefined;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

public final class CallableConverter {
    public static Callable toCallable(Runnable runnable) {
        return (cx, scope, thisObj, args) -> {
            runnable.run();
            return Undefined.instance;
        };
    }
    
    public static Callable toCallable(Consumer<Object[]> consumer) {
        return (cx, scope, thisObj, args) -> {
            consumer.accept(args);
            return Undefined.instance;
        };
    }
    
    public static Callable toCallable(Function<Object[], Object> func) {
        return (cx, scope, thisObj, args) -> {
            Object result = func.apply(args);
            return result == null ? Undefined.instance : result;
        };
    }
    
    public static Callable toCallable(BiFunction<Scriptable, Object[], Object> func) {
        return (cx, scope, thisObj, args) -> {
            Object result = func.apply(thisObj, args);
            return result == null ? Undefined.instance : result;
        };
    }
    
    public static Callable toCallable(QuadFunction<Context, Scriptable, Scriptable, Object[], Object> func) {
        return func::apply;
    }
    
    @FunctionalInterface
    public interface QuadFunction<A, B, C, D, R> {
        R apply(A a, B b, C c, D d);
    }
}