package net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin;

import jp.nyatla.nymmd.MmdMotionPlayerGL2;
import mods.flammpfeil.slashblade.compat.playerAnim.VmdAnimation;
import net.minecraftforge.common.util.LazyOptional;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = VmdAnimation.class, remap = false)
public interface AccessorVmdAnimation {
    @Accessor("isRunning")
    boolean blade_heart$isRunning();
    
    @Accessor("currentTick")
    int blade_heart$getCurrentTick();
    
    @Accessor("currentTick")
    void blade_heart$setCurrentTick(int currentTick);
    
    @Accessor("loop")
    boolean blade_heart$getLoop();
    
    @Accessor("loop")
    void blade_heart$setLoop(boolean loop);
    
    @Accessor("span")
    double blade_heart$getSpan();
    
    @Accessor("motionPlayer")
    LazyOptional<MmdMotionPlayerGL2> blade_heart$motionPlayer();
}
