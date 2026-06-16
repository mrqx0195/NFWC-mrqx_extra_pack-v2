package net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import dev.ftb.mods.ftbxmodcompat.ftbquests.kubejs.CustomRewardEventJS;
import dev.latvian.mods.kubejs.core.ServerLevelKJS;
import dev.latvian.mods.kubejs.event.EventJS;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.ISeabornData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornSkill;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorKubeReward;

import javax.annotation.Nullable;

public final class SeabornQuestHandler {
    public static final String SEABORN_SKILL_CONTROL_TASK_ID_PREFIX = MrqxExtraPack.MODID + ":seaborn_skill_control.";
    public static final String SEABORN_SKILL_CONTROL_STAGE_ID_PREFIX = MrqxExtraPack.MODID + ":seaborn_skill_unlocked.";
    public static final String SEABORN_SCULK_SPREAD_CONTROL_ID = MrqxExtraPack.MODID + ":sculk_spread_control";
    public static final String SEABORN_SCULK_WARDEN_CONTROL_ID = MrqxExtraPack.MODID + ":sculk_warden_control";
    
    @Nullable
    public static Object onCustomRewardEvent(EventJS e) {
        CustomRewardEventJS event = (CustomRewardEventJS) e;
        if (event.getReward() instanceof AccessorKubeReward accessor) {
            String kubeId = accessor.getKubeId();
            if (kubeId.startsWith(SEABORN_SKILL_CONTROL_TASK_ID_PREFIX)) {
                try {
                    String[] s = kubeId.substring(SEABORN_SKILL_CONTROL_TASK_ID_PREFIX.length()).split("\\.");
                    String id = s[0].toUpperCase();
                    SeabornSkill skill = Enum.valueOf(SeabornSkill.class, id);
                    int level = s.length > 2 ? Integer.parseInt(s[1]) : 1;
                    ISeabornData.SkillState state = s.length > 1
                        ? Enum.valueOf(ISeabornData.SkillState.class, s.length > 2
                                                                      ? s[2].toUpperCase()
                                                                      : s[1].toUpperCase())
                        : ISeabornData.SkillState.ACTIVE;
                    
                    event.getEntity().getCapability(SeabornDataCapabilityProvider.SEABORN_DATA)
                        .ifPresent(seabornData -> seabornData.setSkillState(skill, level, state));
                    AStagesUtils.addStage(AHolder.player(event.getEntity()), SEABORN_SKILL_CONTROL_STAGE_ID_PREFIX + id.toLowerCase(), true);
                } catch (Exception ex) {
                    MrqxExtraPack.LOGGER.error("Invalid skill ID: {}", kubeId, ex);
                }
            } else if (kubeId.equals(SEABORN_SCULK_SPREAD_CONTROL_ID) && event.getLevel() instanceof ServerLevelKJS kjs) {
                kjs.kjs$getPersistentData().putBoolean(SEABORN_SCULK_SPREAD_CONTROL_ID, true);
            } else if (kubeId.equals(SEABORN_SCULK_WARDEN_CONTROL_ID) && event.getLevel() instanceof ServerLevelKJS kjs) {
                kjs.kjs$getPersistentData().putBoolean(SEABORN_SCULK_WARDEN_CONTROL_ID, true);
            }
        }
        return null;
    }
    
}
