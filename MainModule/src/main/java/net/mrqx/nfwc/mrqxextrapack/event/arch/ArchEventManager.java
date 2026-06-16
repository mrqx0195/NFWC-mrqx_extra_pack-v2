package net.mrqx.nfwc.mrqxextrapack.event.arch;

import dev.ftb.mods.ftbquests.events.ObjectCompletedEvent;

public class ArchEventManager {
    public static void register() {
        ObjectCompletedEvent.QUEST.register(FTBQuestHandler::onQuestCompleted);
        ObjectCompletedEvent.TASK.register(FTBQuestHandler::onTaskCompleted);
    }
}
