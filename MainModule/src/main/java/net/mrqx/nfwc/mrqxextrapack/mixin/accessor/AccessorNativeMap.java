package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import dev.latvian.mods.rhino.Hashtable;
import dev.latvian.mods.rhino.NativeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(NativeMap.class)
public interface AccessorNativeMap {
    @Accessor(value = "entries", remap = false)
    Hashtable getEntries();
}