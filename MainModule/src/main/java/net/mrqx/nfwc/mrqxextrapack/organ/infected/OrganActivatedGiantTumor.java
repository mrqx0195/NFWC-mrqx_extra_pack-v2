package net.mrqx.nfwc.mrqxextrapack.organ.infected;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.js.OrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.AttributeHelper;
import net.mrqx.nfwc.mrqxextrapack.util.Directions;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.ChestCavitySlotDefinition;
import net.tigereye.chestcavity.compat.kubejs.events.EvaluateChestCavityJS;
import net.tigereye.chestcavity.registration.CCOrganScores;
import net.tigereye.chestcavity.util.ChestCavityUtil;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class OrganActivatedGiantTumor extends BaseOrgan {
    public static final UUID ACTIVATED_GIANT_TUMOR_MAX_HEALTH_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganActivatedGiantTumor.class.getName() + "." + "generic.max_health").getBytes());
    
    public OrganActivatedGiantTumor() {
        super(MrqxItems.ACTIVATED_GIANT_TUMOR);
        this.addScore(CCOrganScores.HEALTH, -4)
            .addOnlyStrategy("chest_cavity_update", (customData, eventObj, organ, organIndex, slotType) -> {
                EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                ChestCavityInstance chestCavity = event.getChestCavity();
                Map<ResourceLocation, Float> organScores = chestCavity.getOrganScores();
                
                ChestCavityUtils.getChestCavityItemWithTag(event.getEntity(), "kubejs:infected").forEach(item ->
                    ChestCavityUtil.lookupOrgan(item, chestCavity.getChestCavityType())
                        .organScores.forEach((key, value) -> organScores.put(key, value + organScores.getOrDefault(key, 0F)))
                );
                organScores.put(CCOrganScores.HEALTH, Math.min(1, organScores.getOrDefault(CCOrganScores.HEALTH, 0F)));
                
                List<ChestCavitySlotDefinition> nearbySlots = ChestCavityUtils.getDirectionRelativeSlots(chestCavity.getInventoryTypeData(), organIndex.intValue(), Directions.EIGHT_DIRECTION_OFFSET);
                int count = 0;
                for (ChestCavitySlotDefinition slot : nearbySlots) {
                    ItemStack itemStack = chestCavity.inventory.getItem(slot.getId());
                    if (ChestCavityUtil.lookupOrgan(itemStack, null).isEmpty() || !itemStack.is(JsTags.Items.KUBEJS_INFECTED)) {
                        count++;
                    }
                }
                if (count != 0) {
                    AttributeHelper.addPermanentModifier(event.getEntity(), Attributes.MAX_HEALTH, ACTIVATED_GIANT_TUMOR_MAX_HEALTH_MODIFIER_UUID,
                        "mrqx ActivatedGiantTumor Modifier", Math.pow(0.5, count) - 1, AttributeModifier.Operation.MULTIPLY_TOTAL);
                }
            })
            .addOnlyStrategy("organ_take_off", (customData, eventObj, organ, organIndex, slotType) -> {
                EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                AttributeHelper.removeModifier(event.getEntity(), Attributes.MAX_HEALTH, ACTIVATED_GIANT_TUMOR_MAX_HEALTH_MODIFIER_UUID);
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.activated_giant_tumor.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.activated_giant_tumor.alt.1", OrganTagConstants.KUBEJS_INFECTED))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.activated_giant_tumor.alt.2", KeyWords.fromOrganScore(CCOrganScores.HEALTH)))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.activated_giant_tumor.alt.3", KeyWords.NEARBY_ORGAN_HOVER, OrganTagConstants.KUBEJS_INFECTED))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.activated_giant_tumor.alt.4"));
        
        this.texturePathPrefix = "organs/";
    }
}