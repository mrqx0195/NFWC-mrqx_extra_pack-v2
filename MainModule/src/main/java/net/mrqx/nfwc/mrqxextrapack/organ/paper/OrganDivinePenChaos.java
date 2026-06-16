package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.tigereye.chestcavity.registration.CCOrganScores;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class OrganDivinePenChaos extends OrganDivinePen {
    public OrganDivinePenChaos() {
        super(MrqxItems.DIVINE_PEN_CHAOS);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 1.4)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 1.3)
            .addScore(CCOrganScores.NERVES, 1.4);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_chaos.default.1").withStyle(ChatFormatting.GRAY))
            .addCtrl(MrqxKeyWords.PEN_SLOT_TYPE)
            .addCtrl(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.divine_pen_sub_common.ctrl.1", MrqxKeyWords.createItemComponent(MrqxItems.DIVINE_PEN.get()).withStyle(ChatFormatting.GOLD));
            })))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_chaos.ctrl.2"));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    @Override
    protected void setWritableOrganScores(BasePaperOrgan paperOrgan1, Map<ResourceLocation, Float> organScores, Map<String, Float> writableOrganScores, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, int[] totalInk) {
        super.setWritableOrganScores(paperOrgan1, organScores, writableOrganScores, mainOrganScoreSet, totalInk);
        List<String> keys = new ArrayList<>(writableOrganScores.keySet());
        List<Float> values = new ArrayList<>(writableOrganScores.values());
        Collections.shuffle(keys);
        Collections.shuffle(values);
        Map<String, Float> collect = IntStream.range(0, keys.size())
            .boxed()
            .collect(Collectors.toMap(keys::get, values::get));
        writableOrganScores.clear();
        writableOrganScores.putAll(collect);
    }
}
