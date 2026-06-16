package net.mrqx.nfwc.mrqxextrapack.elementalinjury;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.minecraft.Util;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.data.other.MrqxDamageTypes;
import net.mrqx.nfwc.mrqxextrapack.event.ElementalInjuryEvent;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxAttributes;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxElementalInjuries;
import net.mrqx.nfwc.mrqxextrapack.util.DamageUtils;

import javax.annotation.Nullable;

public abstract class ElementalInjury {
    public static final ResourceKey<Registry<ElementalInjury>> REGISTRY_KEY =
        ResourceKey.createRegistryKey(MrqxExtraPack.prefix("elemental_injury"));
    
    public static final float DEFAULT_MAX_VALUE = 1000;
    public static final float DEFAULT_RECOVERY = 0;
    public static final float DEFAULT_RESISTANCE = 0;
    
    public ElementalInjury() {
    }
    
    public abstract void onBurst(LivingEntity livingEntity);
    
    public void onBurstTick(LivingEntity livingEntity) {
    }
    
    public long getCooldown(LivingEntity livingEntity) {
        return 10 * 20;
    }
    
    public Component getDescription() {
        return Component.translatable(this.getDescriptionId());
    }
    
    @Nullable
    private String descriptionId;
    
    private String getOrCreateDescriptionId() {
        if (this.descriptionId == null) {
            this.descriptionId = Util.makeDescriptionId("elemental_injury", MrqxElementalInjuries.REGISTRY.get().getKey(this));
        }
        return this.descriptionId;
    }
    
    public String getDescriptionId() {
        return this.getOrCreateDescriptionId();
    }
    
    public static float getMaxElementValue(LivingEntity entity, ElementalInjury injury) {
        return (float) Math.max(getAttributeValueOrDefault(entity, MrqxAttributes.ELEMENTAL_INJURY_MAX_ATTRIBUTE_MAP.get(injury), DEFAULT_MAX_VALUE), 0);
    }
    
    public static float getElementRecovery(LivingEntity entity, ElementalInjury injury) {
        return (float) getAttributeValueOrDefault(entity, MrqxAttributes.ELEMENTAL_INJURY_RECOVERY_ATTRIBUTE_MAP.get(injury), DEFAULT_RECOVERY);
    }
    
    public static float getElementResistance(LivingEntity entity, ElementalInjury injury) {
        return (float) getAttributeValueOrDefault(entity, MrqxAttributes.ELEMENTAL_INJURY_RESISTANCE_ATTRIBUTE_MAP.get(injury), DEFAULT_RESISTANCE);
    }
    
    @CanIgnoreReturnValue
    public static float causeElementalDamage(LivingEntity target, ElementalInjury injury,
                                             float amount, @Nullable LivingEntity source) {
        return target.getCapability(ElementalInjuryDataCapabilityProvider.ELEMENTAL_INJURY_DATA)
            .map(data -> {
                if (data.isBurstCooldown()) {
                    return 0f;
                }
                
                float resistance = getElementResistance(target, injury);
                ElementalInjuryEvent.Damage event = new ElementalInjuryEvent.Damage(target, injury, amount, source);
                MinecraftForge.EVENT_BUS.post(event);
                
                if (event.isCanceled()) {
                    return 0f;
                }
                
                float actualDamage = event.getAmount() * (1 - resistance * 0.01f);
                if (actualDamage <= 0) {
                    return 0f;
                }
                
                float current = data.getElementValue(injury);
                float newValue = current - actualDamage;
                
                if (newValue <= 0) {
                    data.setElementValue(injury, 0);
                    injury.onBurst(target);
                    data.setBurstTriggerInjury(injury);
                    data.setBurstCooldownRemaining(injury.getCooldown(target));
                    return current;
                } else {
                    data.setElementValue(injury, newValue);
                    return actualDamage;
                }
            })
            .orElse(0f);
    }
    
    @CanIgnoreReturnValue
    public static boolean causeElementInjuryDamage(LivingEntity target, float amount) {
        Level level = target.level();
        if (!(level instanceof ServerLevel serverLevel)) {
            return false;
        }
        DamageSource damageSource = new DamageSource(DamageUtils.getDamageTypeHolder(serverLevel, MrqxDamageTypes.ELEMENT_INJURY_DAMAGE));
        return target.hurt(damageSource, amount);
    }
    
    private static double getAttributeValueOrDefault(LivingEntity entity, @Nullable Attribute attr, double defaultValue) {
        if (attr == null) {
            return defaultValue;
        }
        AttributeInstance instance = entity.getAttribute(attr);
        if (instance != null) {
            return instance.getValue();
        }
        return attr.getDefaultValue();
    }
}
