package net.mrqx.nfwc.mrqxextrapack.event.js.handler;

import com.whisent.kubeloader.event.kjs.ItemEntityEventJS;
import com.whisent.kubeloader.event.kjs.ItemEntityHurtEventJS;
import dev.latvian.mods.kubejs.event.EventExit;
import dev.latvian.mods.kubejs.event.EventJS;
import dev.latvian.mods.kubejs.fluid.FluidStackJS;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import javax.annotation.Nullable;

public final class ItemEntityEventHandler {
    public static final String DIVINE_PEN_ROSE_CONVERT_KEY = "mrqx_extra_pack.divinePenRoseConvertCounter";
    
    @Nullable
    public static Object onItemEntityTick(EventJS e) {
        ItemEntityEventJS event = (ItemEntityEventJS) e;
        ItemEntity itemEntity = event.itemEntity;
        if (itemEntity.getItem().is(MrqxItems.DIVINE_PEN.get())) {
            if (itemEntity.getFeetBlockState().getFluidState().is(FluidStackJS.of("kubejs:molten_rose_quartz").getFluid())) {
                itemEntity.setUnlimitedLifetime();
                CompoundTag persistentData = itemEntity.getPersistentData();
                persistentData.putLong(DIVINE_PEN_ROSE_CONVERT_KEY, persistentData.getLong(DIVINE_PEN_ROSE_CONVERT_KEY) + 1);
                if (persistentData.getLong(DIVINE_PEN_ROSE_CONVERT_KEY) > 600) {
                    itemEntity.setItem(MrqxItems.DIVINE_PEN_ROSE.get().getDefaultInstance());
                    persistentData.remove(DIVINE_PEN_ROSE_CONVERT_KEY);
                }
            }
        }
        return null;
    }
    
    @Nullable
    public static Object onItemEntityHurt(EventJS e) throws EventExit {
        ItemEntityHurtEventJS event = (ItemEntityHurtEventJS) e;
        ItemEntity itemEntity = event.itemEntity;
        if (itemEntity.getItem().is(MrqxItems.DIVINE_PEN.get())) {
            if (event.damageSource.is(DamageTypes.EXPLOSION)) {
                itemEntity.setUnlimitedLifetime();
                itemEntity.setItem(MrqxItems.DIVINE_PEN_CHAOS.get().getDefaultInstance());
                event.cancel();
            }
        } else if (itemEntity.getItem().is(MrqxItems.DIVINE_PEN_CHAOS.get())) {
            event.cancel();
        }
        return null;
    }
}
