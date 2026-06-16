package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import dev.shadowsoffire.gateways.entity.GatewayEntity;
import dev.shadowsoffire.gateways.gate.Gateway;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GatewayEntity.class)
public interface AccessorGatewayEntity {
    @Accessor(value = "gate", remap = false)
    Gateway mrqx$getGate();
}
