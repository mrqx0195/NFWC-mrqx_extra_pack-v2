package net.mrqx.nfwc.mrqxextrapack.event.handler.organ;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.event.OrganScoreUpdateEvent;
import net.mrqx.nfwc.mrqxextrapack.init.AttributeScores;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;

import java.util.UUID;

@Mod.EventBusSubscriber
public final class OrganScoreUpdateHandler {
    @SubscribeEvent
    public static void onOrganScoreUpdateEvent(OrganScoreUpdateEvent event) {
        ChestCavityInstance chestCavityInstance = event.getChestCavityInstance();
        LivingEntity entity = event.getEntity();
        chestCavityInstance.getOrganScores().forEach((key, value) -> {
            if (chestCavityInstance.getOldOrganScore(key) != value) {
                if (key.getNamespace().equals(MrqxExtraPack.MODID)) {
                    if (key.getPath().startsWith("attribute_organ_score.")) {
                        Attribute attribute = ForgeRegistries.ATTRIBUTES.getValue(AttributeScores.getAttributeIdFromScore(key));
                        if (attribute != null) {
                            AttributeInstance instance = entity.getAttribute(attribute);
                            if (instance != null) {
                                UUID uuidFromAttribute = AttributeScores.getUuidFromAttribute(attribute);
                                instance.removeModifier(uuidFromAttribute);
                                if (value != 0) {
                                    AttributeModifier modifier = new AttributeModifier(uuidFromAttribute,
                                        AttributeScores.getScoreFromAttribute(attribute).toString(),
                                        value * AttributeScores.getAttributeValueFromPerScore(attribute.getDescriptionId()),
                                        AttributeModifier.Operation.ADDITION);
                                    instance.addPermanentModifier(modifier);
                                }
                            }
                        }
                    }
                }
            }
        });
        
    }
}
