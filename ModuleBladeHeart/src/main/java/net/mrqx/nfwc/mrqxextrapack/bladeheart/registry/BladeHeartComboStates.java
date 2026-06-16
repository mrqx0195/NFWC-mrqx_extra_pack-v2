package net.mrqx.nfwc.mrqxextrapack.bladeheart.registry;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.ability.StunManager;
import mods.flammpfeil.slashblade.event.handler.FallHandler;
import mods.flammpfeil.slashblade.init.DefaultResources;
import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.util.AdvancementHelper;
import mods.flammpfeil.slashblade.util.AttackManager;
import mods.flammpfeil.slashblade.util.KnockBacks;
import mods.flammpfeil.slashblade.util.TimeValueHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.MrqxBladeHeart;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.utils.BladeHeartAttackHelper;

@SuppressWarnings("unused")
public final class BladeHeartComboStates {
    public static final DeferredRegister<ComboState> COMBO_STATES = DeferredRegister.create(ComboState.REGISTRY_KEY, MrqxBladeHeart.MODID);
    public static final ResourceLocation BP_PROVOCATION_LOCATION = MrqxBladeHeart.prefix("vmd/bp_blade.vmd");
    
    public static final RegistryObject<ComboState> BP_PROVOCATION = COMBO_STATES.register("bp_provocation",
        ComboState.Builder.newInstance().startAndEnd(0, 286).priority(50)
            .motionLoc(BP_PROVOCATION_LOCATION)
            .next(entity -> SlashBlade.prefix("none"))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("bp_provocation_slash"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put(0, living -> BladeHeartAttackHelper.addRank(living, 0))
                .build())
            .addTickAction(BladeHeartAttackHelper::keepRank)::build);
    
