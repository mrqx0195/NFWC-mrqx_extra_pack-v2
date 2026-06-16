package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.whisent.kubeloader.definition.ContentPack;
import com.whisent.kubeloader.definition.ContentPackUtils;
import com.whisent.kubeloader.impl.mod.ModContentPack;
import com.whisent.kubeloader.impl.mod.ModContentPackProvider;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.forgespi.language.IModInfo;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Mixin(ModContentPackProvider.class)
public abstract class MixinModContentPackProvider {
    @Shadow(remap = false)
    @Final
    private IModInfo mod;
    
    @WrapOperation(method = "scanSingle(Ljava/nio/file/Path;)Lcom/whisent/kubeloader/definition/ContentPack;",
        at = @At(
            value = "INVOKE",
            target = "Lorg/apache/logging/log4j/Logger;warn(Ljava/lang/String;Ljava/lang/Object;)V",
            remap = false
        ),
        remap = false
    )
    private void wrapScanSingleLog(Logger instance, String s, Object o, Operation<Void> original, @Local(name = "e") Exception e) {
        if (o.equals(MrqxExtraPack.MODID)) {
            original.call(instance, s, o);
            MrqxExtraPack.LOGGER.warn("", e);
        }
    }
    
    /**
     * 修复开发环境问题
     */
    @Inject(method = "scanSingle(Ljava/nio/file/Path;)Lcom/whisent/kubeloader/definition/ContentPack;",
        at = @At("HEAD"),
        remap = false,
        cancellable = true
    )
    private void injectScanSingle(Path path, CallbackInfoReturnable<ContentPack> cir) throws IOException {
        if (Files.isDirectory(path) && !FMLLoader.isProduction()) {
            Path contentPackJson = path.resolve("../../../resources/main/contentpacks/contentpack.json");
            if (Files.exists(contentPackJson)) {
                try (InputStream is = Files.newInputStream(contentPackJson)) {
                    cir.setReturnValue(new ModContentPack(this.mod, ContentPackUtils.loadMetaDataOrThrow(is)));
                }
            }
        }
    }
}
