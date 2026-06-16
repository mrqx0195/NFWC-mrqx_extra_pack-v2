package net.mrqx.nfwc.mrqxextrapack.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.mrqx.nfwc.mrqxextrapack.network.NetherseaBrandDetectionEntityMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public abstract class MixinMinecraft {
    @WrapOperation(method = "shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;isCurrentlyGlowing()Z"))
    private boolean wrapShouldEntityAppearGlowing(Entity instance, Operation<Boolean> original) {
        if (NetherseaBrandDetectionEntityMessage.ENTITY_FLAG_MAP.getOrDefault(instance.getId(), false)) {
            return true;
        }
        return original.call(instance);
    }
}
