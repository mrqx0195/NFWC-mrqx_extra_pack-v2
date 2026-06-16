package net.mrqx.nfwc.mrqxextrapack.mixin.gateway;

import dev.shadowsoffire.gateways.entity.EndlessGatewayEntity;
import dev.shadowsoffire.gateways.entity.GatewayEntity;
import dev.shadowsoffire.gateways.gate.Gateway;
import dev.shadowsoffire.gateways.gate.Wave;
import dev.shadowsoffire.gateways.gate.WaveEntity;
import dev.shadowsoffire.gateways.gate.endless.EndlessGateway;
import dev.shadowsoffire.gateways.gate.endless.EndlessModifier;
import dev.shadowsoffire.gateways.gate.normal.NormalGateway;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorGatewayEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(EndlessGatewayEntity.class)
public abstract class MixinEndlessGatewayEntity extends GatewayEntity {
    public MixinEndlessGatewayEntity(EntityType<?> type, Level level) {
        super(type, level);
    }
    
    @Inject(method = "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/player/Player;Ldev/shadowsoffire/gateways/gate/endless/EndlessGateway;)V", at = @At("RETURN"), remap = false)
    private void onConstructed(CallbackInfo ci) {
        EndlessGatewayEntity self = (EndlessGatewayEntity) (Object) this;
        try {
            EndlessGateway eg = self.getGateway();
            if (eg == null) {
                return;
            }
            Wave baseWave = eg.baseWave();
            if (baseWave != null) {
                this.getEntityData().set(EndlessGatewayEntity.MAX_WAVE_TIME, baseWave.maxWaveTime());
                this.getEntityData().set(EndlessGatewayEntity.SETUP_TIME, baseWave.setupTime());
            }
            int baseCount = 0;
            if (baseWave != null) {
                for (WaveEntity we : baseWave.entities()) {
                    baseCount += we.getCount();
                }
            }
            int modCount = 0;
            for (EndlessModifier m : eg.modifiers()) {
                int apps = m.appMode().getApplicationCount(1);
                for (WaveEntity we : m.entities()) {
                    baseCount += we.getCount() * apps;
                }
                modCount += apps;
            }
            this.getEntityData().set(EndlessGatewayEntity.MAX_ENEMIES, baseCount);
            this.getEntityData().set(EndlessGatewayEntity.MODIFIERS, modCount);
        } catch (Exception ignored) {
        }
    }
    
    @Inject(method = "getGateway()Ldev/shadowsoffire/gateways/gate/endless/EndlessGateway;", at = @At("HEAD"), remap = false, cancellable = true)
    private void fixCCE(CallbackInfoReturnable<EndlessGateway> cir) {
        Gateway gateway = ((AccessorGatewayEntity) this).mrqx$getGate();
        if (gateway instanceof NormalGateway normalGateway) {
            cir.setReturnValue(new EndlessGateway(normalGateway.size(), normalGateway.color(),
                normalGateway.getNumWaves() > 0 ? normalGateway.getWave(0) : null,
                List.of(), List.of(),
                normalGateway.spawnAlgo(), normalGateway.rules(), normalGateway.bossSettings()));
        }
    }
    
    @Inject(method = "tick()V", at = @At(value = "INVOKE", target = "Ldev/shadowsoffire/gateways/entity/GatewayEntity;tick()V", shift = At.Shift.AFTER), cancellable = true)
    private void fixNPE(CallbackInfo ci) {
        if (this.level().isClientSide()) {
            ci.cancel();
        }
    }
    
    @Inject(method = "getMaxWaveTime()I", at = @At("RETURN"), remap = false, cancellable = true)
    private void fixMaxWaveTime(CallbackInfoReturnable<Integer> cir) {
        if (cir.getReturnValue() == -1) {
            Wave wave = this.getCurrentWave();
            cir.setReturnValue(wave == null ? 0 : wave.maxWaveTime());
        }
    }
    
    @Inject(method = "addAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void onAddAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        tag.putInt("max_wave_time", this.getEntityData().get(EndlessGatewayEntity.MAX_WAVE_TIME));
        tag.putInt("setup_time", this.getEntityData().get(EndlessGatewayEntity.SETUP_TIME));
    }
    
    @Inject(method = "readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void onReadAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("max_wave_time")) {
            this.getEntityData().set(EndlessGatewayEntity.MAX_WAVE_TIME, tag.getInt("max_wave_time"));
        }
        if (tag.contains("setup_time")) {
            this.getEntityData().set(EndlessGatewayEntity.SETUP_TIME, tag.getInt("setup_time"));
        }
    }
}
