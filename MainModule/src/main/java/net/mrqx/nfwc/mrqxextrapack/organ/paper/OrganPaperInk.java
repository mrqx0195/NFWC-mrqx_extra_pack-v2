package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.nfwc.mrqxextrapack.init.AttributeScores;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;

import java.util.Map;
import java.util.Set;

public class OrganPaperInk extends BaseOrgan implements IPenWriteStep {
    public OrganPaperInk() {
        super(MrqxItems.PAPER_INK);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 3)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 3)
            .addScore(AttributeScores.getScoreFromAttributeId("attribute.irons_spellbooks.spell_power"), 10)
            .addScore(JsOrganScores.MAGIC_CAPACITY, 2);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.paper_ink.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.paper_ink.alt.1"));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    @Override
    public void writeStep(OrganDivinePen organDivinePen, InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance,
                          Set<Integer> paperItemIndexes, int slotId, int[][] writeDirectionOffset, int[] totalInk, OrganData totalOrganData) {
        int ink = totalInk[0];
        float[] totalScore = new float[1];
        Map<ResourceLocation, Float> organScores = totalOrganData.organScores;
        organScores.forEach((organScore, value) -> totalScore[0] += Math.abs(value));
        float factor = 1 + ink / totalScore[0];
        organScores.keySet().forEach(organKey -> organScores.replace(organKey, organScores.getOrDefault(organKey, 0F) * factor));
        totalInk[0] = 0;
    }
}
