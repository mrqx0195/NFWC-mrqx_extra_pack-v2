package net.mrqx.nfwc.mrqxextrapack.capability.seaborn;

import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.IExtensibleEnum;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

import javax.annotation.Nullable;

public enum SeabornSkill implements IExtensibleEnum {
    /**
     * （I）增殖策略：被动
     */
    PROLIFERATION_PASSIVE(1),
    /**
     * （III）增殖策略：弱主动
     */
    PROLIFERATION_WEAK_ACTIVE(1),
    /**
     * （V）增殖策略：强活化
     */
    PROLIFERATION_STRONG_ACTIVE(1),
    /**
     * （III）增殖策略：寄生
     */
    PROLIFERATION_PARASITE(1),
    /**
     * （IV）防御策略：持续感染
     */
    DEFENSE_PERSISTENT_INFECTION(1),
    
    /**
     * （II）防御策略：荆棘
     */
    DEFENSE_THORNS(1),
    /**
     * （III）弱化策略：缓慢
     */
    WEAKEN_SLOWDOWN(1),
    /**
     * （III）弱化策略：虚弱
     */
    WEAKEN_WEAK(1),
    /**
     * （III）损伤策略：侵蚀
     */
    DAMAGE_CORROSION(1),
    /**
     * （III）损伤策略：神经
     */
    DAMAGE_NERVOUS(1),
    
    /**
     * （II）保护策略：哺育
     */
    PROTECTION_NOURISH(1),
    /**
     * （II）保护策略：守护
     */
    PROTECTION_GUARD(1),
    /**
     * （III）保护策略：抵抗
     */
    PROTECTION_RESIST(1),
    /**
     * （III）保护策略：急行
     */
    PROTECTION_SPEED(1),
    /**
     * （III）保护策略：攀爬
     */
    PROTECTION_CLIMB(1),
    /**
     * （III）保护策略：助力
     */
    PROTECTION_POWER(1),
    /**
     * （IV）保护策略：治愈
     */
    PROTECTION_HEAL(1),
    
    /**
     * （II）探查策略：生物，造成伤害后客户端发光
     * <p>
     * TODO
     */
    DETECTION_ENTITY(1),
    /**
     * （III）探查策略：群系
     * <p>
     * TODO
     */
    DETECTION_BIOME(1),
    /**
     * （IV）探查策略：结构
     * <p>
     * TODO
     */
    DETECTION_STRUCTURE(1),
    /**
     * （V）探查策略：门扉，永恒祭坛线联动，深渊传送门
     * <p>
     * TODO
     */
    DETECTION_PORTAL(1),
    
    /**
     * 进化：策略
     */
    EVOLUTION_STRATEGY(5),
    /**
     * 进化：增殖
     */
    EVOLUTION_PROLIFERATION(5),
    /**
     * 进化：防御
     */
    EVOLUTION_DEFENSE(5),
    /**
     * 进化：保护
     */
    EVOLUTION_PROTECTION(5),
    /**
     * 进化：探查
     */
    EVOLUTION_DETECTION(5);
    
    private final int maxLevel;
    
    SeabornSkill(int maxLevel) {
        this.maxLevel = maxLevel;
    }
    
    public int getMaxLevel() {
        return maxLevel;
    }
    
    public Component getDescription() {
        return Component.translatable(this.getDescriptionId());
    }
    
    @Nullable
    private String descriptionId;
    
    private String getOrCreateDescriptionId() {
        if (this.descriptionId == null) {
            ResourceLocation resourceLocation = ResourceLocation.parse(this.name().toLowerCase());
            if (resourceLocation.getNamespace().equals(ResourceLocation.DEFAULT_NAMESPACE)) {
                resourceLocation = MrqxExtraPack.prefix(resourceLocation.getPath());
            }
            this.descriptionId = Util.makeDescriptionId("seaborn_skill", resourceLocation);
        }
        
        return this.descriptionId;
    }
    
    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }
    
    @SuppressWarnings("unused")
    public static SeabornSkill create(String name, int maxLevel) {
        throw new IllegalStateException("Enum not extended");
    }
}
