package net.mrqx.nfwc.mrqxextrapack.bladeheart.utils;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.capability.concentrationrank.ConcentrationRankCapabilityProvider;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.entity.EntitySlashEffect;
import mods.flammpfeil.slashblade.event.SlashBladeEvent;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.util.KnockBacks;
import mods.flammpfeil.slashblade.util.VectorHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;

import javax.annotation.Nullable;

public class BladeHeartAttackHelper {
    public static void addRank(LivingEntity living, long point) {
        living.getCapability(ConcentrationRankCapabilityProvider.RANK_POINT)
            .ifPresent(cr -> cr.addRankPoint(living, point));
    }
    
    public static void keepRank(LivingEntity living) {
        living.getCapability(ConcentrationRankCapabilityProvider.RANK_POINT)
            .ifPresent(cr -> cr.setLastUpdte(living.level().getGameTime()));
    }
    
    public static void doBpAttack(LivingEntity living, float yRot, int lifeTime) {
        if (!living.level().isClientSide()) {
            ItemStack blade = living.getMainHandItem();
            if (blade.getCapability(ItemSlashBlade.BLADESTATE).isPresent()) {
                SlashBladeEvent.DoSlashEvent event = new SlashBladeEvent.DoSlashEvent(blade, blade.getCapability(ItemSlashBlade.BLADESTATE).orElseThrow(NullPointerException::new), living, 0.0F, true, 0.325, KnockBacks.cancel);
                event.setYRot(yRot);
                if (!MinecraftForge.EVENT_BUS.post(event)) {
                    Vec3 pos = living.position().add(0.0F, (double) living.getEyeHeight() * (double) 0.75F, 0.0F).add(living.getLookAngle().scale(0.3F));
                    pos = pos.add(VectorHelper.getVectorForRotation(-90.0F, living.getViewYRot(0.0F)).scale(Vec3.ZERO.y)).add(VectorHelper.getVectorForRotation(0.0F, living.getViewYRot(0.0F) + 90.0F).scale(Vec3.ZERO.z)).add(living.getLookAngle().scale(Vec3.ZERO.z));
                    EntitySlashEffect jc = getVoidSlashEffect(living, pos, yRot, 2);
                    if (jc != null) {
                        jc.setLifetime(lifeTime);
                        living.getCapability(ConcentrationRankCapabilityProvider.RANK_POINT).ifPresent((rank) -> jc.setRank(rank.getRankLevel(living.level().getGameTime())));
                        living.level().addFreshEntity(jc);
                    }
                }
            }
        }
    }
    
    @Nullable
    public static EntitySlashEffect getVoidSlashEffect(LivingEntity living, Vec3 pos, float yRot, double damage) {
        ItemStack blade = living.getMainHandItem();
        SlashBladeEvent.DoSlashEvent event = new SlashBladeEvent.DoSlashEvent(blade, blade.getCapability(ItemSlashBlade.BLADESTATE).orElseThrow(NullPointerException::new),
            living, 0.0F, true, damage, KnockBacks.cancel);
        event.setYRot(yRot);
        if (!MinecraftForge.EVENT_BUS.post(event)) {
            EntitySlashEffect jc = new EntitySlashEffect(SlashBlade.RegistryEvents.SlashEffect, living.level()) {
                @Override
                public SoundEvent getSlashSound() {
                    return SoundEvents.EMPTY;
                }
                
                @Override
                protected void tryDespawn() {
                    if (this.level() instanceof ServerLevel serverLevel && this.getLifetime() < this.tickCount) {
                        serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0F, 0.625F + 0.1F * this.random.nextFloat());
                        serverLevel.sendParticles(ParticleTypes.ENCHANTED_HIT, this.getX(), this.getY(), this.getZ(), 16, 0.7, 0.7, 0.7, 0.02);
                        Entity owner = this.getOwner();
                        this.getAlreadyHits().forEach((entity) -> {
                            if (entity.isAlive()) {
                                float yRot = owner != null ? owner.getYRot() : 0.0F;
                                entity.addDeltaMovement(new Vec3(Math.sin(yRot * (float) Math.PI / 180.0F) * (double) 0.5F, 0.05, -Math.cos(yRot * (float) Math.PI / 180.0F) * (double) 0.5F));
                            }
                        });
                        this.remove(RemovalReason.DISCARDED);
                    }
                    
                }
            };
            jc.setPos(pos.x, pos.y, pos.z);
            jc.setOwner(event.getUser());
            jc.setRotationRoll(0);
            jc.setYRot(living.getYRot() - 22.5F + yRot);
            jc.setXRot(0.0F);
            int colorCode = living.getMainHandItem().getCapability(ItemSlashBlade.BLADESTATE).map(ISlashBladeState::getColorCode).orElse(16777215);
            jc.setColor(colorCode);
            jc.setMute(false);
            jc.setIsCritical(event.isCritical());
            jc.setDamage(event.getDamage());
            jc.setKnockBack(event.getKnockback());
            return jc;
        }
        return null;
    }
}
