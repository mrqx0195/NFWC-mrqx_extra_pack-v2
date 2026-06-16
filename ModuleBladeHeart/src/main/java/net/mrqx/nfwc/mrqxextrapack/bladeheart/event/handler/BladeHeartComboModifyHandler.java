package net.mrqx.nfwc.mrqxextrapack.bladeheart.event.handler;

import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.init.DefaultResources;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.registry.ComboStateRegistry;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.util.TimeValueHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin.AccessorComboState;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.registry.BladeHeartComboStates;
import net.mrqx.truepower.event.TruePowerComboModifyEvent;
import net.mrqx.truepower.event.handler.ComboModifyHandler;

import java.util.function.Function;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public final class BladeHeartComboModifyHandler {
    public static final Function<LivingEntity, ResourceLocation> NONE = entity -> SlashBlade.prefix("none");
    
    @SubscribeEvent
    public static void onTruePowerComboModifyEvent(TruePowerComboModifyEvent event) {
        ComboState.Builder builder = event.getBuilder();
        ComboState combo = event.getCombo();
        AccessorComboState accessor = (AccessorComboState) combo;
        
        if (combo.getMotionLoc().equals(DefaultResources.ExMotionLocation)) {
            // 审判之刺
            if (checkCombo(combo, 1900, 1923, 50)) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.atLeast(4.0), id(BladeHeartComboStates.LUNGE))
                    .build());
            } else if (combo.getStartFrame() == 1923 && combo.getEndFrame() == 1928 && combo.getPriority() == 50 && combo.getSpeed() == 0.4F) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.all(), id(BladeHeartComboStates.LUNGE))
                    .build());
            } else if (checkCombo(combo, 1928, 1963, 50)) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.atMost(4.0), id(BladeHeartComboStates.LUNGE))
                    .build());
            } else if (checkCombo(combo, 1923, 1928, 45)) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.all(), id(BladeHeartComboStates.LUNGE))
                    .build());
            } else if (checkCombo(combo, 1923, 1928, 50, 0.75F)) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.all(), id(BladeHeartComboStates.LUNGE))
                    .build());
            }
            
            // 裂空刀界
            if (checkCombo(combo, 2200, 2277, 500)) {
                builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                    .put(Range.closed(TimeValueHelper.getTicksFromFrames(17), TimeValueHelper.getTicksFromFrames(20)), id(BladeHeartComboStates.BP_PROVOCATION_SLASH))
                    .build());
            }
            
            if (combo.isAerial()) {
                if (checkCombo(combo, 1400, 1437, 80)) {
                    builder.next(ComboState.TimeoutNext.buildFromFrame(9, id(BladeHeartComboStates.AERIAL_RAVE_B4_1)));
                } else if (checkCombo(combo, 1500, 1515, 79)) {
                    builder.addTickAction(livingEntity ->
                        ComboModifyHandler.cancelAction(livingEntity, -1, false));
                    event.setRemoveDefaultAction(true);
                    event.setCanceled(true);
                } else if (checkCombo(combo, 1500, 1537, 79)) {
                    builder.addTickAction(livingEntity ->
                        ComboModifyHandler.cancelAction(livingEntity, -1, false));
                    event.setRemoveDefaultAction(true);
                    event.setCanceled(true);
                } else if (checkCombo(combo, 1100, 1122, 80)) {
                    builder.next(TimeLineNext.getBuilder().setDefaultNext(accessor.getNextFunction())
                        .put(Range.atLeast(TimeValueHelper.getTicksFromFrames(15)), id(ComboStateRegistry.AERIAL_RAVE_B3))
                        .build());
                } else if (checkCombo(combo, 1210, 1231, 80)) {
                    builder.next(TimeLineNext.getBuilder()
                        .put(Range.atLeast(TimeValueHelper.getTicksFromFrames(13)), id(BladeHeartComboStates.SLOW_RISING_STAR))
                        .build());
                }
            }
        } else if (combo.getMotionLoc().equals(BladeHeartComboStates.BP_PROVOCATION_LOCATION)) {
            builder.addTickAction(livingEntity ->
                ComboModifyHandler.cancelAction(livingEntity, -1, false));
            event.setRemoveDefaultAction(true);
            event.setCanceled(true);
        }
    }
    
    public static boolean checkCombo(ComboState combo, int startFrame, int endFrame, int priority, float speed) {
        return combo.getStartFrame() == startFrame && combo.getEndFrame() == endFrame && combo.getPriority() == priority && combo.getSpeed() == speed;
    }
    
    public static boolean checkCombo(ComboState combo, int startFrame, int endFrame, int priority) {
        return combo.getStartFrame() == startFrame && combo.getEndFrame() == endFrame && combo.getPriority() == priority;
    }
    
    public static Function<LivingEntity, ResourceLocation> id(RegistryObject<ComboState> combo) {
        return entity -> combo.getId();
    }
    
    public static class TimeLineNext implements Function<LivingEntity, ResourceLocation> {
        RangeMap<Double, Function<LivingEntity, ResourceLocation>> timeLine;
        Function<LivingEntity, ResourceLocation> defaultNext;
        
        public static TimeLineNextBuilder getBuilder() {
            return new TimeLineNextBuilder();
        }
        
        TimeLineNext(RangeMap<Double, Function<LivingEntity, ResourceLocation>> timeLine, Function<LivingEntity, ResourceLocation> defaultNext) {
            this.timeLine = timeLine;
            this.defaultNext = defaultNext;
        }
        
        @Override
        public ResourceLocation apply(LivingEntity livingEntity) {
            Function<LivingEntity, ResourceLocation> action = this.timeLine.get((double) ComboState.getElapsed(livingEntity));
            if (action == null) {
                action = defaultNext;
            }
            return action.apply(livingEntity);
        }
        
        public static ResourceLocation defaultFunction(LivingEntity livingEntity) {
            return livingEntity.getMainHandItem().getCapability(ItemSlashBlade.BLADESTATE).map(ISlashBladeState::getComboSeq).orElse(SlashBlade.prefix("none"));
        }
        
        public static class TimeLineNextBuilder {
            RangeMap<Double, Function<LivingEntity, ResourceLocation>> timeLine = TreeRangeMap.create();
            Function<LivingEntity, ResourceLocation> defaultNext = TimeLineNext::defaultFunction;
            
            public TimeLineNextBuilder() {
            }
            
            public TimeLineNextBuilder put(Range<Double> range, Function<LivingEntity, ResourceLocation> action) {
                this.timeLine.put(range, action);
                return this;
            }
            
            public TimeLineNextBuilder setDefaultNext(Function<LivingEntity, ResourceLocation> defaultNext) {
                this.defaultNext = defaultNext;
                return this;
            }
            
            public TimeLineNext build() {
                return new TimeLineNext(this.timeLine, this.defaultNext);
            }
        }
    }
}
