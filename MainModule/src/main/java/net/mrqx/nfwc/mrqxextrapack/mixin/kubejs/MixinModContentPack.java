package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import com.whisent.kubeloader.definition.ContentPackUtils;
import com.whisent.kubeloader.definition.PackLoadingContext;
import com.whisent.kubeloader.impl.mod.ModContentPack;
import com.whisent.kubeloader.klm.MixinManager;
import com.whisent.kubeloader.klm.dsl.MixinDSL;
import com.whisent.kubeloader.klm.dsl.MixinDSLParser;
import dev.latvian.mods.kubejs.script.ScriptFileInfo;
import dev.latvian.mods.kubejs.script.ScriptPack;
import dev.latvian.mods.kubejs.script.ScriptSource;
import dev.latvian.mods.kubejs.util.UtilsJS;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.forgespi.language.IModInfo;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.stream.Stream;

/**
 * 修复开发环境问题
 */
@Mixin(ModContentPack.class)
public abstract class MixinModContentPack {
    @Shadow(remap = false)
    @Final
    private IModInfo mod;
    
    @Inject(method = "createPack", at = @At("HEAD"), remap = false, cancellable = true)
    private void fixCreatePack(PackLoadingContext context, CallbackInfoReturnable<ScriptPack> cir) throws IOException {
        Path modPath = this.mod.getOwningFile().getFile().getFilePath();
        if (Files.isDirectory(modPath) && !FMLLoader.isProduction()) {
            Path resourceRoot = mrqxExtraPack$locateResourceRoot(modPath);
            if (resourceRoot == null || !Files.exists(resourceRoot)) {
                cir.setReturnValue(null);
                return;
            }
            ScriptPack pack = ContentPackUtils.createEmptyPack(context, this.mod.getModId());
            String folderName = context.folderName();
            String prefix = "contentpacks/" + folderName + "/";
            String commonPrefix = "contentpacks/common_scripts/";
            
            Path contentPacksDir = resourceRoot.resolve("contentpacks");
            if (Files.isDirectory(contentPacksDir)) {
                try (Stream<Path> walk = Files.walk(contentPacksDir)) {
                    walk.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(".js"))
                        .filter(p -> {
                            String relative = resourceRoot.relativize(p).toString().replace('\\', '/');
                            return relative.startsWith(prefix) || relative.startsWith(commonPrefix);
                        })
                        .forEach(jsFile -> {
                            String relativePath = resourceRoot.relativize(jsFile).toString().replace('\\', '/');
                            ScriptFileInfo fileInfo = new ScriptFileInfo(pack.info, relativePath);
                            ScriptSource scriptSource = info -> {
                                try (BufferedReader reader = Files.newBufferedReader(jsFile)) {
                                    return reader.lines().toList();
                                } catch (IOException e) {
                                    throw new RuntimeException("Failed to read script file: " + jsFile, e);
                                }
                            };
                            context.loadFile(pack, fileInfo, scriptSource);
                        });
                }
            }
            cir.setReturnValue(pack);
        }
    }
    
    @Inject(method = "loadMixins", at = @At("HEAD"), remap = false, cancellable = true)
    private void fixLoadMixins(PackLoadingContext context, CallbackInfo ci) throws IOException {
        Path modPath = this.mod.getOwningFile().getFile().getFilePath();
        if (Files.isDirectory(modPath) && !FMLLoader.isProduction()) {
            if (!context.manager().scriptType.isStartup() && UtilsJS.staticServer == null) {
                ci.cancel();
                return;
            }
            Path resourceRoot = mrqxExtraPack$locateResourceRoot(modPath);
            if (resourceRoot == null || !Files.exists(resourceRoot)) {
                ci.cancel();
                return;
            }
            Path mixinScriptsDir = resourceRoot.resolve("mixin_scripts");
            if (Files.isDirectory(mixinScriptsDir)) {
                try (Stream<Path> walk = Files.walk(mixinScriptsDir)) {
                    walk.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(".js"))
                        .forEach(jsFile -> {
                            try {
                                String sourceCode = Files.readString(jsFile);
                                String targetFile = mrqxExtraPack$extractTargetFileFromComments(sourceCode);
                                List<MixinDSL> dsls = MixinDSLParser.parse(sourceCode);
                                String fullPath = "mod:" + this.mod.getModId() + "!/" + resourceRoot.relativize(jsFile).toString().replace('\\', '/');
                                
                                for (MixinDSL dsl : dsls) {
                                    if (targetFile != null && !targetFile.isEmpty()) {
                                        dsl.setSourcePath(fullPath);
                                        dsl.setTargetFile(targetFile);
                                    } else {
                                        dsl.setTargetFile(fullPath);
                                    }
                                    MixinManager.addMixinDSL(fullPath, dsl);
                                }
                                if (!dsls.isEmpty()) {
                                    MrqxExtraPack.LOGGER.info("Loaded {} mixin DSLs from mod directory entry: {}", dsls.size(), fullPath);
                                }
                            } catch (IOException e) {
                                MrqxExtraPack.LOGGER.error("Failed to read mixin file from mod directory: {}", jsFile, e);
                            }
                        });
                }
            }
            ci.cancel();
        }
    }
    
    @Unique
    private Path mrqxExtraPack$locateResourceRoot(Path classOutputPath) {
        Path buildDir = classOutputPath.getParent().getParent().getParent();
        Path candidate = buildDir.resolve("resources/main");
        if (Files.isDirectory(candidate)) {
            return candidate;
        }
        if (Files.isDirectory(classOutputPath.resolve("contentpacks"))) {
            return classOutputPath;
        }
        return null;
    }
    
    @Unique
    private String mrqxExtraPack$extractTargetFileFromComments(String sourceCode) {
        try (BufferedReader reader = new BufferedReader(new StringReader(sourceCode))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmedLine = line.trim();
                if (trimmedLine.startsWith("//")) {
                    Matcher matcher = MixinManager.MIXIN_COMMENT_PATTERN.matcher(trimmedLine);
                    if (matcher.find()) {
                        return matcher.group(1);
                    }
                }
            }
        } catch (IOException e) {
            MrqxExtraPack.LOGGER.error("Error extracting target file from comments", e);
        }
        return null;
    }
}
