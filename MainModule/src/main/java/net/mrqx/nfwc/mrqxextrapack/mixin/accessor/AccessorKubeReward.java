package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import net.yorunina.maa.rewards.KubeReward;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KubeReward.class)
public interface AccessorKubeReward {
    @Accessor(value = "kubeId", remap = false)
    String getKubeId();
}
