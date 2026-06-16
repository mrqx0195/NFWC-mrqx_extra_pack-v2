package net.mrqx.nfwc.mrqxextrapack.event.handler.organ;

import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.ChestCavityInventory;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

import java.util.Optional;

@Mod.EventBusSubscriber
public final class OtherOrgansEventHandler {
    @SubscribeEvent
    public static void onLivingChangeTargetEvent(LivingChangeTargetEvent event) {
        Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(event.getNewTarget());
        chestCavityEntity.ifPresent(ccEntity -> {
            ChestCavityInventory inventory = ChestCavityUtils.getChestCavityInventory(ccEntity);
            if (inventory.hasAnyMatching(itemStack -> itemStack.is(MrqxItems.MRQX0195.get()))) {
                event.setCanceled(true);
            }
        });
    }
}
