package net.mrqx.nfwc.mrqxextrapack.mixin.sculk;

import dev.latvian.mods.kubejs.core.ServerLevelKJS;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.SculkShriekerBlockEntity;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest.SeabornQuestHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SculkShriekerBlockEntity.class)
public abstract class MixinSculkShriekerBlockEntity {
    @Inject(method = "canRespond(Lnet/minecraft/server/level/ServerLevel;)Z", at = @At("HEAD"), cancellable = true)
    private void injectCanRespond(ServerLevel level, CallbackInfoReturnable<Boolean> cir) {
        if (level instanceof ServerLevelKJS kjs && kjs.kjs$getPersistentData().getBoolean(SeabornQuestHandler.SEABORN_SCULK_WARDEN_CONTROL_ID)) {
            cir.setReturnValue(false);
        }
    }
}
