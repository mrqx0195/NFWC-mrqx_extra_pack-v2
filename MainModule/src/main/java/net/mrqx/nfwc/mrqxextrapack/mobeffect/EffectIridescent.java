/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.mobeffect;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.InstantenousMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.player.Player;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

import static net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence.*;

public class EffectIridescent extends MobEffect {
    public EffectIridescent(MobEffectCategory category, int color) {
        super(category, color);
    }
    
    @Override
    public void addAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
        super.addAttributeModifiers(entity, attributeMap, amplifier);
        if (entity.hasEffect(MrqxMobEffects.IRIDESCENT_SETUP.get())) {
            entity.removeEffect(MrqxMobEffects.IRIDESCENT_SETUP.get());
        }
        if (entity instanceof NeutralMob neutral) {
            neutral.stopBeingAngry();
        }
        if (entity instanceof ServerPlayer player && shouldApplyShader(player)) {
            handleShaderForPlayer(player, true);
        }
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        if (duration <= 1) {
            return false;
        }
        if (shouldWarp(duration, amplifier) || shouldReturn(duration, amplifier) || shouldRequestShaderLoad(duration, amplifier)) {
            return true;
        }
        return amplifier == 0 && duration == 2;
    }
    
    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        int duration = Objects.requireNonNull(entity.getEffect(this)).getDuration();
        if (entity instanceof Player player) {
            if (player instanceof ServerPlayer serverPlayer) {
                if (shouldWarp(duration, amplifier)) {
                    if (!player.isInvulnerable()) {
                        player.setInvulnerable(true);
                        saveCookie(serverPlayer);
                    }
                    warpPlayer(serverPlayer);
                }
                if (shouldReturn(duration, amplifier)) {
                    endJourney(serverPlayer, false, amplifier);
                }
                if (shouldRequestShaderLoad(duration, amplifier)) {
                    handleShaderForPlayer(serverPlayer, true);
                }
            }
            if (amplifier == 0 && duration == 2) {
                player.addEffect(new MobEffectInstance(
                    MrqxMobEffects.AFTERGLOW.get(),
                    getAfterglowDuration() / 2, 0, true, true
                ));
            }
        }
        int cooldownDuration = getCooldownDuration();
        if (cooldownDuration > 0) {
            entity.addEffect(new MobEffectInstance(
                MrqxMobEffects.IRIDESCENT_COOLDOWN.get(),
                cooldownDuration, 0, true, false
            ));
        }
    }
    
    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributeMap, int amplifier) {
        if (entity instanceof Player player) {
            if (player instanceof ServerPlayer serverPlayer) {
                handleShaderForPlayer(serverPlayer, false);
                if (player.isInvulnerable()) {
                    endJourney(serverPlayer, true, 0);
                }
            }
        }
        super.removeAttributeModifiers(entity, attributeMap, amplifier);
    }
    
    private static void warpPlayer(ServerPlayer player) {
        ServerLevel overworld = player.server.overworld();
        double x = overworld.getSharedSpawnPos().getX() + player.getRandom().nextInt(200) - 100;
        double z = overworld.getSharedSpawnPos().getZ() + player.getRandom().nextInt(200) - 100;
        double y = overworld.getHeightmapPos(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            new BlockPos((int) x, 0, (int) z)).getY();
        player.teleportTo(overworld, x, y, z, player.getYRot(), player.getXRot());
    }
    
    public static class Setup extends InstantenousMobEffect {
        public Setup(MobEffectCategory category, int color) {
            super(category, color);
        }
        
        @Override
        public void applyEffectTick(@NotNull LivingEntity entity, int amplifier) {
            tryBeginJourney(entity, amplifier, true);
        }
    }
}
