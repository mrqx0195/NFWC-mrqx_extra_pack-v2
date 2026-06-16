package net.mrqx.nfwc.mrqxextrapack.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class MrqxCommonConfig {
    public static final ForgeConfigSpec COMMON_CONFIG;
    
    public static final ForgeConfigSpec.ConfigValue<String> MOD_VERSION;
    
    static {
        ForgeConfigSpec.Builder commonBuilder = new ForgeConfigSpec.Builder();
        
        MOD_VERSION = commonBuilder
            .comment("不要修改，除非你知道你在做什么。")
            .comment("DO NOT modify unless you know what you are doing.")
            .define("mod_version", "0.0.0");
        
        COMMON_CONFIG = commonBuilder.build();
    }
}
