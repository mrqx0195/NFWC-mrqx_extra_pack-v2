package net.mrqx.nfwc.mrqxextrapack.event.handler;

import com.hollingsworth.arsnouveau.api.event.ManaRegenCalcEvent;
import com.hollingsworth.arsnouveau.api.event.MaxManaCalcEvent;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class ArsManaHandler {
    @SubscribeEvent
    public static void onMaxManaCalcEvent(MaxManaCalcEvent event) {
        Attribute attribute = AttributeRegistry.MAX_MANA.get();
        AttributeInstance instance = event.getEntity().getAttribute(attribute);
        if (instance != null) {
            double issMaxMana = instance.getValue() - attribute.getDefaultValue();
            event.setMax((int) (event.getMax() + issMaxMana));
        }
    }
    
    @SubscribeEvent
    public static void onManaRegenCalcEvent(ManaRegenCalcEvent event) {
        Attribute attribute = AttributeRegistry.MANA_REGEN.get();
        AttributeInstance instance = event.getEntity().getAttribute(attribute);
        if (instance != null) {
            double issManaRegen = instance.getValue() - attribute.getDefaultValue();
            event.setRegen(event.getRegen() + issManaRegen);
        }
    }
}
