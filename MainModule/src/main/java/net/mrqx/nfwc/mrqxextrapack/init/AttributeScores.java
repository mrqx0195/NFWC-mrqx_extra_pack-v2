package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorIronAttributeRegistry;

import java.util.*;

public final class AttributeScores {
    private static boolean init = false;
    public static final Map<String, ResourceLocation> ATTRIBUTE_DESCRIPTION_TO_ID = new HashMap<>();
    public static final Map<ResourceLocation, ResourceLocation> ATTRIBUTE_SCORE_TO_ID = new HashMap<>();
    public static final Map<ResourceLocation, Float> ATTRIBUTE_VALUE_PER_SCORE = new HashMap<>();
    public static final Set<ResourceLocation> ISS_MAGIC_ATTRIBUTE_SET = new HashSet<>();
    
    public static ResourceLocation getScoreFromAttribute(Attribute attribute) {
        return MrqxExtraPack.prefix("attribute_organ_score." + attribute.getDescriptionId().replace(':', '.'));
    }
    
    public static ResourceLocation getScoreFromAttributeId(String attribute) {
        return MrqxExtraPack.prefix("attribute_organ_score." + attribute.replace(':', '.'));
    }
    
    public static float getAttributeValueFromPerScore(String attributeDescriptionId) {
        tryInit();
        return ATTRIBUTE_VALUE_PER_SCORE.getOrDefault(ATTRIBUTE_DESCRIPTION_TO_ID.get(attributeDescriptionId.replace(':', '.')), 1F);
    }
    
    public static ResourceLocation getAttributeIdFromScore(ResourceLocation score) {
        tryInit();
        return ATTRIBUTE_SCORE_TO_ID.get(score);
    }
    
    public static UUID getUuidFromAttribute(Attribute attribute) {
        return UUID.nameUUIDFromBytes(getScoreFromAttribute(attribute).toString().getBytes());
    }
    
    public static void tryInit() {
        if (!init) {
            init();
        }
    }
    
    private static void init() {
        DeferredRegister<Attribute> ironAttributes = AccessorIronAttributeRegistry.getAttributes();
        if (ironAttributes != null) {
            ironAttributes.getEntries().forEach((entry) -> {
                ResourceLocation id = entry.getId();
                if (id != null) {
                    if (id.getPath().endsWith("spell_power") || id.getPath().endsWith("resist")) {
                        ATTRIBUTE_VALUE_PER_SCORE.put(id, 0.1F);
                    } else if (id.getPath().endsWith("max_mana")) {
                        ATTRIBUTE_VALUE_PER_SCORE.put(id, 50F);
                    } else if (id.getPath().endsWith("mana_regen")) {
                        ATTRIBUTE_VALUE_PER_SCORE.put(id, 20F);
                    }
                    ISS_MAGIC_ATTRIBUTE_SET.add(getScoreFromAttribute(entry.get()));
                }
            });
        }
        ForgeRegistries.ATTRIBUTES.getEntries().forEach(entry -> {
            ATTRIBUTE_DESCRIPTION_TO_ID.put(entry.getValue().getDescriptionId().replace(':', '.'), entry.getKey().location());
            ATTRIBUTE_SCORE_TO_ID.put(getScoreFromAttribute(entry.getValue()), entry.getKey().location());
        });
        init = true;
    }
}
