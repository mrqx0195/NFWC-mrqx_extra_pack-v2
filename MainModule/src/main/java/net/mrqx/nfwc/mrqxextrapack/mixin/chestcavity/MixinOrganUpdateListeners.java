package net.mrqx.nfwc.mrqxextrapack.mixin.chestcavity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.MinecraftForge;
import net.mrqx.nfwc.mrqxextrapack.event.OrganScoreUpdateEvent;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.listeners.OrganUpdateListeners;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OrganUpdateListeners.class)
public abstract class MixinOrganUpdateListeners {
    @Inject(method = "call(Lnet/minecraft/world/entity/LivingEntity;Lnet/tigereye/chestcavity/chestcavities/instance/ChestCavityInstance;)V", at = @At("RETURN"), remap = false)
    private static void injectCall(LivingEntity entity, ChestCavityInstance cc, CallbackInfo ci) {
        OrganScoreUpdateEvent event = new OrganScoreUpdateEvent(entity, cc);
        MinecraftForge.EVENT_BUS.post(event);
    }
}
