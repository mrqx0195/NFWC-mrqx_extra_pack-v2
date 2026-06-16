package net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import dev.ftb.mods.ftbxmodcompat.ftbquests.kubejs.CustomRewardEventJS;
import dev.latvian.mods.kubejs.event.EventJS;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorKubeReward;

import javax.annotation.Nullable;
import java.util.Set;

public final class DifficultyQuestHandler {
    public static final String DIFFICULTY_LEVEL_TASK_ID_PREFIX = MrqxExtraPack.MODID + ":difficulty_level.";
    
    @Nullable
    public static Object onCustomRewardEvent(EventJS e) {
        CustomRewardEventJS event = (CustomRewardEventJS) e;
        if (event.getReward() instanceof AccessorKubeReward accessor) {
            String kubeId = accessor.getKubeId();
            if (kubeId.startsWith(DIFFICULTY_LEVEL_TASK_ID_PREFIX)) {
                try {
                    String[] s = kubeId.substring(DIFFICULTY_LEVEL_TASK_ID_PREFIX.length()).split("\\.");
                    int level = Integer.parseInt(s[0]);
                    AHolder holder = AHolder.player(event.getEntity());
                    
                    Set.copyOf(AStagesUtils.getStages(holder)).stream()
                        .filter(stage -> stage.startsWith(DIFFICULTY_LEVEL_TASK_ID_PREFIX))
                        .forEach(stage -> AStagesUtils.removeStage(holder, stage, true));
                    AStagesUtils.addStage(holder, DIFFICULTY_LEVEL_TASK_ID_PREFIX + level, true);
                } catch (Exception ex) {
                    MrqxExtraPack.LOGGER.error("Invalid level: {}", kubeId, ex);
                }
            }
        }
        return null;
    }
}
