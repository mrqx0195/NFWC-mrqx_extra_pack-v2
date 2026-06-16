package net.mrqx.nfwc.mrqxextrapack.mixin.curios;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraftforge.common.ForgeConfigSpec;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import top.theillusivec4.curios.common.data.CuriosSlotManager;

import java.util.List;

@Mixin(CuriosSlotManager.class)
public abstract class MixinCuriosSlotManager {
    @SuppressWarnings({"rawtypes", "unchecked"})
    @WrapOperation(method = "fromConfig(Ljava/util/Map;)Ljava/util/Set;", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/common/ForgeConfigSpec$ConfigValue;get()Ljava/lang/Object;", remap = false), remap = false)
    private static Object wrapFromConfig(ForgeConfigSpec.ConfigValue<List> instance, Operation<List> original) {
        List list = original.call(instance);
        list.add("id=curio;size=0");
        return list;
    }
}
