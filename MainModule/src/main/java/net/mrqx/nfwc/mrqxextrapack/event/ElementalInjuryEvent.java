package net.mrqx.nfwc.mrqxextrapack.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Cancelable;
import net.mrqx.nfwc.mrqxextrapack.elementalinjury.ElementalInjury;

import javax.annotation.Nullable;

public class ElementalInjuryEvent extends LivingEvent {
    private final ElementalInjury injury;
    
    public ElementalInjuryEvent(LivingEntity entity, ElementalInjury injury) {
        super(entity);
        this.injury = injury;
    }
    
    public ElementalInjury getInjury() {
        return injury;
    }
    
    @Cancelable
    public static class Damage extends ElementalInjuryEvent {
        private float amount;
        @Nullable
        private final LivingEntity source;
        
        public Damage(LivingEntity entity, ElementalInjury injury, float amount, @Nullable LivingEntity source) {
            super(entity, injury);
            this.amount = amount;
            this.source = source;
        }
        
        public void setAmount(float amount) {
            this.amount = amount;
        }
        
        public float getAmount() {
            return amount;
        }
        
        @Nullable
        public LivingEntity getSource() {
            return source;
        }
    }
}
