package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import com.mojang.datafixers.util.Pair;
import dev.latvian.mods.kubejs.net.NetworkEventJS;
import dev.latvian.mods.rhino.NativeObject;
import io.redspace.ironsspellbooks.item.InkItem;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxConst;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsConst;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.ChestCavitySlotDefinition;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;
import net.tigereye.chestcavity.util.ChestCavityUtil;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.*;

public class OrganDivinePen extends BaseOrgan {
    public static final int DESIGNER_CHEST_PEN_SLOT_INDEX = 42;
    public static final ResourceLocation DESIGNER_CC_INV_TYPE = MrqxExtraPack.prefix("cc_inventory_types/designer");
    
    public OrganDivinePen() {
        this(MrqxItems.DIVINE_PEN);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 5)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 1);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.default.1").withStyle(ChatFormatting.GRAY))
            .addCtrl(MrqxKeyWords.PEN_SLOT_TYPE)
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.1"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.2"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.3"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.4"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.5"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.6"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.7"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.8"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.9"))
            .addCtrl(Component.translatable("tooltips.mrqx_extra_pack.divine_pen.ctrl.10"));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    /**
     * 用于子类笔
     */
    public OrganDivinePen(RegistryObject<? extends Item> itemRegistryObject) {
        super(itemRegistryObject);
        this.addOnlyStrategy("key_active", (customData, eventObj, organ, organIndex, slotType) -> {
            NetworkEventJS event = (NetworkEventJS) eventObj;
            try {
                keyActive(slotType, event, customData);
            } catch (Exception e) {
                MrqxExtraPack.LOGGER.error("", e);
            }
        });
    }
    
    protected void keyActive(String slotType, NetworkEventJS event, NativeObject customData) {
        if (MrqxConst.PEN_SLOT.equals(slotType)) {
            ChestCavityEntity.of(event.getEntity()).ifPresent(entity -> {
                ChestCavityInstance ccInstance = entity.getChestCavityInstance();
                InventoryTypeData inventoryTypeData = ccInstance.getInventoryTypeData();
                for (ChestCavitySlotDefinition slot : inventoryTypeData.slotDefinitions) {
                    ItemStack paperItem = ccInstance.inventory.getItem(slot.getId());
                    if (JsConst.CONTAINER_SLOT.equals(slot.type)) {
                        startWrite(slot, paperItem, inventoryTypeData, ccInstance, customData);
                    }
                }
            });
        }
    }
    
    protected void startWrite(ChestCavitySlotDefinition slot, ItemStack paperItem, InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance, NativeObject customData) {
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(paperItem.getItem());
        if (key != null && OrganRegistry.get().get(key.toString()) instanceof BasePaperOrgan paperOrgan) {
            int[] totalInk = new int[1];
            Set<Integer> paperItemIndexes = new HashSet<>();
            OrganData totalOrganData = new OrganData();
            Set<ResourceLocation> mainOrganScoreSet = new HashSet<>(4);
            writeStep(inventoryTypeData, ccInstance, paperItemIndexes, slot.getId(), paperOrgan.getWriteDirectionOffset(),
                totalInk, totalOrganData, mainOrganScoreSet);
            endWrite(ccInstance, customData, totalOrganData, mainOrganScoreSet, paperItemIndexes, totalInk);
        }
    }
    
    protected void endWrite(ChestCavityInstance ccInstance, NativeObject customData, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, Set<Integer> paperItemIndexes, int[] totalInk) {
        Map<ResourceLocation, Float> organScores = totalOrganData.organScores;
        for (int index : paperItemIndexes) {
            ItemStack item = ccInstance.inventory.getItem(index);
            ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(item.getItem());
            if (itemKey != null && OrganRegistry.get().get(itemKey.toString()) instanceof BasePaperOrgan paperOrgan1) {
                Map<String, Float> writableOrganScores = new HashMap<>(4);
                setWritableOrganScores(paperOrgan1, organScores, writableOrganScores, mainOrganScoreSet, totalInk);
                float[] totalScore = new float[1];
                writableOrganScores.forEach((organScore, value) -> totalScore[0] += Math.abs(value));
                if (totalScore[0] > totalInk[0]) {
                    float factor = totalInk[0] / totalScore[0];
                    writableOrganScores.keySet().forEach(organKey -> writableOrganScores.replace(organKey, writableOrganScores.getOrDefault(organKey, 0F) * factor));
                }
                
                CompoundTag nbt = new CompoundTag();
                CompoundTag organData = new CompoundTag();
                writableOrganScores.forEach(organData::putFloat);
                nbt.put("organData", organData);
                ItemStack itemStack = paperOrgan1.writtenItem.get().getDefaultInstance();
                itemStack.setTag(nbt);
                finishWrite(ccInstance, customData, index, itemStack, writableOrganScores);
            }
        }
    }
    
    protected void finishWrite(ChestCavityInstance ccInstance, NativeObject customData, int index, ItemStack itemStack, Map<String, Float> writableOrganScores) {
        ChestCavityUtils.setChestCavityOrgan(customData, ccInstance, itemStack, index,
            ccInstance.getInventoryTypeData().getSlotType(index), true);
    }
    
    protected void setWritableOrganScores(BasePaperOrgan paperOrgan1, Map<ResourceLocation, Float> organScores, Map<String, Float> writableOrganScores, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, int[] totalInk) {
        mainOrganScoreSet.addAll(paperOrgan1.getWritableOrganScore());
        organScores.forEach((scoreLoc, value) -> {
            if (!mainOrganScoreSet.contains(scoreLoc)) {
                value *= 0.2f;
            }
            writableOrganScores.put(scoreLoc.toString(), value);
        });
    }
    
    protected void writeStep(InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance,
                             Set<Integer> paperItemIndexes, int slotId, int[][] writeDirectionOffset,
                             int[] totalInk, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet) {
        ItemStack slotItem = ccInstance.inventory.getItem(slotId);
        ResourceLocation slotItemKey = ForgeRegistries.ITEMS.getKey(slotItem.getItem());
        if (slotItemKey != null && OrganRegistry.get().get(slotItemKey.toString()) instanceof IPenWriteStep penWriteStep) {
            penWriteStep.writeStep(this, inventoryTypeData, ccInstance, paperItemIndexes, slotId, writeDirectionOffset, totalInk, totalOrganData);
        }
        paperItemIndexes.add(slotId);
        
        Pair<List<ChestCavitySlotDefinition>, List<Pair<Integer, Integer>>> pair = ChestCavityUtils.getDirectionRelativeSlotAndAvailableDirections(inventoryTypeData, slotId, writeDirectionOffset);
        List<ChestCavitySlotDefinition> slotDefinitions = pair.getFirst();
        List<Pair<Integer, Integer>> directions = pair.getSecond();
        if (slotDefinitions.isEmpty()) {
            return;
        }
        
        for (int i = 0; i < slotDefinitions.size(); i++) {
            ChestCavitySlotDefinition slotDefinition = slotDefinitions.get(i);
            if (JsConst.CONTAINER_SLOT.equals(slotDefinition.type)) {
                int slotDefinitionId = slotDefinition.getId();
                ItemStack itemStack = ccInstance.inventory.getItem(slotDefinitionId);
                if (!itemStack.isEmpty() && itemStack.getItem() instanceof InkItem ink) {
                    totalInk[0] += ink.getRarity().getValue() + 1;
                    itemStack.shrink(1);
                } else {
                    ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(itemStack.getItem());
                    if (itemKey != null && OrganRegistry.get().get(itemKey.toString()) instanceof BasePaperOrgan paperOrgan) {
                        if (paperItemIndexes.contains(slotDefinitionId)) {
                            continue;
                        }
                        writeStep(inventoryTypeData, ccInstance, paperItemIndexes, slotDefinitionId, paperOrgan.getWriteDirectionOffset(), totalInk, totalOrganData, mainOrganScoreSet);
                        continue;
                    } else {
                        OrganData organData = ChestCavityUtil.lookupOrgan(itemStack, ccInstance.getChestCavityType());
                        if (!organData.isEmpty()) {
                            totalOrganData.mergeOrganScores(organData);
                        }
                    }
                }
                
                Pair<Integer, Integer> offset = directions.get(i);
                writeStep(inventoryTypeData, ccInstance, paperItemIndexes, slotDefinitionId, new int[][]{{offset.getFirst(), offset.getSecond()}}, totalInk, totalOrganData, mainOrganScoreSet);
            }
        }
    }
}
