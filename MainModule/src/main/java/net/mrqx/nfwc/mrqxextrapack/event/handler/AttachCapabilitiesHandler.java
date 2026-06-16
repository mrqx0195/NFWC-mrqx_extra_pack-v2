package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornDataCapabilityProvider;

@Mod.EventBusSubscriber
public final class AttachCapabilitiesHandler {
    @SubscribeEvent
    public static void attachEntityCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof LivingEntity) {
            event.addCapability(MrqxExtraPack.prefix("seaborn"), new SeabornDataCapabilityProvider());
            event.addCapability(MrqxExtraPack.prefix("elemental_injury"), new ElementalInjuryDataCapabilityProvider());
        }
    }
}
