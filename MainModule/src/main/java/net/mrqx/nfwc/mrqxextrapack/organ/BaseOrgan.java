package net.mrqx.nfwc.mrqxextrapack.organ;

import dev.latvian.mods.rhino.Callable;
import dev.latvian.mods.rhino.NativeObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.tooltip.BaseTooltip;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;

import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

@SuppressWarnings({"unused", "UnusedReturnValue"})
public class BaseOrgan {
    protected final String itemId;
    protected Supplier<? extends Item> itemSupplier;
    protected final boolean pseudoOrgan;
    protected final List<ScoreEntry> scores = new ArrayList<>();
    protected final Map<String, StrategyEntry> strategies = new HashMap<>();
    protected final BaseTooltip baseTooltip;
    protected String texturePathPrefix = "organs/";
    
    public BaseOrgan(RegistryObject<? extends Item> itemRegistryObject) {
        this(itemRegistryObject, false);
        this.itemSupplier = itemRegistryObject;
    }
    
    public BaseOrgan(RegistryObject<? extends Item> itemRegistryObject, boolean pseudoOrgan) {
        this(Objects.requireNonNull(itemRegistryObject.getId()), pseudoOrgan);
        this.itemSupplier = itemRegistryObject;
    }
    
    public BaseOrgan(ResourceLocation itemId) {
        this(itemId, false);
        this.itemSupplier = () -> ForgeRegistries.ITEMS.getValue(itemId);
    }
    
    public BaseOrgan(String itemId) {
        this(itemId, false);
        this.itemSupplier = () -> ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(itemId));
    }
    
    public BaseOrgan(ResourceLocation itemId, boolean pseudoOrgan) {
        this(itemId.toString(), pseudoOrgan);
        this.itemSupplier = () -> ForgeRegistries.ITEMS.getValue(itemId);
    }
    
    public BaseOrgan(String itemId, boolean pseudoOrgan) {
        this.itemId = itemId;
        this.pseudoOrgan = pseudoOrgan;
        this.baseTooltip = new BaseTooltip(this.itemId);
        this.itemSupplier = () -> ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(itemId));
    }
    
    public BaseOrgan addScore(ResourceLocation id, double value) {
        return this.addScore(id.toString(), value);
    }
    
    public BaseOrgan addScore(String id, double value) {
        scores.add(new ScoreEntry(id, value));
        return this;
    }
    
    public BaseOrgan addStrategy(String eventId, PentaConsumer<NativeObject, Object, ItemStack, Double, String> func) {
        return addStrategy(eventId, CallableConverter.toCallable(args -> {
            func.apply((NativeObject) args[0], args[1], (ItemStack) args[2], (Double) args[3], (String) args[4]);
        }), 0);
    }
    
    public BaseOrgan addOnlyStrategy(String eventId, PentaConsumer<NativeObject, Object, ItemStack, Double, String> func) {
        return addOnlyStrategy(eventId, CallableConverter.toCallable(args -> {
            func.apply((NativeObject) args[0], args[1], (ItemStack) args[2], (Double) args[3], (String) args[4]);
        }), 0);
    }
    
    public BaseOrgan addStrategy(String eventId, Consumer<Object[]> func) {
        return addStrategy(eventId, CallableConverter.toCallable(func), 0);
    }
    
    public BaseOrgan addOnlyStrategy(String eventId, Consumer<Object[]> func) {
        return addOnlyStrategy(eventId, CallableConverter.toCallable(func), 0);
    }
    
    public BaseOrgan addStrategy(String eventId, Callable func) {
        return addStrategy(eventId, func, 0);
    }
    
    public BaseOrgan addOnlyStrategy(String eventId, Callable func) {
        return addOnlyStrategy(eventId, func, 0);
    }
    
    public BaseOrgan addStrategy(String eventId, Callable func, int priority) {
        strategies.computeIfAbsent(eventId, k -> new StrategyEntry())
            .defaultFuncs.add(new PriorityFunc(func, priority));
        return this;
    }
    
    public BaseOrgan addOnlyStrategy(String eventId, Callable func, int priority) {
        strategies.computeIfAbsent(eventId, k -> new StrategyEntry())
            .onlyFuncs.add(new PriorityFunc(func, priority));
        return this;
    }
    
    public String getItemId() {
        return this.itemId;
    }
    
    public @Nullable Item getItem() {
        return this.itemSupplier.get();
    }
    
    public boolean isPseudoOrgan() {
        return this.pseudoOrgan;
    }
    
    public List<ScoreEntry> getScores() {
        return this.scores;
    }
    
    public Map<String, StrategyEntry> getStrategies() {
        return this.strategies;
    }
    
    public BaseTooltip getTooltip() {
        return this.baseTooltip;
    }
    
    public String getTexturePathPrefix() {
        return this.texturePathPrefix;
    }
    
    public record ScoreEntry(String id, double value) {
    }
    
    public static class StrategyEntry {
        public final List<PriorityFunc> defaultFuncs = new ArrayList<>();
        public final List<PriorityFunc> onlyFuncs = new ArrayList<>();
    }
    
    public record PriorityFunc(Callable func, int priority) {
    }
    
    @FunctionalInterface
    public interface PentaConsumer<P1, P2, P3, P4, P5> {
        void apply(P1 p1, P2 p2, P3 p3, P4 p4, P5 p5);
    }
}