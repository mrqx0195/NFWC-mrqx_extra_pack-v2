package net.mrqx.nfwc.mrqxextrapack.capability.seaborn;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.mrqx.nfwc.mrqxextrapack.util.Scheduler;

public interface ISeabornData {
    Scheduler<LivingEntity> getScheduler();
    
    CompoundTag getData();
    
    boolean isDirty();
    
    void setDirty(boolean dirtyMark);
    
    int getNetherseaBrandCount();
    
    void setNetherseaBrandCount(int netherseaBrandCount);
    
    boolean isPrepareToClearNetherseaBrandCount();
    
    void setPrepareToClearNetherseaBrandCount(boolean flag);
    
    default void clearAndAddNetherseaBrandCount() {
        if (this.isPrepareToClearNetherseaBrandCount()) {
            this.setNetherseaBrandCount(1);
            this.setPrepareToClearNetherseaBrandCount(false);
        } else {
            this.setNetherseaBrandCount(this.getNetherseaBrandCount() + 1);
        }
    }
    
    default void tick(LivingEntity owner) {
        this.getScheduler().onTick(owner);
    }
    
    enum SkillState {
        LOCKED,
        INACTIVE,
        ACTIVE
    }
    
    SkillState getSkillState(SeabornSkill skill, int level);
    
    default SkillState getSkillState(SeabornSkill skill) {
        return getSkillState(skill, 1);
    }
    
    default int getSkillLevel(SeabornSkill skill) {
        for (int level = skill.getMaxLevel(); level >= 1; level--) {
            if (getSkillState(skill, level) == SkillState.ACTIVE) {
                return level;
            }
        }
        return 0;
    }
    
    void setSkillState(SeabornSkill skill, int level, SkillState state);
    
    default void setSkillState(SeabornSkill skill, SkillState state) {
        setSkillState(skill, 1, state);
    }
    
    void resetAllSkills();
    
    default boolean isSkillActive(SeabornSkill skill, int level) {
        return getSkillState(skill, level) == SkillState.ACTIVE;
    }
    
    default boolean isSkillActive(SeabornSkill skill) {
        return isSkillActive(skill, 1);
    }
    
    default boolean isSkillUnlocked(SeabornSkill skill, int level) {
        return getSkillState(skill, level) != SkillState.LOCKED;
    }
    
    default boolean isSkillUnlocked(SeabornSkill skill) {
        return isSkillUnlocked(skill, 1);
    }
    
    static CompoundTag serializeNBT(ISeabornData data) {
        CompoundTag tag = new CompoundTag();
        tag.put("data", data.getData());
        return tag;
    }
    
    static void deserializeNBT(CompoundTag nbt, ISeabornData data) {
        data.getData().merge(nbt.getCompound("data"));
    }
}
