package net.mrqx.nfwc.mrqxextrapack.bladeheart.event.handler;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import com.mojang.datafixers.util.Pair;
import mods.flammpfeil.slashblade.event.BladeMotionEvent;
import mods.flammpfeil.slashblade.event.SlashBladeEvent;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.MrqxBladeHeart;
import net.mrqx.truepower.registry.TruePowerComboStateRegistry;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber
public final class ComboControlHandler {
    public static final String COMBO_CONTROL_STAGE_ID_PREFIX = MrqxBladeHeart.MODID + ":combo_unlocked.";
    private static final Map<ResourceLocation, ResourceLocation> CONTROLLERS = new HashMap<>();
    private static final Map<RegistryObject<ComboState>, RegistryObject<ComboState>> REGISTRY_OBJECT_CONTROLLERS = new HashMap<>();
    
    public static void register(ResourceLocation id) {
        if (ComboStateRegistry.NONE.getId() != null) {
            register(id, ComboStateRegistry.NONE.getId());
        }
    }
    
    public static void register(ResourceLocation id, ResourceLocation target) {
        CONTROLLERS.put(id, target);
    }
    
    public static void register(RegistryObject<ComboState> combo) {
        register(combo, ComboStateRegistry.NONE);
    }
    
    public static void register(RegistryObject<ComboState> combo, RegistryObject<ComboState> target) {
        REGISTRY_OBJECT_CONTROLLERS.put(combo, target);
    }
    
    @SubscribeEvent
    public static void onNextComboEvent(SlashBladeEvent.NextComboEvent event) {
        ResourceLocation resourceLocation = checkCombo(event, event.getNextCombo(), event.getUser());
        if (resourceLocation != null) {
            event.setNextCombo(resourceLocation);
        }
    }
    
    @SubscribeEvent
    public static void onNextOfTimeOutComboEvent(SlashBladeEvent.NextOfTimeOutComboEvent event) {
        ResourceLocation resourceLocation = checkCombo(event, event.getNextCombo(), event.getUser());
        if (resourceLocation != null) {
            event.setNextCombo(resourceLocation);
        }
    }
    
    @SubscribeEvent
    public static void onPerformSlashArtEvent(SlashBladeEvent.PerformSlashArtEvent event) {
        ResourceLocation resourceLocation = checkCombo(event, event.getComboState(), event.getEntityLiving());
        if (resourceLocation != null) {
            event.setComboState(resourceLocation);
        }
    }
    
    @SubscribeEvent
    public static void onBladeMotionEvent(BladeMotionEvent event) {
        ResourceLocation resourceLocation = checkCombo(event, event.getCombo(), event.getEntity());
        if (resourceLocation != null) {
            event.setCombo(resourceLocation);
        }
    }
    
    @Nullable
    public static ResourceLocation checkCombo(Event event, ResourceLocation combo, LivingEntity user) {
        if (!REGISTRY_OBJECT_CONTROLLERS.isEmpty()) {
            REGISTRY_OBJECT_CONTROLLERS.entrySet().stream()
                .map(entry -> new Pair<>(entry.getKey().getId(), entry.getValue().getId()))
                .forEach(entry -> register(entry.getFirst(), entry.getSecond()));
            REGISTRY_OBJECT_CONTROLLERS.clear();
        }
        if (CONTROLLERS.containsKey(combo) && user instanceof Player player) {
            if (!AStagesUtils.hasStage(AHolder.player(player), COMBO_CONTROL_STAGE_ID_PREFIX + combo)) {
                if (event.isCancelable()) {
                    event.cancel();
                }
                return CONTROLLERS.get(combo);
//                return null;
            }
        }
        return null;
    }
    
    static {
        register(ComboStateRegistry.COMBO_B1);
        register(ComboStateRegistry.COMBO_C);
        register(ComboStateRegistry.AERIAL_RAVE_B3);
        
        register(ComboStateRegistry.AERIAL_CLEAVE, ComboStateRegistry.AERIAL_RAVE_A1);
        register(ComboStateRegistry.UPPERSLASH_JUMP);
        register(ComboStateRegistry.RAPID_SLASH, ComboStateRegistry.COMBO_A1);
        register(TruePowerComboStateRegistry.VOID_SLASH, ComboStateRegistry.COMBO_A1);
        
        register(ComboStateRegistry.JUDGEMENT_CUT_END);
    }
}
