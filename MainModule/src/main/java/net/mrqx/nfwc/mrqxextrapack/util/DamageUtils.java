package net.mrqx.nfwc.mrqxextrapack.util;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageType;

public final class DamageUtils {
    public static Holder.Reference<DamageType> getDamageTypeHolder(ServerLevel level, ResourceKey<DamageType> damageTypeResourceKey) {
        return level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(damageTypeResourceKey);
    }
}
