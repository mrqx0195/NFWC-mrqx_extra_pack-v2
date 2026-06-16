package net.mrqx.nfwc.mrqxextrapack.mixin.nethersea;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.level.BlockCollisions;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.block.NetherseaBrandCollisionContext;
import net.mrqx.nfwc.mrqxextrapack.block.blockentity.BlockEntityNetherseaBrand;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorBlockCollisions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ExperienceOrb.class)
public abstract class MixinExperienceOrb {
    @SuppressWarnings("DataFlowIssue")
    @Inject(method = "tick()V", at = @At("RETURN"))
    private void injectTick(CallbackInfo ci) {
        ExperienceOrb entity = (ExperienceOrb) (Object) this;
        Level level = entity.level();
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }
        BlockCollisions<BlockPos.MutableBlockPos> collisions = new BlockCollisions<>(serverLevel, entity, entity.getBoundingBox().inflate(0.1), false, (blockPos, voxelShape) -> blockPos);
        ((AccessorBlockCollisions) collisions).setContext(new NetherseaBrandCollisionContext(entity));
        collisions.forEachRemaining(blockPos -> {
            if (serverLevel.getBlockEntity(blockPos) instanceof BlockEntityNetherseaBrand netherseaBrand) {
                BlockEntityNetherseaBrand.onExperienceOrbCollisionTick(serverLevel, netherseaBrand, entity);
            }
        });
    }
}
