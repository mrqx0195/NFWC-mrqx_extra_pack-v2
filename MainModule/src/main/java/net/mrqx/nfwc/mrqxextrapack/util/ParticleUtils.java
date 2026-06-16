package net.mrqx.nfwc.mrqxextrapack.util;

import com.github.L_Ender.cataclysm.client.particle.Options.RoarParticleOptions;
import net.minecraft.world.level.Level;

public final class ParticleUtils {
    public static void roarParticle(Level level, double x, double y, double z, int duration, int r, int g, int b, float a, float start, float inc, float end) {
        if (level.isClientSide) {
            level.addParticle(new RoarParticleOptions(duration, r, g, b, a, start, inc, end), x, y, z, 0.0F, 0.0F, 0.0F);
        }
    }
}
