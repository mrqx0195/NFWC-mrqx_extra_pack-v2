package net.mrqx.nfwc.mrqxextrapack.data.tag;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.data.other.MrqxDamageTypes;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class MrqxDamageTypeTagGenerator extends TagsProvider<DamageType> {
    public MrqxDamageTypeTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, Registries.DAMAGE_TYPE, pLookupProvider, MrqxExtraPack.MODID, existingFileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(DamageTypeTags.ALWAYS_HURTS_ENDER_DRAGONS)
            .add(MrqxDamageTypes.NETHERSEA_BRAND_THORNS)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        
        tag(DamageTypeTags.BYPASSES_SHIELD)
            .add(MrqxDamageTypes.NETHERSEA_BRAND_THORNS)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        
        tag(DamageTypeTags.BYPASSES_ARMOR)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        tag(DamageTypeTags.BYPASSES_COOLDOWN)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        tag(DamageTypeTags.BYPASSES_EFFECTS)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        tag(DamageTypeTags.BYPASSES_ENCHANTMENTS)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
        tag(DamageTypeTags.BYPASSES_RESISTANCE)
            .add(MrqxDamageTypes.ELEMENT_INJURY_DAMAGE);
    }
}
