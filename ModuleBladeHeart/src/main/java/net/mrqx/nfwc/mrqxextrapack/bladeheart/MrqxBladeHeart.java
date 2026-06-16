package net.mrqx.nfwc.mrqxextrapack.bladeheart;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.registry.BladeHeartComboStates;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.registry.BladeHeartItems;
import org.slf4j.Logger;

@Mod(MrqxBladeHeart.MODID)
public class MrqxBladeHeart {
    public static final String MODID = "mrqx_blade_heart";
    public static final Logger LOGGER = LogUtils.getLogger();
    
    public static ResourceLocation prefix(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
    
    public MrqxBladeHeart(FMLJavaModLoadingContext modLoadingContext) {
        // TODO: 语言文件覆写
        IEventBus modEventBus = modLoadingContext.getModEventBus();
        BladeHeartComboStates.COMBO_STATES.register(modEventBus);
        BladeHeartItems.ITEMS.register(modEventBus);
    }
}
