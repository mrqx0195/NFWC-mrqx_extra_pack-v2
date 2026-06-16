package net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin;

import mods.arcomit.inspect.client.handler.PressInspectKeyHandler;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.registry.BladeHeartComboStates;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PressInspectKeyHandler.class)
public class MixinPressInspectKeyHandler {
    @Shadow(remap = false)
    private static List<RegistryObject<ComboState>> inspectCombos = null;
    
    @Inject(method = "onClientTick(Lnet/minecraftforge/event/TickEvent$ClientTickEvent;)V", at = @At("HEAD"), remap = false)
    private static void injectOnClientTick(TickEvent.ClientTickEvent event, CallbackInfo ci) {
//        TODO: 根据评价和ctrl按键决定具体嘲讽
//        ci.cancel();
        if (inspectCombos != null && !inspectCombos.contains(BladeHeartComboStates.BP_PROVOCATION)) {
            inspectCombos.clear();
            inspectCombos.add(BladeHeartComboStates.BP_PROVOCATION);
        }
    }
}
