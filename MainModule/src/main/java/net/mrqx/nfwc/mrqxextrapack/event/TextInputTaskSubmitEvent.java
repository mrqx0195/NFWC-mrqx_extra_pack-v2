package net.mrqx.nfwc.mrqxextrapack.event;

import dev.ftb.mods.ftbquests.quest.TeamData;
import dev.ftb.mods.ftbquests.quest.task.Task;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;

@Cancelable
public class TextInputTaskSubmitEvent extends Event {
    public final Task task;
    public final String inputText;
    public final ServerPlayer player;
    public final TeamData teamData;
    public final String kubeId;
    
    public TextInputTaskSubmitEvent(Task task, ServerPlayer player, TeamData data, String inputText, String kubeId) {
        this.task = task;
        this.inputText = inputText;
        this.player = player;
        this.teamData = data;
        this.kubeId = kubeId;
    }
    
    public String getInputText() {
        return this.inputText;
    }
    
    public ServerPlayer getPlayer() {
        return this.player;
    }
    
    public TeamData getTeamData() {
        return this.teamData;
    }
    
    public Task getTask() {
        return this.task;
    }
    
    public String getKubeId() {
        return kubeId;
    }
}
