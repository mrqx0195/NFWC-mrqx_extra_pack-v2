package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.event.EventJS;
import dev.latvian.mods.kubejs.event.EventResult;
import net.minecraftforge.common.MinecraftForge;
import net.mrqx.nfwc.mrqxextrapack.event.TextInputTaskSubmitEvent;
import net.yorunina.maa.compat.kubejs.events.TextInputTaskSubmitJS;
import net.yorunina.maa.networks.KubeTextInputSubmitMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(KubeTextInputSubmitMessage.class)
public abstract class MixinKubeTextInputSubmitMessage {
    @WrapOperation(method = "lambda$handle$0",
        at = @At(
            value = "INVOKE",
            target = "Ldev/latvian/mods/kubejs/event/EventHandler;post(Ldev/latvian/mods/kubejs/event/EventJS;Ljava/lang/Object;)Ldev/latvian/mods/kubejs/event/EventResult;",
            remap = false
        ),
        remap = false
    )
    private static EventResult warpPostEvent(EventHandler instance, EventJS event, Object extraId, Operation<EventResult> original) {
        if (event instanceof TextInputTaskSubmitJS textInputTaskSubmit) {
            TextInputTaskSubmitEvent textInputTaskSubmitEvent = new TextInputTaskSubmitEvent(textInputTaskSubmit.task,
                textInputTaskSubmit.player,
                textInputTaskSubmit.teamData,
                textInputTaskSubmit.inputText,
                extraId.toString());
            MinecraftForge.EVENT_BUS.post(textInputTaskSubmitEvent);
            if (textInputTaskSubmitEvent.isCanceled()) {
                return null;
            }
        }
        return original.call(instance, event, extraId);
    }
}
