package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public final class MrqxCustomStat {
    public static final ResourceLocation NETHERSEA_BRAND_COUNT = makeCustomStat("nethersea_brand_count", StatFormatter.DEFAULT);
    public static final ResourceLocation IRIDESCENCE_STAT = makeCustomStat("iridescence_stat", StatFormatter.DEFAULT);
    
    @SuppressWarnings("SameParameterValue")
    private static ResourceLocation makeCustomStat(String key, StatFormatter formatter) {
        ResourceLocation resourcelocation = MrqxExtraPack.prefix(key);
        Registry.register(BuiltInRegistries.CUSTOM_STAT, key, resourcelocation);
        Stats.CUSTOM.get(resourcelocation, formatter);
        return resourcelocation;
    }
    
    public static void register() {
    }
}
