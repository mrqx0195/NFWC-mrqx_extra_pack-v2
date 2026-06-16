package net.mrqx.nfwc.mrqxextrapack.organ.sponsor;

import io.redspace.ironsspellbooks.api.magic.SpellSelectionManager;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.AttributeScores;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorSchoolType;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.AttributeHelper;
import net.tigereye.chestcavity.compat.kubejs.events.EvaluateChestCavityJS;
import net.tigereye.chestcavity.compat.kubejs.events.OpenedEntityTickJS;
import net.tigereye.chestcavity.registration.CCOrganScores;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class OrganProfoundMagicHeart extends BaseOrgan {
    public static final UUID PROFOUND_MAGIC_HEART_CAST_TIME_REDUCTION_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganProfoundMagicHeart.class.getName() + "." + "cast_time_reduction").getBytes());
    public static final UUID PROFOUND_MAGIC_HEART_SPELL_POWER_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganProfoundMagicHeart.class.getName() + "." + "spell_power").getBytes());
    public static final UUID PROFOUND_MAGIC_HEART_MAX_MANA_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganProfoundMagicHeart.class.getName() + "." + "max_mana").getBytes());
    public static final UUID PROFOUND_MAGIC_HEART_ATTACK_DAMAGE_MODIFIER_UUID
        = UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganProfoundMagicHeart.class.getName() + "." + "generic.attack_damage").getBytes());
    
    public OrganProfoundMagicHeart() {
        super(MrqxItems.PROFOUND_MAGIC_HEART);
        this.addScore(CCOrganScores.HEALTH, 2)
            .addScore(CCOrganScores.NERVES, 2)
            .addScore(AttributeScores.getScoreFromAttributeId("attribute.irons_spellbooks.eldritch_spell_power"), 2)
            .addOnlyStrategy("entity_tick", (customData, eventObj, organ, organIndex, slotType) -> {
                OpenedEntityTickJS event = (OpenedEntityTickJS) eventObj;
                LivingEntity living = event.getEntity();
                
                AttributeHelper.addPermanentModifier(living, AttributeRegistry.CAST_TIME_REDUCTION.get(), PROFOUND_MAGIC_HEART_CAST_TIME_REDUCTION_MODIFIER_UUID,
                    "mrqx ProfoundMagicHeart Modifier", 10000, AttributeModifier.Operation.ADDITION);
                AttributeHelper.addPermanentModifier(living, AttributeRegistry.SPELL_POWER.get(), PROFOUND_MAGIC_HEART_SPELL_POWER_MODIFIER_UUID,
                    "mrqx ProfoundMagicHeart Modifier", 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL);
                AttributeHelper.addPermanentModifier(living, AttributeRegistry.MAX_MANA.get(), PROFOUND_MAGIC_HEART_MAX_MANA_MODIFIER_UUID,
                    "mrqx ProfoundMagicHeart Modifier", 0.5, AttributeModifier.Operation.MULTIPLY_TOTAL);
                
                AttributeInstance spellPowerAttr = living.getAttribute(AttributeRegistry.SPELL_POWER.get());
                if (spellPowerAttr != null) {
                    double reduction = -0.01 * (spellPowerAttr.getValue() / spellPowerAttr.getBaseValue() - 1);
                    AttributeHelper.addPermanentModifier(living, Attributes.ATTACK_DAMAGE, PROFOUND_MAGIC_HEART_ATTACK_DAMAGE_MODIFIER_UUID,
                        "mrqx ProfoundMagicHeart Modifier", reduction, AttributeModifier.Operation.MULTIPLY_TOTAL);
                }
                
                if (living instanceof Player player) {
                    SpellSelectionManager manager = new SpellSelectionManager(player);
                    if (manager.getAllSpells().stream()
                        .map(selectionOption -> selectionOption.spellData.getSpell())
                        .anyMatch(abstractSpell -> abstractSpell.equals(SpellRegistry.CLEANSE_SPELL.get()))) {
                        player.getActiveEffectsMap().forEach((key, value) -> {
                            if (!key.isBeneficial()) {
                                player.removeEffect(key);
                            }
                        });
                    }
                    
                    Map<SchoolType, Integer> schoolTypeCountMap = new HashMap<>();
                    for (SpellSelectionManager.SelectionOption spell : manager.getAllSpells()) {
                        SchoolType schoolType = spell.spellData.getSpell().getSchoolType();
                        schoolTypeCountMap.put(schoolType, schoolTypeCountMap.getOrDefault(schoolType, 0) + 1);
                    }
                    schoolTypeCountMap.forEach((schoolType, count) -> {
                        if (schoolType instanceof AccessorSchoolType accessorSchoolType) {
                            AttributeHelper.addPermanentModifier(living, accessorSchoolType.getPowerAttribute().get(), getUuidFromSchoolType(schoolType),
                                "mrqx ProfoundMagicHeart Modifier", 0.1 * count, AttributeModifier.Operation.ADDITION);
                        }
                    });
                }
            })
            .addOnlyStrategy("organ_take_off", (customData, eventObj, organ, organIndex, slotType) -> {
                EvaluateChestCavityJS event = (EvaluateChestCavityJS) eventObj;
                LivingEntity entity = event.getEntity();
                
                AttributeHelper.removeModifier(entity, AttributeRegistry.CAST_TIME_REDUCTION.get(), PROFOUND_MAGIC_HEART_CAST_TIME_REDUCTION_MODIFIER_UUID);
                AttributeHelper.removeModifier(entity, AttributeRegistry.SPELL_POWER.get(), PROFOUND_MAGIC_HEART_SPELL_POWER_MODIFIER_UUID);
                AttributeHelper.removeModifier(entity, AttributeRegistry.MAX_MANA.get(), PROFOUND_MAGIC_HEART_MAX_MANA_MODIFIER_UUID);
                AttributeHelper.removeModifier(entity, Attributes.ATTACK_DAMAGE, PROFOUND_MAGIC_HEART_ATTACK_DAMAGE_MODIFIER_UUID);
                
                for (SchoolType schoolType : SchoolRegistry.REGISTRY.get().getValues()) {
                    if (schoolType instanceof AccessorSchoolType accessorSchoolType) {
                        AttributeHelper.removeModifier(entity, accessorSchoolType.getPowerAttribute().get(),
                            getUuidFromSchoolType(schoolType));
                    }
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.profound_magic_heart.default.1").withStyle(ChatFormatting.GRAY))
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.profound_magic_heart.default.2"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.profound_magic_heart.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.profound_magic_heart.alt.2"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.profound_magic_heart.alt.3"));
        
        this.texturePathPrefix = "organs/";
    }
    
    private static UUID getUuidFromSchoolType(SchoolType schoolType) {
        return UUID.nameUUIDFromBytes((MrqxExtraPack.MODID + "." + OrganProfoundMagicHeart.class.getName() + "." + schoolType.getId().toString()).getBytes());
    }
}