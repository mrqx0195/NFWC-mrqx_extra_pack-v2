package net.mrqx.nfwc.mrqxextrapack.data.loot;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.RandomSequence;
import net.minecraft.world.level.levelgen.RandomSupport;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MrqxLootTableProvider implements DataProvider {
    private static final Logger LOGGER = LogUtils.getLogger();
    private final PackOutput.PathProvider pathProvider;
    private final Set<ResourceLocation> requiredTables;
    private final List<LootTableProvider.SubProviderEntry> subProviders;
    
    public MrqxLootTableProvider(PackOutput output) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.DATA_PACK, "loot_tables");
        this.requiredTables = Collections.emptySet();
        this.subProviders = List.of(new LootTableProvider.SubProviderEntry(MrqxBlockLootProvider::new, LootContextParamSets.BLOCK));
    }
    
    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        final Map<ResourceLocation, LootTable> map = Maps.newHashMap();
        Map<RandomSupport.Seed128bit, ResourceLocation> map1 = new Object2ObjectOpenHashMap<>();
        this.getTables().forEach(subProviderEntry -> subProviderEntry.provider().get().generate((location, builder) -> {
            ResourceLocation resourceLocation = map1.put(RandomSequence.seedForKey(location), location);
            if (resourceLocation != null) {
                Util.logAndPauseIfInIde("Loot table random sequence seed collision on " + resourceLocation + " and " + location);
            }
            
            builder.setRandomSequence(location);
            if (map.put(location, builder.setParamSet(subProviderEntry.paramSet()).build()) != null) {
                throw new IllegalStateException("Duplicate loot table " + location);
            }
        }));
        ValidationContext validationcontext = new ValidationContext(LootContextParamSets.ALL_PARAMS, new LootDataResolver() {
            @SuppressWarnings("unchecked")
            @Override
            @Nullable
            public <T> T getElement(LootDataId<T> id) {
                return (T) (id.type() == LootDataType.TABLE ? map.get(id.location()) : null);
            }
        });
        
        validate(map, validationcontext);
        
        Multimap<String, String> multimap = validationcontext.getProblems();
        if (!multimap.isEmpty()) {
            multimap.forEach((s, s1) -> LOGGER.warn("Found validation problem in {}: {}", s, s1));
            throw new IllegalStateException("Failed to validate loot tables, see logs");
        } else {
            return CompletableFuture.allOf(map.entrySet().stream().map(entry -> {
                ResourceLocation key = entry.getKey();
                LootTable loottable = entry.getValue();
                Path path = this.pathProvider.json(key);
                return DataProvider.saveStable(output, LootDataType.TABLE.parser().toJsonTree(loottable), path);
            }).toArray(CompletableFuture[]::new));
        }
    }
    
    public List<LootTableProvider.SubProviderEntry> getTables() {
        return this.subProviders;
    }
    
    protected void validate(Map<ResourceLocation, LootTable> map, ValidationContext validationcontext) {
        for (ResourceLocation resourcelocation : Sets.difference(this.requiredTables, map.keySet())) {
            validationcontext.reportProblem("Missing built-in table: " + resourcelocation);
        }
        
        map.forEach((resourceLocation, lootTable) -> lootTable.validate(validationcontext.setParams(lootTable.getParamSet()).enterElement("{" + resourceLocation + "}", new LootDataId<>(LootDataType.TABLE, resourceLocation))));
    }
    
    @Override
    public String getName() {
        return "Mrqx Loot Tables";
    }
}
