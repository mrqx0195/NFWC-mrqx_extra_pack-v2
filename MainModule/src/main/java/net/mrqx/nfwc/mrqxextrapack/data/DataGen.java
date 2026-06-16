package net.mrqx.nfwc.mrqxextrapack.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.data.gateway.MrqxGatewayProvider;
import net.mrqx.nfwc.mrqxextrapack.data.loot.MrqxLootTableProvider;
import net.mrqx.nfwc.mrqxextrapack.data.model.MrqxItemModelProvider;
import net.mrqx.nfwc.mrqxextrapack.data.other.MrqxTitleProvider;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.MrqxRecipeProvider;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.ars.MrqxEnchantingApparatusRecipeProvider;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.create.MrqxEmptyingRecipeGen;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.create.MrqxFillingRecipeGen;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.create.MrqxMixingRecipeGen;
import net.mrqx.nfwc.mrqxextrapack.data.recipe.create.MrqxSequencedAssemblyRecipeGen;
import net.mrqx.nfwc.mrqxextrapack.data.tag.MrqxBlockTagsProvider;
import net.mrqx.nfwc.mrqxextrapack.data.tag.MrqxDamageTypeTagGenerator;
import net.mrqx.nfwc.mrqxextrapack.data.tag.MrqxFluidTagsProvider;
import net.mrqx.nfwc.mrqxextrapack.data.tag.MrqxItemTagsProvider;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public final class DataGen {
    @SubscribeEvent
    @SuppressWarnings("all")
    public static void dataGen(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        boolean isIncludedServer = event.includeServer();
        boolean isIncludedClient = event.includeClient();
        
        DatapackBuiltinEntriesProvider datapackProvider = new MrqxRegistryDataGenerator(packOutput, lookupProvider);
        generator.addProvider(true, datapackProvider);
        lookupProvider = datapackProvider.getRegistryProvider();
        
        generator.addProvider(isIncludedClient, new MrqxItemModelProvider(packOutput, existingFileHelper));
        
        MrqxBlockTagsProvider blockTagsProvider = new MrqxBlockTagsProvider(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(isIncludedServer, blockTagsProvider);
        generator.addProvider(isIncludedServer, new MrqxItemTagsProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(isIncludedServer, new MrqxFluidTagsProvider(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(isIncludedServer, new MrqxDamageTypeTagGenerator(packOutput, lookupProvider, existingFileHelper));
        generator.addProvider(isIncludedServer, new MrqxLootTableProvider(packOutput));
        
        generator.addProvider(isIncludedServer, new MrqxTitleProvider(packOutput));
        generator.addProvider(isIncludedServer, new MrqxGatewayProvider(packOutput));
        
        generator.addProvider(isIncludedServer, new MrqxRecipeProvider(packOutput));
        generator.addProvider(isIncludedServer, new MrqxEnchantingApparatusRecipeProvider(generator));
        generator.addProvider(isIncludedServer, new MrqxFillingRecipeGen(packOutput));
        generator.addProvider(isIncludedServer, new MrqxEmptyingRecipeGen(packOutput));
        generator.addProvider(isIncludedServer, new MrqxMixingRecipeGen(packOutput));
        generator.addProvider(isIncludedServer, new MrqxSequencedAssemblyRecipeGen(packOutput));
    }
}
