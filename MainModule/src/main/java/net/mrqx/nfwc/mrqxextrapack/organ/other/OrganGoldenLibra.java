package net.mrqx.nfwc.mrqxextrapack.organ.other;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.compat.kubejs.events.EvaluateChestCavityJS;
import net.tigereye.chestcavity.registration.CCOrganScores;

import java.util.Map;
import java.util.UUID;

public class OrganGoldenLibra extends BaseOrgan {
    public static final UUID GOLD_LIBRA_MODIFIER_UUID = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganGoldenLibra.class.getName()).getBytes());
    
    public OrganGoldenLibra() {
        super(MrqxItems.GOLDEN_LIBRA);
        this.addScore(CCOrganScores.DEFENSE, 1)
            .addScore(CCOrganScores.NERVES, -1)
            .addScore(CCOrganScores.SPEED, -0.5)
            .addOnlyStrategy("chest_cavity_update", (customData, eventObj, organ, organIndex, slotType) -> {
                EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                Map<ResourceLocation, Float> organScores = event.getChestCavity().getOrganScores();
                float minScore = Float.MAX_VALUE;
                double count = 0;
                for (ResourceLocation score : organScores.keySet()) {
                    float value = organScores.get(score);
                    if (value > 0) {
                        minScore = Math.min(minScore, value);
                    }
                }
                for (ResourceLocation score : organScores.keySet()) {
                    float value = organScores.get(score);
                    if (value > 0) {
                        count += value - minScore;
                    }
                }
                for (ResourceLocation score : organScores.keySet()) {
                    float value = organScores.get(score);
                    if (value > 0) {
                        organScores.put(score, minScore);
                    }
                }
                AttributeInstance attributeInstance = event.getEntity().getAttribute(Attributes.ATTACK_DAMAGE);
                if (attributeInstance != null) {
                    AttributeModifier attributeModifier = new AttributeModifier(GOLD_LIBRA_MODIFIER_UUID,
                        "mrqx GoldLibra Modifier", count, AttributeModifier.Operation.ADDITION);
                    attributeInstance.removeModifier(GOLD_LIBRA_MODIFIER_UUID);
                    attributeInstance.addPermanentModifier(attributeModifier);
                }
            })
            .addOnlyStrategy("organ_take_off", (customData, eventObj, organ, organIndex, slotType) -> {
                EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                AttributeInstance attributeInstance = event.getEntity().getAttribute(Attributes.ATTACK_DAMAGE);
                if (attributeInstance != null) {
                    attributeInstance.removeModifier(GOLD_LIBRA_MODIFIER_UUID);
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.golden_libra.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.golden_libra.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.golden_libra.alt.2"));
    }
}
