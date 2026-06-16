package net.mrqx.nfwc.mrqxextrapack.event.handler.quest;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.event.TextInputTaskSubmitEvent;
import net.mrqx.nfwc.mrqxextrapack.util.QuestUtils;
import net.yorunina.maa.compat.kubejs.MAAUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

@Mod.EventBusSubscriber
public final class TextInputHandler {
    private static final Map<String, BiConsumer<String, TextInputTaskSubmitEvent>> HANDLERS = new HashMap<>();
    
    public static BiConsumer<String, TextInputTaskSubmitEvent> register(String targetText, BiConsumer<String, TextInputTaskSubmitEvent> handler) {
        HANDLERS.put(targetText.toLowerCase().replace(' ', '_'), handler);
        return handler;
    }
    
    public static BiConsumer<String, TextInputTaskSubmitEvent> register(String targetText) {
        return register(targetText, TextInputHandler::finishTargetTextTask);
    }
    
    public static BiConsumer<String, TextInputTaskSubmitEvent> register(String targetText, String taskSuffix) {
        String suffix = taskSuffix.toLowerCase().replace(' ', '_');
        return register(targetText, (s, event) ->
            MAAUtils.INSTANCE.onKubeTaskFinish("mrqx_extra_pack:question." + suffix, event.player, QuestUtils::finishTask));
    }
    
    public static void registerAll(String taskSuffix, String... keywords) {
        register(taskSuffix, taskSuffix);
        for (String keyword : keywords) {
            register(keyword, taskSuffix);
        }
    }
    
    @SubscribeEvent
    public static void onTextInputTaskSubmitEvent(TextInputTaskSubmitEvent event) {
        if ("mrqx_extra_pack:first_task".equals(event.kubeId)) {
            event.teamData.addProgress(event.task, 1);
        } else if ("mrqx_extra_pack:question".equals(event.kubeId)) {
            event.teamData.addProgress(event.task, 1);
            HANDLERS.forEach((targetText, handler) -> {
                if (event.inputText.contains(targetText.toLowerCase())) {
                    handler.accept(targetText, event);
                }
            });
        }
    }
    
    static {
        register("Neo");
        register("DLC");
        register("Evil");
        registerAll("mrqx", "0195");
        registerAll("Elemental Injury", "元素损伤");
        registerAll("WIP", "急");
        registerAll("Difficulty", "难");
    }
    
    public static void finishTargetTextTask(String targetText, TextInputTaskSubmitEvent event) {
        MAAUtils.INSTANCE.onKubeTaskFinish("mrqx_extra_pack:question." + targetText.toLowerCase().replace(' ', '_'),
            event.player, QuestUtils::finishTask);
    }
}
