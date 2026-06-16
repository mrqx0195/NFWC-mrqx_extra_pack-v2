package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import dev.latvian.mods.rhino.NativeObject;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.Map;
import java.util.Set;

public class OrganDivinePenRose extends OrganDivinePen {
    public OrganDivinePenRose() {
        super(MrqxItems.DIVINE_PEN_ROSE);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 3)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 0.5)
            .addScore(JsOrganScores.ROSY, 1);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_rose.default.1").withStyle(ChatFormatting.GRAY))
            .addCtrl(MrqxKeyWords.PEN_SLOT_TYPE)
            .addCtrl(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.divine_pen_sub_common.ctrl.1", MrqxKeyWords.createItemComponent(MrqxItems.DIVINE_PEN.get()).withStyle(ChatFormatting.GOLD));
            })))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_rose.ctrl.2", KeyWords.fromOrganScore(JsOrganScores.ROSY)));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    protected boolean firstOrgan = false;
    
    @Override
    protected void endWrite(ChestCavityInstance ccInstance, NativeObject customData, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, Set<Integer> paperItemIndexes, int[] totalInk) {
        Float value = totalOrganData.organScores.get(JsOrganScores.ROSY);
        if (value != null && value != 0) {
            totalInk[0] = (int) Math.max(0, totalInk[0] - Math.abs(value));
        }
        this.firstOrgan = true;
        super.endWrite(ccInstance, customData, totalOrganData, mainOrganScoreSet, paperItemIndexes, totalInk);
        this.firstOrgan = false;
    }
    
    @Override
    protected void setWritableOrganScores(BasePaperOrgan paperOrgan1, Map<ResourceLocation, Float> organScores, Map<String, Float> writableOrganScores, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, int[] totalInk) {
        super.setWritableOrganScores(paperOrgan1, organScores, writableOrganScores, mainOrganScoreSet, totalInk);
        Float rosy = organScores.get(JsOrganScores.ROSY);
        if (rosy != null && rosy != 0 && this.firstOrgan) {
            writableOrganScores.put(JsOrganScores.ROSY.toString(), rosy);
            this.firstOrgan = false;
        }
    }
}
