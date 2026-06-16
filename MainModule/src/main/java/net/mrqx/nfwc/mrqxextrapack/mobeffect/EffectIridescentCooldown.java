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

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class EffectIridescentCooldown extends MobEffect {
    public EffectIridescentCooldown(MobEffectCategory category, int color) {
        super(category, color);
    }
    
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return amplifier != 0 && duration < 2;
    }
}
