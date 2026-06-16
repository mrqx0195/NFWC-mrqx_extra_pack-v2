package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.registries.DeferredRegister;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AttributeRegistry.class)
public interface AccessorIronAttributeRegistry {
    @Accessor(value = "ATTRIBUTES", remap = false)
    static DeferredRegister<Attribute> getAttributes() {
        return null;
    }
}