    public static final RegistryObject<ComboState> BP_PROVOCATION_SLASH = COMBO_STATES.register("bp_provocation_slash",
        ComboState.Builder.newInstance().startAndEnd(287, 399).priority(50)
            .motionLoc(BP_PROVOCATION_LOCATION).next(entity -> SlashBlade.prefix("none"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put(0, living -> BladeHeartAttackHelper.addRank(living, 0))
                .put(2, living -> BladeHeartAttackHelper.doBpAttack(living, 0, 54 - 2))
                .put(3, living -> BladeHeartAttackHelper.doBpAttack(living, -90, 54 - 3))
                .put(4, living -> BladeHeartAttackHelper.doBpAttack(living, 180, 54 - 4))
                .put(5, living -> BladeHeartAttackHelper.doBpAttack(living, 90, 54 - 5))
                .put(54, living -> {
                    BladeHeartAttackHelper.addRank(living, 600);
                    AttackManager.playQuickSheathSoundAction(living);
                })
                .build())
            .addTickAction(BladeHeartAttackHelper::keepRank)
            .nextOfTimeout(entity -> SlashBlade.prefix("none"))::build);
    
    public static final RegistryObject<ComboState> LUNGE = COMBO_STATES.register("lunge",
        ComboState.Builder.newInstance().startAndEnd(34, 55).priority(50).motionLoc(DefaultResources.testLocation)
            .next(ComboState.TimeoutNext.buildFromFrame(10, entity -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("lunge_end"))
            .addTickAction(entity -> {
                long elapsed = ComboState.getElapsed(entity);
                
                if (elapsed < 3) {
                    entity.moveRelative(entity.isInWater() ? 0.35f : 0.8f, new Vec3(0, 0, 1));
                }
                if (elapsed == 1) {
                    AttackManager.playPiercingSoundAction(entity);
                    AttackManager.areaAttack(entity, KnockBacks.toss.action, 0.5f, true, false, true);
                }
                if (elapsed == 2) {
                    AttackManager.areaAttack(entity, KnockBacks.toss.action, 0.5f, true, false, true);
                }
            })
            .addTickAction(FallHandler::fallResist)
            .addHitEffect(StunManager::setStun)::build);
    
    public static final RegistryObject<ComboState> LUNGE_END = COMBO_STATES.register("lunge_end",
        ComboState.Builder.newInstance().startAndEnd(55, 65).priority(50).motionLoc(DefaultResources.testLocation)
            .next(entity -> SlashBlade.prefix("none"))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("lunge_end2"))
            ::build);
    
    public static final RegistryObject<ComboState> LUNGE_END2 = COMBO_STATES.register("lunge_end2",
        ComboState.Builder.newInstance().startAndEnd(65, 90).priority(50).motionLoc(DefaultResources.testLocation)
            .next(entity -> SlashBlade.prefix("none"))
            .nextOfTimeout(entity -> SlashBlade.prefix("none"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put(0, AttackManager::playQuickSheathSoundAction)
                .build())
            .releaseAction(ComboState::releaseActionQuickCharge)::build);
    
    
    public static final RegistryObject<ComboState> AERIAL_RAVE_B4_1 = COMBO_STATES.register("aerial_rave_b4_1",
        ComboState.Builder.newInstance().startAndEnd(1500, 1515).speed(3).priority(79).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(9, entity -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("aerial_rave_b4_2"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0), entity -> AttackManager.doSlash(entity, 45, Vec3.ZERO, false, false, 0.5F, KnockBacks.meteor))
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0) + 1, entity -> AttackManager.doSlash(entity, 50, Vec3.ZERO, true, true, 0.5F, KnockBacks.meteor))
                .build())
            .addTickAction(FallHandler::fallResist).addHitEffect(StunManager::setStun).clickAction(
                a -> AdvancementHelper.grantCriterion(a, AdvancementHelper.ADVANCEMENT_AERIAL_B))::build);
    
    public static final RegistryObject<ComboState> AERIAL_RAVE_B4_2 = COMBO_STATES.register("aerial_rave_b4_2",
        ComboState.Builder.newInstance().startAndEnd(1500, 1515).speed(3).priority(79).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(9, entity -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("aerial_rave_b4_3"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0), entity -> AttackManager.doSlash(entity, 45, Vec3.ZERO, false, false, 0.5F, KnockBacks.meteor))
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0) + 1, entity -> AttackManager.doSlash(entity, 50, Vec3.ZERO, true, true, 0.5F, KnockBacks.meteor))
                .build())
            .addTickAction(FallHandler::fallResist).addHitEffect(StunManager::setStun)::build);
    
    public static final RegistryObject<ComboState> AERIAL_RAVE_B4_3 = COMBO_STATES.register("aerial_rave_b4_3",
        ComboState.Builder.newInstance().startAndEnd(1500, 1515).speed(3).priority(79).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(9, entity -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> MrqxBladeHeart.prefix("aerial_rave_b4_4"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0), entity -> AttackManager.doSlash(entity, 45, Vec3.ZERO, false, false, 0.5F, KnockBacks.meteor))
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0) + 1, entity -> AttackManager.doSlash(entity, 50, Vec3.ZERO, true, true, 0.5F, KnockBacks.meteor))
                .build())
            .addTickAction(FallHandler::fallResist).addHitEffect(StunManager::setStun)::build);
    
    public static final RegistryObject<ComboState> AERIAL_RAVE_B4_4 = COMBO_STATES.register("aerial_rave_b4_4",
        ComboState.Builder.newInstance().startAndEnd(1500, 1537).priority(79).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(9, entity -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> SlashBlade.prefix("aerial_rave_b4_end"))
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0), entity -> AttackManager.doSlash(entity, 45, Vec3.ZERO, false, false, 0.5F, KnockBacks.meteor))
                .put((int) TimeValueHelper.getTicksFromFrames(10 / 3.0) + 1, entity -> AttackManager.doSlash(entity, 50, Vec3.ZERO, true, true, 0.5F, KnockBacks.meteor))
                .build())
            .addTickAction(FallHandler::fallDecrease).addHitEffect(StunManager::setStun)::build);
    
    
    public static final RegistryObject<ComboState> SLOW_RISING_STAR = COMBO_STATES.register("slow_rising_star",
        ComboState.Builder.newInstance().startAndEnd(2100, 2137).speed(0.7f).priority(79).aerial()
            .next(ComboState.TimeoutNext.buildFromFrame(18, (a) -> SlashBlade.prefix("none")))
            .nextOfTimeout(entity -> SlashBlade.prefix("rising_star_end"))
            .clickAction(entity -> {
                entity.setDeltaMovement(0, 0.6, 0);
                entity.setOnGround(false);
                entity.hasImpulse = true;
                AttackManager.doSlash(entity, -57, Vec3.ZERO, false, false, 0.6f, KnockBacks.toss);
            })
            .addTickAction(ComboState.TimeLineTickAction.getBuilder()
                .put((int) TimeValueHelper.getTicksFromFrames(9),
                    entity -> AttackManager.doSlash(entity, -57, Vec3.ZERO, false, false, 0.6f,
                        KnockBacks.toss))
                .build())
            .addTickAction(entity -> {
                long elapsed = ComboState.getElapsed(entity);
                if (elapsed < 3) {
                    Vec3 motion = entity.getDeltaMovement();
                    double yMotion = motion.y;
                    if (yMotion <= 0) {
                        yMotion = 0.6;
                        
                        entity.setOnGround(false);
                        entity.hasImpulse = true;
                    }
                    entity.setDeltaMovement(0, yMotion, 0);
                }
            }).addTickAction(FallHandler::fallResist).addHitEffect(StunManager::setStun)::build);
}
