package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.latvian.mods.kubejs.script.data.GeneratedResourcePack;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Mixin(value = GeneratedResourcePack.class, remap = false)
public class MixinGeneratedResourcePack {
    @WrapOperation(method = "getGenerated()Ljava/util/Map;", at = @At(value = "INVOKE", target = "Ljava/util/stream/Stream;toList()Ljava/util/List;", ordinal = 1))
    private List<Path> wrapGetGenerated(Stream<Path> instance, Operation<List<Path>> original) {
        List<Path> called = new ArrayList<>(original.call(instance));
        for (Path path : called.stream().toList()) {
            String s = path.toString();
            if (s.contains("irons_spellbooks") && (s.contains("worldgen") || s.contains("biome_modifier"))) {
                MrqxExtraPack.LOGGER.info("Found irons_spellbooks data: {} , removed", path);
                called.remove(path);
            }
        }
        return called;
    }
}
