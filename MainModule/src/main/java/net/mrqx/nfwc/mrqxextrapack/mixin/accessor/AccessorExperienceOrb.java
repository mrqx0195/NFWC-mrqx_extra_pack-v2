package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import net.minecraft.world.entity.ExperienceOrb;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ExperienceOrb.class)
public interface AccessorExperienceOrb {
    @Accessor("count")
    int getCount();
    
    @Accessor("count")
    void setCount(int count);
}
