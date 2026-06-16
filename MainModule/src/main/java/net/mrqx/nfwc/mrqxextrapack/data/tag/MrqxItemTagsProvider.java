package net.mrqx.nfwc.mrqxextrapack.data.tag;

import dev.latvian.mods.kubejs.item.ItemStackJS;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxItemTags;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.registration.CCItems;
import net.tigereye.chestcavity.registration.CCTags;

import java.util.concurrent.CompletableFuture;

public class MrqxItemTagsProvider extends ItemTagsProvider {
    public MrqxItemTagsProvider(PackOutput pGenerator, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                CompletableFuture<TagLookup<Block>> provider, ExistingFileHelper existingFileHelper) {
        super(pGenerator, lookupProvider, provider, MrqxExtraPack.MODID, existingFileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        baseOrganTags();
        qolTags();
        
        tag(JsTags.Items.KUBEJS_INFECTED)
            .add(MrqxItems.MALIGNANT_TUMOR.get())
            .add(MrqxItems.ACTIVATED_GIANT_TUMOR.get())
        ;
        tag(JsTags.Items.KUBEJS_FOOD)
            .add(MrqxItems.COMPRESSED_BISCUIT.get())
            .add(MrqxItems.GOLDEN_COMPRESSED_BISCUIT.get())
        ;
        tag(JsTags.Items.KUBEJS_LEGEND)
            .add(MrqxItems.MRQX0195.get())
            .add(MrqxItems.DIVINE_PEN.get())
            .add(MrqxItems.DIVINE_PEN_ROSE.get())
            .add(MrqxItems.DIVINE_PEN_MAGIC.get())
            .add(MrqxItems.DIVINE_PEN_GULA.get())
            .add(MrqxItems.DIVINE_PEN_CHAOS.get())
        ;
        tag(JsTags.Items.KUBEJS_RELIC)
            .add(MrqxItems.MRQX0195.get())
        ;
        tag(JsTags.Items.KUBEJS_EVOLUTION)
            .add(MrqxItems.APPENDIX_PAPER.get()).add(MrqxItems.HEART_PAPER.get()).add(MrqxItems.INTESTINE_PAPER.get()).add(MrqxItems.KIDNEY_PAPER.get()).add(MrqxItems.LIVER_PAPER.get()).add(MrqxItems.LUNG_PAPER.get()).add(MrqxItems.MUSCLE_PAPER.get()).add(MrqxItems.RIB_PAPER.get()).add(MrqxItems.SPINE_PAPER.get()).add(MrqxItems.SPLEEN_PAPER.get()).add(MrqxItems.STOMACH_PAPER.get())
            .add(MrqxItems.QUILL_PEN.get())
        ;
        tag(JsTags.Items.KUBEJS_MAGIC)
            .add(MrqxItems.ENCHANTED_QUILL_PEN.get())
            .add(MrqxItems.ARCANE_QUILL_PEN.get())
            .add(MrqxItems.PAPER_INK.get())
        ;
        
        tag(MrqxItemTags.PAPER)
            .add(MrqxItems.APPENDIX_PAPER.get()).add(MrqxItems.HEART_PAPER.get()).add(MrqxItems.INTESTINE_PAPER.get()).add(MrqxItems.KIDNEY_PAPER.get()).add(MrqxItems.LIVER_PAPER.get()).add(MrqxItems.LUNG_PAPER.get()).add(MrqxItems.MUSCLE_PAPER.get()).add(MrqxItems.RIB_PAPER.get()).add(MrqxItems.SPINE_PAPER.get()).add(MrqxItems.SPLEEN_PAPER.get()).add(MrqxItems.STOMACH_PAPER.get())
            .add(MrqxItems.APPENDIX_PAPER_WRITTEN.get()).add(MrqxItems.HEART_PAPER_WRITTEN.get()).add(MrqxItems.INTESTINE_PAPER_WRITTEN.get()).add(MrqxItems.KIDNEY_PAPER_WRITTEN.get()).add(MrqxItems.LIVER_PAPER_WRITTEN.get()).add(MrqxItems.LUNG_PAPER_WRITTEN.get()).add(MrqxItems.MUSCLE_PAPER_WRITTEN.get()).add(MrqxItems.RIB_PAPER_WRITTEN.get()).add(MrqxItems.SPINE_PAPER_WRITTEN.get()).add(MrqxItems.SPLEEN_PAPER_WRITTEN.get()).add(MrqxItems.STOMACH_PAPER_WRITTEN.get())
            .add(MrqxItems.PAPER_INK.get())
        ;
        tag(MrqxItemTags.PEN)
            .add(MrqxItems.QUILL_PEN.get())
            .add(MrqxItems.ENCHANTED_QUILL_PEN.get())
            .add(MrqxItems.ARCANE_QUILL_PEN.get())
            .add(MrqxItems.DIVINE_PEN.get())
            .add(MrqxItems.DIVINE_PEN_ROSE.get())
            .add(MrqxItems.DIVINE_PEN_MAGIC.get())
            .add(MrqxItems.DIVINE_PEN_GULA.get())
            .add(MrqxItems.DIVINE_PEN_CHAOS.get())
        ;
        tag(MrqxItemTags.DIVINE_PEN)
            .add(MrqxItems.DIVINE_PEN.get())
            .add(MrqxItems.DIVINE_PEN_ROSE.get())
            .add(MrqxItems.DIVINE_PEN_MAGIC.get())
            .add(MrqxItems.DIVINE_PEN_GULA.get())
            .add(MrqxItems.DIVINE_PEN_CHAOS.get())
        ;
        tag(MrqxItemTags.CULTURE)
            .add(ItemStackJS.of("kubejs:simple_culture_medium").getItem())
            .add(ItemStackJS.of("kubejs:culture_medium").getItem())
            .add(ItemStackJS.of("kubejs:mutation_culture_medium").getItem())
            .add(ItemStackJS.of("kubejs:mixed_culture_medium").getItem())
            .add(ItemStackJS.of("kubejs:proliferation_culture_medium").getItem())
        ;
    }
    
    public void qolTags() {
        tag(CCTags.CHEST_OPENER)
            .add(CCItems.CHEST_OPENER.get())
        ;
    }
    
    private void baseOrganTags() {
        tag(JsTags.Items.KUBEJS_APPENDIX)
            .add(MrqxItems.APPENDIX_PAPER.get()).add(MrqxItems.APPENDIX_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_HEART)
            .add(MrqxItems.HEART_PAPER.get()).add(MrqxItems.HEART_PAPER_WRITTEN.get())
            .add(MrqxItems.PROFOUND_MAGIC_HEART.get())
        ;
        tag(JsTags.Items.KUBEJS_INTESTINE)
            .add(MrqxItems.INTESTINE_PAPER.get()).add(MrqxItems.INTESTINE_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_KIDNEY)
            .add(MrqxItems.KIDNEY_PAPER.get()).add(MrqxItems.KIDNEY_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_LIVER)
            .add(MrqxItems.LIVER_PAPER.get()).add(MrqxItems.LIVER_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_LUNG)
            .add(MrqxItems.LUNG_PAPER.get()).add(MrqxItems.LUNG_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_MUSCLE)
            .add(MrqxItems.MUSCLE_PAPER.get()).add(MrqxItems.MUSCLE_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_BONE)
            .add(MrqxItems.RIB_PAPER.get()).add(MrqxItems.RIB_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_SPINE)
            .add(MrqxItems.SPINE_PAPER.get()).add(MrqxItems.SPINE_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_SPLEEN)
            .add(MrqxItems.SPLEEN_PAPER.get()).add(MrqxItems.SPLEEN_PAPER_WRITTEN.get())
        ;
        tag(JsTags.Items.KUBEJS_STOMACH)
            .add(MrqxItems.STOMACH_PAPER.get()).add(MrqxItems.STOMACH_PAPER_WRITTEN.get())
        ;
    }
}
