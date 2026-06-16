package net.mrqx.nfwc.mrqxextrapack.entity.ai;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;

import java.util.EnumSet;
import java.util.Objects;

public class NervousImpairmentStunGoal extends Goal {
    private final Mob mob;
    
    public NervousImpairmentStunGoal(Mob mob) {
        this.mob = mob;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK, Flag.TARGET));
    }
    
    @Override
    public boolean canUse() {
        return this.mob.getCapability(ElementalInjuryDataCapabilityProvider.ELEMENTAL_INJURY_DATA)
            .filter(elementalInjuryData -> elementalInjuryData.isBurstCooldown()
                && Objects.equals(elementalInjuryData.getBurstTriggerInjury(), MrqxElementalInjuries.NERVOUS_IMPAIRMENT.get()))
            .isPresent();
    }
    
    @Override
    public boolean isInterruptable() {
        return false;
    }
    
    @Override
    public void tick() {
        this.mob.setTarget(null);
        this.mob.getNavigation().stop();
        super.tick();
    }
}
