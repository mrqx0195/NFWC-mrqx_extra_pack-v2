package net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.registries.IForgeRegistry;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.ElementalInjury;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;
import org.jetbrains.annotations.Nullable;

public interface IElementalInjuryData {
    CompoundTag getData();
    
    boolean isDirty();
    
    void setDirty(boolean dirtyMark);
    
    float getElementValue(ElementalInjury injury);
    
    void setElementValue(ElementalInjury injury, float value);
    
    boolean isBurstCooldown();
    
    long getBurstCooldownRemaining();
    
    void setBurstCooldownRemaining(long ticks);
    
    void setBurstTriggerInjury(@Nullable ElementalInjury injury);
    
    @Nullable ElementalInjury getBurstTriggerInjury();
    
    default void tick(LivingEntity owner) {
        if (owner.level().isClientSide()) {
            return;
        }
        if (this.isBurstCooldown()) {
            ElementalInjury trigger = this.getBurstTriggerInjury();
            if (trigger != null) {
                trigger.onBurstTick(owner);
            }
            long remaining = this.getBurstCooldownRemaining() - 1;
            if (remaining <= 0) {
                IForgeRegistry<ElementalInjury> registry = MrqxElementalInjuries.REGISTRY.get();
                for (ElementalInjury injury : registry.getValues()) {
                    this.setElementValue(injury, ElementalInjury.getMaxElementValue(owner, injury));
                }
                this.setBurstTriggerInjury(null);
                this.setBurstCooldownRemaining(0);
            } else {
                this.setBurstCooldownRemaining(remaining);
            }
            return;
        }
        IForgeRegistry<ElementalInjury> registry = MrqxElementalInjuries.REGISTRY.get();
        for (ElementalInjury injury : registry.getValues()) {
            float current = this.getElementValue(injury);
            float max = ElementalInjury.getMaxElementValue(owner, injury);
            if (current < max) {
                float recoveryPerTick = ElementalInjury.getElementRecovery(owner, injury) / 20.0f;
                float newValue = Math.min(current + recoveryPerTick, max);
                this.setElementValue(injury, newValue);
            }
        }
    }
    
    static CompoundTag serializeNBT(IElementalInjuryData data) {
        CompoundTag tag = new CompoundTag();
        tag.put("data", data.getData());
        return tag;
    }
    
    static void deserializeNBT(CompoundTag nbt, IElementalInjuryData data) {
        data.getData().merge(nbt.getCompound("data"));
    }
}
