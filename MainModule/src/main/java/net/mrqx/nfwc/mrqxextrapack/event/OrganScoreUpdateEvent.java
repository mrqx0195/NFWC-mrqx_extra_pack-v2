package net.mrqx.nfwc.mrqxextrapack.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;

public class OrganScoreUpdateEvent extends LivingEvent {
    private final ChestCavityInstance chestCavityInstance;
    
    public OrganScoreUpdateEvent(LivingEntity entity, ChestCavityInstance chestCavityInstance) {
        super(entity);
        this.chestCavityInstance = chestCavityInstance;
    }
    
    public ChestCavityInstance getChestCavityInstance() {
        return chestCavityInstance;
    }
}
