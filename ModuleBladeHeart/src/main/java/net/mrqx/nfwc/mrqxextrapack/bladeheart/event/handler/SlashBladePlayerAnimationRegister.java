package net.mrqx.nfwc.mrqxextrapack.bladeheart.event.handler;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.compat.playerAnim.VmdAnimation;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.MrqxBladeHeart;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.client.AdvanceVmdAnimation;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.registry.BladeHeartComboStates;
import net.mrqx.sbr_core.events.SlashBladePlayerAnimationRegistryEvent;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber
public final class SlashBladePlayerAnimationRegister {
    public static final ResourceLocation BP_PROVOCATION_PLAYER_LOCATION = MrqxBladeHeart.prefix("vmd/bp_player.vmd");
    public static final ResourceLocation SB_MOTION_LOCATION = SlashBlade.prefix("model/pa/player_motion.vmd");
    private static final Map<RegistryObject<ComboState>, VmdAnimation> ANIMATIONS = new HashMap<>();
    
    @SubscribeEvent
    public static void onSlashBladePlayerAnimationRegistryEvent(SlashBladePlayerAnimationRegistryEvent event) {
        ANIMATIONS.forEach((key, value) -> event.getAnimation().put(key.getId(), value));
    }
    
    static {
        ANIMATIONS.put(BladeHeartComboStates.BP_PROVOCATION, new VmdAnimation(BP_PROVOCATION_PLAYER_LOCATION, 0, 286, false));
        ANIMATIONS.put(BladeHeartComboStates.BP_PROVOCATION_SLASH, new VmdAnimation(BP_PROVOCATION_PLAYER_LOCATION, 287, 399, false));
        
        ANIMATIONS.put(BladeHeartComboStates.AERIAL_RAVE_B4_1, new AdvanceVmdAnimation(SB_MOTION_LOCATION, 1500, 1515, false).setSpeed(3).setBlendLegs(false));
        ANIMATIONS.put(BladeHeartComboStates.AERIAL_RAVE_B4_2, new AdvanceVmdAnimation(SB_MOTION_LOCATION, 1500, 1515, false).setSpeed(3).setBlendLegs(false));
        ANIMATIONS.put(BladeHeartComboStates.AERIAL_RAVE_B4_3, new AdvanceVmdAnimation(SB_MOTION_LOCATION, 1500, 1515, false).setSpeed(3).setBlendLegs(false));
        ANIMATIONS.put(BladeHeartComboStates.AERIAL_RAVE_B4_4, new VmdAnimation(SB_MOTION_LOCATION, 1500, 1537, false).setBlendLegs(false));
        ANIMATIONS.put(ComboStateRegistry.AERIAL_RAVE_B4_END, new VmdAnimation(SB_MOTION_LOCATION, 1537, 1547, false).setBlendLegs(false));
        
        ANIMATIONS.put(BladeHeartComboStates.SLOW_RISING_STAR, new AdvanceVmdAnimation(SB_MOTION_LOCATION, 2100, 2137, false).setSpeed(0.7f).setBlendLegs(false));
    }
}
