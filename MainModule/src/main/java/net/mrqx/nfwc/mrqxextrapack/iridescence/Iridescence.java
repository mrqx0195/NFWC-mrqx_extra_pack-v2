/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.iridescence;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtIo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.FluidState;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxItemTags;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxCustomStat;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.util.List;

public interface Iridescence {
    ResourceLocation TEXTURE = MrqxExtraPack.prefix("block/iridescence");
    ResourceLocation FLOWING_TEXTURE = MrqxExtraPack.prefix("block/iridescence");
    ResourceLocation OVERLAY_TEXTURE = MrqxExtraPack.prefix("block/iridescence_overlay");
    
    static ResourceLocation getIridescenceId() {
        return MrqxExtraPack.prefix("iridescence");
    }
    
    static boolean isIridescence(FluidState st) {
        return st.is(MrqxFluids.IRIDESCENCE_STILL.get())
            || st.is(MrqxFluids.IRIDESCENCE_FLOWING.get());
    }
    
    static boolean isIridescence(BlockGetter level, BlockPos pos) {
        return isIridescence(level.getFluidState(pos));
    }
    
    static boolean isIridescentItem(ItemStack stack) {
        return stack.is(MrqxItemTags.IRIDESCENT);
    }
    
    static boolean isUnderEffect(LivingEntity entity) {
        return entity.hasEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get());
    }
    
    static int getPosBasedColor(BlockPos pos) {
        return Color.HSBtoRGB((float) samplePos(pos), 1.0F, 1.0F) & 0xFFFFFF;
    }
    
    static int getTimeBasedColor() {
        long timeMS = LocalTime.now().toNanoOfDay() / 1000000;
        int hue = (int) (timeMS % 24000);
        return Color.HSBtoRGB((float) (hue / 24000.0), 1.0f, 1.0f) & 0xFFFFFF;
    }
    
    private static double samplePos(BlockPos pos) {
        long h = (long) pos.getX() * 341873128712L + (long) pos.getZ() * 132897987541L + (long) pos.getY() * 73856093L;
        h = h * h * 42317861L + h * 72211L;
        return (double) ((h & 0x7FFFFFFFFFFFFFFFL) % 1000000) / 1000000.0;
    }
    
    List<DyeColor> DYE_COLORS = List.of(
        DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW, DyeColor.LIME,
        DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE, DyeColor.BLUE,
        DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    );
    
    static Block getRandomColorBlock(LevelAccessor level, String suffix) {
        DyeColor color = DYE_COLORS.get(level.getRandom().nextInt(DYE_COLORS.size()));
        ResourceLocation id = ResourceLocation.withDefaultNamespace(color.getName() + "_" + suffix);
        return ForgeRegistries.BLOCKS.getValue(id);
    }
    
    static Block getRandomColorBlock(double d, String suffix) {
        DyeColor color = DYE_COLORS.get((int) (d * DYE_COLORS.size()));
        ResourceLocation id = ResourceLocation.withDefaultNamespace(color.getName() + "_" + suffix);
        return ForgeRegistries.BLOCKS.getValue(id);
    }
    
    int TICKS_IN_HOUR = 1200;
    
    static int getAmplifierOnApply(LivingEntity entity, int original) {
        MobEffectInstance cooldown = entity.getEffect(MrqxMobEffects.IRIDESCENT_COOLDOWN.get());
        if (cooldown == null) {
            return original;
        }
        if (cooldown.getAmplifier() < 1) {
            if (original > 0) {
                return 0;
            }
        }
        return -1;
    }
    
    static int getFullEffectLength(int amplifier) {
        return getOnsetLength() + getEffectLength(amplifier);
    }
    
    static int getEffectLength(int amplifier) {
        return getComeupLength() + getPeakLength(amplifier) + getOffsetLength();
    }
    
    static int getOnsetLength() {
        return TICKS_IN_HOUR * MrqxIridescenceConfig.iridescenceInitialDuration / 60;
    }
    
    static int getComeupLength() {
        return TICKS_IN_HOUR;
    }
    
    static int getPeakLength(int amplifier) {
        return TICKS_IN_HOUR * (4 + amplifier);
    }
    
    static int getOffsetLength() {
        return TICKS_IN_HOUR * 3;
    }
    
    static int getAfterglowDuration() {
        return TICKS_IN_HOUR * MrqxIridescenceConfig.afterglowDuration;
    }
    
    static int getCooldownDuration() {
        return TICKS_IN_HOUR * MrqxIridescenceConfig.iridescenceCooldownDuration;
    }
    
    enum Phase {
        INITIAL,
        UPWARDS,
        PLATEAU,
        DOWNWARDS
    }
    
    static Phase getPhase(LivingEntity entity) {
        MobEffectInstance effect = entity.getEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get());
        if (effect == null) {
            return Phase.INITIAL;
        }
        return getPhase(effect.getDuration(), effect.getAmplifier());
    }
    
    static Phase getPhase(int duration, int amplifier) {
        int timePassed = getEffectLength(amplifier) - duration;
        if (timePassed < 0) {
            return Phase.INITIAL;
        }
        if (timePassed < getComeupLength()) {
            return Phase.UPWARDS;
        }
        return (duration <= getOffsetLength() || amplifier == 0) ? Phase.DOWNWARDS : Phase.PLATEAU;
    }
    
    static boolean shouldWarp(int duration, int amplifier) {
        return getPhase(duration, amplifier) == Phase.PLATEAU && duration % TICKS_IN_HOUR == 0;
    }
    
    static boolean shouldReturn(int duration, int amplifier) {
        return amplifier > 0 && duration == getOffsetLength();
    }
    
    static boolean shouldRequestShaderLoad(int duration, int amplifier) {
        int timePassed = getEffectLength(amplifier) - duration;
        return timePassed == 0;
    }
    
    static void handleShaderForPlayer(ServerPlayer player, boolean load) {
        NetworkManager.sendShaderReload(player, load);
    }
    
    static boolean shouldApplyShader(@Nullable Player player) {
        if (player == null) {
            return false;
        }
        MobEffectInstance effect = player.getEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get());
        return effect != null && effect.getDuration() > 20
            && getPhase(effect.getDuration(), effect.getAmplifier()) != Phase.INITIAL;
    }
    
    static void tryBeginJourney(LivingEntity entity, int amplifier, boolean willingly) {
        amplifier = getAmplifierOnApply(entity, amplifier);
        if (amplifier >= 0) {
            entity.addEffect(new MobEffectInstance(
                MrqxMobEffects.IRIDESCENT_EFFECT.get(),
                getFullEffectLength(amplifier),
                amplifier, true, true
            ));
            entity.removeEffect(MrqxMobEffects.IRIDESCENT_COOLDOWN.get());
            int cooldownDuration = getCooldownDuration();
            if (cooldownDuration > 0) {
                entity.addEffect(new MobEffectInstance(
                    MrqxMobEffects.IRIDESCENT_COOLDOWN.get(),
                    cooldownDuration, amplifier > 0 ? 1 : 0, true, false
                ));
            }
        }
    }
    
    static void saveCookie(ServerPlayer player) {
        CompoundTag tag = new CompoundTag();
        tag.putDouble("x", player.getX());
        tag.putDouble("y", player.getY());
        tag.putDouble("z", player.getZ());
        tag.putString("dim", player.level().dimension().location().toString());
        Path path = MrqxExtraPack.getSavingPath().resolve(player.getUUID() + ".json");
        try {
            Files.createDirectories(path.getParent());
            CompoundTag root = new CompoundTag();
            root.put("data", tag);
            NbtIo.writeCompressed(root, path.toFile());
        } catch (Exception e) {
            MrqxExtraPack.LOGGER.error("Failed to save iridescence cookie", e);
        }
    }
    
    static void endJourney(ServerPlayer player, boolean isEarlyCancel, int amplifier) {
        player.setInvulnerable(false);
        if (!isEarlyCancel) {
            player.awardStat(MrqxCustomStat.IRIDESCENCE_STAT, 1);
            if (amplifier != 0) {
                player.addEffect(new MobEffectInstance(
                    MrqxMobEffects.AFTERGLOW.get(),
                    getAfterglowDuration(), 0, true, true
                ));
            }
        }
        Path path = MrqxExtraPack.getSavingPath().resolve(player.getUUID() + ".json");
        try {
            if (Files.exists(path)) {
                CompoundTag root = NbtIo.readCompressed(path.toFile());
                CompoundTag tag = root.getCompound("data");
                String dimStr = tag.getString("dim");
                ResourceLocation dimId = ResourceLocation.tryParse(dimStr);
                if (dimId != null) {
                    ServerLevel targetLevel = player.server.getLevel(ResourceKey.create(Registries.DIMENSION, dimId));
                    if (targetLevel != null) {
                        player.teleportTo(targetLevel, tag.getDouble("x"), tag.getDouble("y"), tag.getDouble("z"), player.getYRot(), player.getXRot());
                    }
                }
                Files.deleteIfExists(path);
            }
        } catch (Exception ignored) {
            player.teleportTo(player.server.overworld(), 0, 64, 0, 0, 0);
        }
    }
}
