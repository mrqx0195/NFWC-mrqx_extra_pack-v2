package net.mrqx.nfwc.mrqxextrapack.client;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterShadersEvent;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.client.model.BakedModelNetherseaBrand;
import net.mrqx.nfwc.mrqxextrapack.client.shader.ColorlessEffect;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxEntities;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
@OnlyIn(Dist.CLIENT)
public final class ClientHandler {
    public static final ResourceLocation MODEL_PREDICATE_TYPE = MrqxExtraPack.prefix("type");
    
    @SuppressWarnings("removal")
    @SubscribeEvent
    public static void onClientSetupEvent(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.UNSTABLE_NUTRIENTS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.FLOWING_UNSTABLE_NUTRIENTS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.HEALING_ADDITIVE.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.FLOWING_HEALING_ADDITIVE.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.IRIDESCENCE_STILL.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxFluids.IRIDESCENCE_FLOWING.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(MrqxBlocks.NETHERSEA_BRAND.get(), RenderType.cutout());
        
        ItemProperties.register(MrqxItems.NETHERSEA_BRAND.get(), MODEL_PREDICATE_TYPE, (stack, level, entity, seed) -> (stack.getCount() - 1) % 16);
    }
    
    @SubscribeEvent
    public static void onItemColorRegistry(RegisterColorHandlersEvent.Item event) {
        event.register((stack, index) -> index == 1 ? IClientFluidTypeExtensions.of(((BucketItem) stack.getItem()).getFluid()).getTintColor() : -1,
            MrqxItems.UNSTABLE_NUTRIENTS_BUCKET.get());
        event.register((stack, index) -> index == 1 ? IClientFluidTypeExtensions.of(((BucketItem) stack.getItem()).getFluid()).getTintColor() : -1,
            MrqxItems.HEALING_ADDITIVE_BUCKET.get());
    }
    
    @SubscribeEvent
    public static void onResourceReload(RegisterShadersEvent event) {
        ColorlessEffect.loadPostChain();
    }
    
    @SubscribeEvent
    public static void registerEntityRenders(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MrqxEntities.ABYSSAL_ANCHORING_SPIKE_FALLING_BLOCK.get(), FallingBlockRenderer::new);
    }
    
    public static final Map<ResourceLocation, BakedModelNetherseaBrand> NETHERSEA_BRAND_MODELS = new HashMap<>();
    
    @SubscribeEvent
    public static void onModelBake(ModelEvent.ModifyBakingResult event) {
        Map<ResourceLocation, BakedModel> registry = event.getModels();
        
        String key = MrqxExtraPack.prefix("nethersea_brand").toString();
        
        registry.keySet().forEach(resourceLocation -> {
            if (resourceLocation.toString().startsWith(key)) {
                BakedModelNetherseaBrand bakedModel = new BakedModelNetherseaBrand(registry.get(resourceLocation));
                NETHERSEA_BRAND_MODELS.put(resourceLocation, bakedModel);
            }
        });
        
        registry.putAll(NETHERSEA_BRAND_MODELS);
        
        ModelResourceLocation inventoryLocation = new ModelResourceLocation(
            MrqxExtraPack.prefix("nethersea_brand"), "inventory"
        );
        BakedModel originalInv = registry.get(inventoryLocation);
        if (originalInv != null) {
            registry.put(inventoryLocation, originalInv);
        }
    }
}
