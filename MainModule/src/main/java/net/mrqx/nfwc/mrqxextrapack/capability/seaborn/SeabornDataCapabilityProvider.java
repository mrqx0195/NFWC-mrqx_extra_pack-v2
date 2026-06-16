package net.mrqx.nfwc.mrqxextrapack.capability.seaborn;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.Nullable;

public class SeabornDataCapabilityProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static final Capability<ISeabornData> SEABORN_DATA = CapabilityManager.get(new CapabilityToken<>() {
    });
    
    protected final LazyOptional<ISeabornData> state = LazyOptional.of(SeabornData::new);
    
    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> cap, @Nullable Direction side) {
        return SEABORN_DATA.orEmpty(cap, state);
    }
    
    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.put("temp", new CompoundTag());
        state.ifPresent(data -> tag.put("temp", ISeabornData.serializeNBT(data)));
        return tag.getCompound("temp");
    }
    
    @Override
    public void deserializeNBT(CompoundTag nbt) {
        state.ifPresent(data -> ISeabornData.deserializeNBT(nbt, data));
    }
}
