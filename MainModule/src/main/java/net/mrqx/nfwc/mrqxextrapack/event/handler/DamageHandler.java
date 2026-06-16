package net.mrqx.nfwc.mrqxextrapack.event.handler;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;

@Mod.EventBusSubscriber
public final class DamageHandler {
    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        MobEffectInstance effect = event.getEntity().getEffect(MrqxMobEffects.NETHERSEA_BRAND_ALL_DAMAGE_PROTECTION.get());
        if (effect != null) {
            event.setAmount(event.getAmount() * (1 - effect.getAmplifier() * 0.1f));
        }
    }
}
