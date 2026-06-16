package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(FallingBlockEntity.class)
public interface AccessorFallingBlockEntity {
    @Accessor("blockState")
    BlockState getBlockState();
    
    @Accessor("blockState")
    void setBlockState(BlockState blockState);
    
    @Accessor("cancelDrop")
    boolean getCancelDrop();
    
    @Accessor("cancelDrop")
    void setCancelDrop(boolean cancelDrop);
}
