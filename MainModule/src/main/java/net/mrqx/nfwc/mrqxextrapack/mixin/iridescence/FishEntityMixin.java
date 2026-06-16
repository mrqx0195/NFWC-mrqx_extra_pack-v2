package net.mrqx.nfwc.mrqxextrapack.mixin.iridescence;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
@Mixin(AbstractFish.class)
public abstract class FishEntityMixin extends WaterAnimal {
    protected FishEntityMixin(EntityType<? extends WaterAnimal> entityType, Level level) {
        super(entityType, level);
    }
    
    @ModifyArg(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/AbstractFish;moveRelative(FLnet/minecraft/world/phys/Vec3;)V"), index = 1)
    private Vec3 mrqx$invertTravel(Vec3 par2) {
        if (Iridescence.isUnderEffect(this)) {
            return par2.multiply(-1, 1, -1);
        }
        return par2;
    }
}
