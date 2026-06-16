package net.mrqx.nfwc.mrqxextrapack.capability.seaborn;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.nfwc.mrqxextrapack.util.Scheduler;

public class SeabornData implements ISeabornData {
    private final Scheduler<LivingEntity> scheduler = new Scheduler<>();
    private final CompoundTag data = new CompoundTag();
    private boolean dirtyMark;
    private boolean isPrepareToClearNetherseaBrandCount;
    private int netherseaBrandCount;
    
    @Override
    public Scheduler<LivingEntity> getScheduler() {
        return this.scheduler;
    }
    
    @Override
    public CompoundTag getData() {
        return this.data;
    }
    
    @Override
    public boolean isDirty() {
        return this.dirtyMark;
    }
    
    @Override
    public void setDirty(boolean dirtyMark) {
        this.dirtyMark = dirtyMark;
    }
    
    @Override
    public boolean isPrepareToClearNetherseaBrandCount() {
        return this.isPrepareToClearNetherseaBrandCount;
    }
    
    @Override
    public void setPrepareToClearNetherseaBrandCount(boolean flag) {
        this.isPrepareToClearNetherseaBrandCount = flag;
    }
    
    @Override
    public int getNetherseaBrandCount() {
        return this.netherseaBrandCount;
    }
    
    @Override
    public void setNetherseaBrandCount(int netherseaBrandCount) {
        this.netherseaBrandCount = netherseaBrandCount;
    }
    
    public static String getSkillKey(SeabornSkill skill, int level) {
        return skill.getDescriptionId() + "." + level;
    }
    
    @Override
    public SkillState getSkillState(SeabornSkill skill, int level) {
        String key = getSkillKey(skill, level);
        if (data.contains(key)) {
            int state = data.getInt(key);
            SkillState[] skillStates = SkillState.values();
            if (state >= 0 && state < skillStates.length) {
                return skillStates[state];
            }
        }
        return SkillState.LOCKED;
    }
    
    @Override
    public void setSkillState(SeabornSkill skill, int level, SkillState state) {
        data.putInt(getSkillKey(skill, level), state.ordinal());
        this.dirtyMark = true;
    }
    
    @Override
    public void resetAllSkills() {
        for (SeabornSkill skill : SeabornSkill.values()) {
            for (int level = 1; level <= skill.getMaxLevel(); level++) {
                data.remove(getSkillKey(skill, level));
            }
        }
        this.dirtyMark = true;
    }
}
