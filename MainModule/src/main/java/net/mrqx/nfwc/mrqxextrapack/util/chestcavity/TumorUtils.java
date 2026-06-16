package net.mrqx.nfwc.mrqxextrapack.util.chestcavity;

import dev.latvian.mods.rhino.*;
import net.minecraft.nbt.CompoundTag;

public final class TumorUtils {
    public static CompoundTag genOrganData(Hashtable unformedTumorFluidConfigs, Context cx, String fluidId) {
        NativeObject object = (NativeObject) unformedTumorFluidConfigs.get(cx, fluidId);
        return (CompoundTag) ((NativeJavaObject) ((NativeFunction)
            ScriptableObject.getProperty(object, "genOrganData", cx))
            .call(cx, object.getParentScope(), object, ScriptRuntime.EMPTY_OBJECTS))
            .unwrap();
    }
    
    public static CompoundTag genPotentialOrganData(Hashtable unformedTumorFluidConfigs, Context cx, String fluidId) {
        NativeObject object = (NativeObject) unformedTumorFluidConfigs.get(cx, fluidId);
        return (CompoundTag) ((NativeJavaObject) ((NativeFunction)
            ScriptableObject.getProperty(object, "genPotentialOrganData", cx))
            .call(cx, object.getParentScope(), object, ScriptRuntime.EMPTY_OBJECTS))
            .unwrap();
    }
    
    public static CompoundTag genOrganData(NativeObject tumorConfigModel, Context cx) {
        return (CompoundTag) ((NativeJavaObject) ((NativeFunction)
            ScriptableObject.getProperty(tumorConfigModel, "genOrganData", cx))
            .call(cx, tumorConfigModel.getParentScope(), tumorConfigModel, ScriptRuntime.EMPTY_OBJECTS))
            .unwrap();
    }
    
    public static CompoundTag genPotentialOrganData(NativeObject tumorConfigModel, Context cx) {
        return (CompoundTag) ((NativeJavaObject) ((NativeFunction)
            ScriptableObject.getProperty(tumorConfigModel, "genPotentialOrganData", cx))
            .call(cx, tumorConfigModel.getParentScope(), tumorConfigModel, ScriptRuntime.EMPTY_OBJECTS))
            .unwrap();
    }
}
