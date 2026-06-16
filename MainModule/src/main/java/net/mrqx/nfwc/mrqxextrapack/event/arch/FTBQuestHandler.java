package net.mrqx.nfwc.mrqxextrapack.event.arch;

import dev.architectury.event.EventResult;
import dev.ftb.mods.ftbquests.api.FTBQuestsAPI;
import dev.ftb.mods.ftbquests.events.ObjectCompletedEvent;
import dev.ftb.mods.ftbquests.quest.Chapter;
import dev.ftb.mods.ftbquests.quest.Quest;
import dev.ftb.mods.ftbquests.quest.task.Task;

public class FTBQuestHandler {
    public static final String TREE_CHAPTER_ID = "594AA7CC1FBE7B4D";
    
    public static EventResult onTaskCompleted(ObjectCompletedEvent.TaskEvent event) {
        Task task = event.getTask();
        Chapter chapter = task.getQuestChapter();
        if (chapter != null && TREE_CHAPTER_ID.equals(chapter.getFilename())) {
            event.getOnlineMembers().forEach(player ->
                FTBQuestsAPI.api().getQuestFile(player.level().isClientSide)
                    .getOrCreateTeamData(player).addProgress(task, Integer.MAX_VALUE));
        }
        return EventResult.pass();
    }
    
    public static EventResult onQuestCompleted(ObjectCompletedEvent.QuestEvent event) {
        Quest quest = event.getQuest();
        Chapter chapter = quest.getQuestChapter();
        if (chapter != null && TREE_CHAPTER_ID.equals(chapter.getFilename())) {
            quest.getTasks().forEach(task ->
                event.getOnlineMembers().forEach(player ->
                    FTBQuestsAPI.api().getQuestFile(player.level().isClientSide)
                        .getOrCreateTeamData(player).addProgress(task, Integer.MAX_VALUE))
            );
        }
        return EventResult.pass();
    }
}
