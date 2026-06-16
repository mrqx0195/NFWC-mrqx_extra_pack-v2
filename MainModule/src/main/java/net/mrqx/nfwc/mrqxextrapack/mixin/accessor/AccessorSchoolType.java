package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import io.redspace.ironsspellbooks.api.spells.SchoolType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.Supplier;

@Mixin(SchoolType.class)
public interface AccessorSchoolType {
    @Accessor(value = "powerAttribute", remap = false)
    Supplier<Attribute> getPowerAttribute();
    
    @Accessor(value = "resistanceAttribute", remap = false)
    Supplier<Attribute> getResistanceAttribute();
}
