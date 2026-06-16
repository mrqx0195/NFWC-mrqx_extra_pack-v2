package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import io.redspace.ironsspellbooks.item.InkItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;
import net.tigereye.chestcavity.registration.CCOrganScores;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.Set;

public class OrganDivinePenGula extends OrganDivinePen {
    public OrganDivinePenGula() {
        super(MrqxItems.DIVINE_PEN_GULA);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 4)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 1)
            .addScore(CCOrganScores.DIGESTION, 2);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_gula.default.1").withStyle(ChatFormatting.GRAY))
            .addCtrl(MrqxKeyWords.PEN_SLOT_TYPE)
            .addCtrl(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.divine_pen_sub_common.ctrl.1", MrqxKeyWords.createItemComponent(MrqxItems.DIVINE_PEN.get()).withStyle(ChatFormatting.GOLD));
            })))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_gula.ctrl.2", MrqxOrganTagConstants.PAPER));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    @Override
    protected void writeStep(InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance, Set<Integer> paperItemIndexes, int slotId, int[][] writeDirectionOffset, int[] totalInk, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet) {
        ItemStack slotItem = ccInstance.inventory.getItem(slotId);
        if (!slotItem.isEmpty() && slotItem.getItem() instanceof InkItem ink) {
            totalInk[0] += (ink.getRarity().getValue() + 1) * slotItem.getCount();
            slotItem.setCount(0);
        } else {
            ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(slotItem.getItem());
            if (itemKey == null || !(OrganRegistry.get().get(itemKey.toString()) instanceof BasePaperOrgan)) {
                slotItem.setCount(0);
            }
        }
        super.writeStep(inventoryTypeData, ccInstance, paperItemIndexes, slotId, writeDirectionOffset, totalInk, totalOrganData, mainOrganScoreSet);
    }
}
