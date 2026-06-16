package net.mrqx.nfwc.mrqxextrapack.mixin.chestcavity;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.tigereye.chestcavity.listeners.OrganTickListeners;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OrganTickListeners.class)
public abstract class MixinOrganTickListeners {
    @WrapOperation(method = "TickClimbingAttribute(Lnet/minecraft/world/entity/LivingEntity;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getAttribute(Lnet/minecraft/world/entity/ai/attributes/Attribute;)Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;"
        ),
        remap = false
    )
    private static AttributeInstance wrapTickClimbingAttribute(LivingEntity instance, Attribute attribute, Operation<AttributeInstance> original) {
        AttributeInstance climbSpeed = original.call(instance, attribute);
        if (climbSpeed != null && climbSpeed.getValue() == 0) {
            return null;
        }
        return climbSpeed;
    }
}
