package net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.ElementalInjury;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;
import org.jetbrains.annotations.Nullable;

public class ElementalInjuryData implements IElementalInjuryData {
    private static final String BURST_COOLDOWN_KEY = "burst_cooldown_remaining";
    private static final String BURST_TRIGGER_KEY = "burst_trigger_injury";
    private static final float DEFAULT_MAX_VALUE = 1000.0f;
    
    private final CompoundTag data = new CompoundTag();
    private boolean dirtyMark;
    
    @Override
    public CompoundTag getData() {
        return this.data;
    }
    
    @Override
    public boolean isDirty() {
        return this.dirtyMark;
    }
    
    @Override
    public void setDirty(boolean dirtyMark) {
        this.dirtyMark = dirtyMark;
    }
    
    private static String getElementValueKey(ElementalInjury injury) {
        ResourceLocation key = MrqxElementalInjuries.REGISTRY.get().getKey(injury);
        if (key == null) {
            throw new IllegalArgumentException("ElementalInjury has not registered: " + injury);
        }
        return "element_value_" + key.getPath();
    }
    
    @Override
    public float getElementValue(ElementalInjury injury) {
        String key = getElementValueKey(injury);
        if (data.contains(key, CompoundTag.TAG_FLOAT)) {
            return data.getFloat(key);
        }
        return DEFAULT_MAX_VALUE;
    }
    
    @Override
    public void setElementValue(ElementalInjury injury, float value) {
        data.putFloat(getElementValueKey(injury), value);
        this.dirtyMark = true;
    }
    
    @Override
    public boolean isBurstCooldown() {
        return data.contains(BURST_COOLDOWN_KEY, CompoundTag.TAG_LONG)
            && data.getLong(BURST_COOLDOWN_KEY) > 0;
    }
    
    @Override
    public long getBurstCooldownRemaining() {
        return data.getLong(BURST_COOLDOWN_KEY);
    }
    
    @Override
    public void setBurstCooldownRemaining(long ticks) {
        data.putLong(BURST_COOLDOWN_KEY, ticks);
        this.dirtyMark = true;
    }
    
    @Override
    public void setBurstTriggerInjury(@Nullable ElementalInjury injury) {
        if (injury == null) {
            data.remove(BURST_TRIGGER_KEY);
            this.dirtyMark = true;
            return;
        }
        ResourceLocation key = MrqxElementalInjuries.REGISTRY.get().getKey(injury);
        if (key != null) {
            data.putString(BURST_TRIGGER_KEY, key.toString());
        } else {
            data.remove(BURST_TRIGGER_KEY);
        }
        this.dirtyMark = true;
    }
    
    @Override
    public @Nullable ElementalInjury getBurstTriggerInjury() {
        if (data.contains(BURST_TRIGGER_KEY, CompoundTag.TAG_STRING)) {
            String keyStr = data.getString(BURST_TRIGGER_KEY);
            IForgeRegistry<ElementalInjury> registry = MrqxElementalInjuries.REGISTRY.get();
            return registry.getValue(ResourceLocation.parse(keyStr));
        }
        return null;
    }
}
