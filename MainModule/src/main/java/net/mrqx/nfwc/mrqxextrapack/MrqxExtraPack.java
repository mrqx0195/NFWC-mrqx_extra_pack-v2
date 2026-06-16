package net.mrqx.nfwc.mrqxextrapack;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.timers.TimerCallbacks;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.registries.RegisterEvent;
import net.mrqx.nfwc.mrqxextrapack.config.MrqxCommonConfig;
import net.mrqx.nfwc.mrqxextrapack.event.arch.ArchEventManager;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.registry.*;
import net.mrqx.nfwc.mrqxextrapack.util.QuestUtils;
import net.mrqx.nfwc.mrqxextrapack.util.Scheduler;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.slf4j.Logger;

import javax.annotation.Nullable;
import java.nio.file.Path;

@Mod(MrqxExtraPack.MODID)
@Mod.EventBusSubscriber
public final class MrqxExtraPack {
    public static final String MODID = "mrqx_extra_pack";
    public static final Logger LOGGER = LogUtils.getLogger();
    @Nullable
    public static ArtifactVersion version = null;
    @Nullable
    private static net.minecraft.server.MinecraftServer currentServer;
    
    public MrqxExtraPack(FMLJavaModLoadingContext modLoadingContext) {
        version = modLoadingContext.getContainer().getModInfo().getVersion();
        modLoadingContext.registerConfig(ModConfig.Type.COMMON, MrqxCommonConfig.COMMON_CONFIG);
        
        IEventBus modEventBus = modLoadingContext.getModEventBus();
        MrqxItems.ITEMS.register(modEventBus);
        MrqxItems.CREATIVE_MODE_TABS.register(modEventBus);
        MrqxEntities.ENTITIES.register(modEventBus);
        MrqxMobEffects.MOB_EFFECTS.register(modEventBus);
        MrqxBlocks.BLOCKS.register(modEventBus);
        MrqxBlocks.BLOCK_ENTITY_TYPES.register(modEventBus);
        MrqxFluids.FLUIDS.register(modEventBus);
        MrqxFluids.FLUID_TYPES.register(modEventBus);
        MrqxRecipes.RECIPE_SERIALIZER.register(modEventBus);
        MrqxRecipes.RECIPE_TYPES.register(modEventBus);
        MrqxPotions.POTIONS.register(modEventBus);
        MrqxAttributes.ATTRIBUTES.register(modEventBus);
        MrqxElementalInjuries.ELEMENTAL_INJURIES.register(modEventBus);
        
        MrqxOrgans.registerOrgans();
        NetworkManager.register();
        TimerCallbacks.SERVER_CALLBACKS.register(new Scheduler.DummyTimerCallbackSerializer<>());
        ArchEventManager.register();
    }
    
    public static ResourceLocation prefix(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
    
    public static Path getSavingPath() {
        if (currentServer != null) {
            return currentServer.getWorldPath(LevelResource.ROOT);
        }
        return Path.of(".");
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onServerAboutToStartEvent(ServerAboutToStartEvent event) {
        currentServer = event.getServer();
        if (FMLLoader.isProduction()) {
            QuestUtils.extractQuestFile(event);
        }
    }
    
    @Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
    public static final class ModEventHandler {
        @SubscribeEvent
        public static void onCommonSetupEvent(FMLCommonSetupEvent event) {
            MrqxFluids.registerInteractions();
        }
        
        @SubscribeEvent
        public static void onRegisterEvent(RegisterEvent event) {
            MrqxCustomStat.register();
        }
    }
}