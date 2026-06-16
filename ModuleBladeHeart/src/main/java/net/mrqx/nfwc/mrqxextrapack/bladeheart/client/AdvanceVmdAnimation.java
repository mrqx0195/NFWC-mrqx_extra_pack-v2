package net.mrqx.nfwc.mrqxextrapack.bladeheart.client;

import jp.nyatla.nymmd.MmdException;
import jp.nyatla.nymmd.MmdMotionPlayerGL2;
import jp.nyatla.nymmd.MmdVmdMotionMc;
import mods.flammpfeil.slashblade.client.renderer.model.BladeMotionManager;
import mods.flammpfeil.slashblade.compat.playerAnim.VmdAnimation;
import mods.flammpfeil.slashblade.util.TimeValueHelper;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.MrqxBladeHeart;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin.AccessorVmdAnimation;

/**
 * TODO: 移入 mrqxSBCore
 */
public class AdvanceVmdAnimation extends VmdAnimation {
    private float speed = 1;
    private float currentTickFloat = 0;
    
    public AdvanceVmdAnimation(ResourceLocation loc, double start, double end, boolean loop) {
        super(loc, start, end, loop);
    }
    
    @Override
    public AdvanceVmdAnimation getClone() {
        net.mrqx.sbr_core.mixin.common.AccessorVmdAnimation accessor = (net.mrqx.sbr_core.mixin.common.AccessorVmdAnimation) this;
        AccessorVmdAnimation accessor1 = (AccessorVmdAnimation) accessor;
        AdvanceVmdAnimation newAnimation = new AdvanceVmdAnimation(accessor.sbr_core$getLoc(), accessor.sbr_core$getStart(),
            accessor.sbr_core$getEnd(), accessor1.blade_heart$getLoop());
        newAnimation.setBlendArms(accessor.sbr_core$isBlendArms());
        newAnimation.setBlendLegs(accessor.sbr_core$isBlendLegs());
        newAnimation.setSpeed(this.getSpeed());
        return newAnimation;
    }
    
    @Override
    public void tick() {
        if (this instanceof AccessorVmdAnimation accessor && accessor.blade_heart$isRunning()) {
            this.currentTickFloat += this.getSpeed();
            accessor.blade_heart$setCurrentTick((int) this.currentTickFloat);
            
            double endTicks = accessor.blade_heart$getSpan();
            accessor.blade_heart$setLoop(false);
            if (endTicks <= accessor.blade_heart$getCurrentTick()) {
                this.stop();
            }
        }
    }
    
    public float getSpeed() {
        return speed;
    }
    
    public AdvanceVmdAnimation setSpeed(float speed) {
        this.speed = speed;
        return this;
    }
    
    @SuppressWarnings("DataFlowIssue")
    @Override
    public void setupAnim(float tickDelta) {
        if (this instanceof net.mrqx.sbr_core.mixin.common.AccessorVmdAnimation accessor
            && this instanceof AccessorVmdAnimation accessor1
            && accessor1.blade_heart$motionPlayer().isPresent()) {
            MmdMotionPlayerGL2 mmp = accessor1.blade_heart$motionPlayer().orElse(null);
            double eofTime = 0.0F;
            MmdVmdMotionMc motion = BladeMotionManager.getInstance().getMotion(accessor.sbr_core$getLoc());
            
            try {
                mmp.setVmd(motion);
                eofTime = TimeValueHelper.getMSecFromFrames(motion.getMaxFrame());
            } catch (Exception e) {
                MrqxBladeHeart.LOGGER.warn("Error while setting up animation for motion player", e);
            }
            
            double time = TimeValueHelper.getMSecFromTicks(this.currentTickFloat + tickDelta);
            time = Math.min(eofTime, time);
            time = TimeValueHelper.getMSecFromFrames((float) accessor.sbr_core$getStart()) + time;
            
            try {
                mmp.updateMotion((float) time);
            } catch (MmdException e) {
                MrqxBladeHeart.LOGGER.warn("Error while setting up animation for motion player", e);
            }
            
        }
    }
}
