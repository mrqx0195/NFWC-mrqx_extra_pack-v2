package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import net.minecraft.world.level.BlockCollisions;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BlockCollisions.class)
public interface AccessorBlockCollisions {
    @Accessor("context")
    @Mutable
    void setContext(CollisionContext context);
}
