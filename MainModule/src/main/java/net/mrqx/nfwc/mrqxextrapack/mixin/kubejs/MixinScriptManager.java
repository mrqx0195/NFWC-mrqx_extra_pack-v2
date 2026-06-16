package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import dev.latvian.mods.kubejs.script.ScriptManager;
import dev.latvian.mods.kubejs.script.ScriptType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxScriptManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScriptManager.class)
public abstract class MixinScriptManager {
    @Shadow(remap = false)
    @Final
    public ScriptType scriptType;
    
    @Inject(method = "reload(Lnet/minecraft/server/packs/resources/ResourceManager;)V", at = @At("HEAD"), remap = false)
    public void injectReload(ResourceManager resourceManager, CallbackInfo ci) {
        MrqxScriptManager.onScriptManagerReload((ScriptManager) (Object) this, resourceManager, scriptType);
    }
    
    @SuppressWarnings("DiscouragedShift")
    @Inject(method = "load()V",
        at = @At(
            value = "INVOKE",
            target = "Ljava/util/Map;values()Ljava/util/Collection;",
            shift = At.Shift.BEFORE,
            by = -3,
            remap = false
        ),
        remap = false
    )
    public void injectLoadStart(CallbackInfo ci) {
        MrqxScriptManager.onScriptManagerLoadStart((ScriptManager) (Object) this, scriptType);
    }
    
    @Inject(method = "load()V",
        at = @At(
            value = "INVOKE",
            target = "Ldev/latvian/mods/kubejs/util/ConsoleJS;info(Ljava/lang/Object;)Ldev/latvian/mods/kubejs/script/ConsoleLine;",
            shift = At.Shift.AFTER,
            ordinal = 3,
            remap = false
        ),
        remap = false
    )
    public void injectLoadEnd(CallbackInfo ci) {
        MrqxScriptManager.onScriptManagerLoadEnd((ScriptManager) (Object) this, scriptType);
    }
}
