package net.mrqx.nfwc.mrqxextrapack.mixin.sculk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.latvian.mods.kubejs.core.ServerLevelKJS;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.SculkSpreader;
import net.minecraft.world.level.block.entity.SculkCatalystBlockEntity;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest.SeabornQuestHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SculkCatalystBlockEntity.CatalystListener.class)
public abstract class MixinSculkCatalystBlockEntityCatalystListener implements GameEventListener {
    @WrapOperation(method = "handleGameEvent(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/gameevent/GameEvent;Lnet/minecraft/world/level/gameevent/GameEvent$Context;Lnet/minecraft/world/phys/Vec3;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/SculkSpreader;addCursors(Lnet/minecraft/core/BlockPos;I)V"))
    private void warpAddCursors(SculkSpreader instance, BlockPos pos, int charge, Operation<Void> original, @Local(argsOnly = true) ServerLevel level) {
        if (level instanceof ServerLevelKJS kjs && kjs.kjs$getPersistentData().getBoolean(SeabornQuestHandler.SEABORN_SCULK_SPREAD_CONTROL_ID)) {
            return;
        }
        original.call(instance, pos, charge);
    }
}
