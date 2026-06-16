package net.mrqx.nfwc.mrqxextrapack.event.handler;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import com.simibubi.create.AllBlocks;
import io.redspace.ironsspellbooks.api.events.SpellOnCastEvent;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.SpellRarity;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.capabilities.magic.MagicManager;
import io.redspace.ironsspellbooks.entity.mobs.wizards.fire_boss.FireBossEntity;
import io.redspace.ironsspellbooks.particle.BlastwaveParticleOptions;
import io.redspace.ironsspellbooks.registries.EntityRegistry;
import io.redspace.ironsspellbooks.registries.PoiTypeRegistry;
import io.redspace.ironsspellbooks.registries.SoundRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Objects;
import java.util.Optional;

@Mod.EventBusSubscriber
public final class SpellHandler {
    @SubscribeEvent
    public static void onSpellOnCastEvent(SpellOnCastEvent event) {
        Player player = event.getEntity();
        Level level = player.level();
        if (level instanceof ServerLevel serverlevel && player instanceof ServerPlayer serverPlayer) {
            AbstractSpell spell = SpellRegistry.REGISTRY.get().getValue(ResourceLocation.parse(event.getSpellId()));
            if (spell != null && spell.getRarity(event.getSpellLevel()).getValue() >= SpellRarity.LEGENDARY.getValue()) {
                BlockPos playerBlockPos = player.blockPosition();
                PoiManager poimanager = serverlevel.getPoiManager();
                Optional<BlockPos> keystone = poimanager.findClosest((poi) -> Objects.equals(poi.unwrapKey().orElse(null),
                    PoiTypeRegistry.CINDEROUS_KEYSTONE_POI.getKey()), playerBlockPos, 22, PoiManager.Occupancy.ANY);
                if (keystone.isPresent()) {
                    BlockPos keystonePos = keystone.get();
                    if (playerBlockPos.getY() + 2 >= keystonePos.getY() && serverlevel.getBlockState(keystonePos.above()).is(AllBlocks.HAUNTED_BELL.get())) {
                        if (AStagesUtils.hasStage(AHolder.player(player), "mrqx_extra_pack:designer_fire_boss_unlock")) {
                            AABB exclusiveRange = AABB.ofSize(keystonePos.getCenter(), 80.0F, 80.0F, 80.0F);
                            if (level.getEntitiesOfClass(FireBossEntity.class, exclusiveRange).isEmpty()) {
                                Vec3 center = keystonePos.getCenter().add(0.0F, 0.6, 0.0F);
                                float yRot = Utils.getAngle(center.x, center.z, player.getX(), player.getZ()) * (180F / (float) Math.PI);
                                FireBossEntity fireBoss = EntityRegistry.FIRE_BOSS.get().create(serverlevel);
                                if (fireBoss != null) {
                                    fireBoss.moveTo(center);
                                    fireBoss.setYRot(yRot + 90.0F);
                                    fireBoss.triggerSpawnAnim();
                                    fireBoss.finalizeSpawn(serverlevel, level.getCurrentDifficultyAt(player.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                                    level.addFreshEntity(fireBoss);
                                    tollEffects(serverlevel, player.position(), true);
                                }
                            } else {
                                serverPlayer.connection.send(new ClientboundSetActionBarTextPacket(Component.translatable("item.irons_spellbooks.cinderous_soulcaller.failure.in_progress").withStyle(ChatFormatting.GOLD)));
                                tollEffects(serverlevel, player.position(), false);
                            }
                        } else {
                            serverPlayer.connection.send(new ClientboundSetActionBarTextPacket(Component.translatable("item.irons_spellbooks.cinderous_soulcaller.failure.no_soul").withStyle(ChatFormatting.GOLD)));
                            tollEffects(serverlevel, player.position(), false);
                        }
                    } else {
                        serverPlayer.connection.send(new ClientboundSetActionBarTextPacket(Component.translatable("item.irons_spellbooks.cinderous_soulcaller.failure.no_soul").withStyle(ChatFormatting.GOLD)));
                        tollEffects(serverlevel, player.position(), false);
                    }
                }
            }
        }
    }
    
    public static void tollEffects(ServerLevel serverLevel, Vec3 usePosition, boolean success) {
        serverLevel.playSound(null, usePosition.x, usePosition.y, usePosition.z, success ? SoundRegistry.SOULCALLER_TOLL_SUCCESS.get() : SoundRegistry.SOULCALLER_TOLL_FAILURE.get(), SoundSource.PLAYERS, 6.0F, 1.0F);
        MagicManager.spawnParticles(serverLevel, new BlastwaveParticleOptions(1.0F, 0.6F, 0.3F, 16.0F), usePosition.x, usePosition.y, usePosition.z, 0, 0.0F, 0.0F, 0.0F, 0.0F, false);
    }
}
