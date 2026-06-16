package net.mrqx.nfwc.mrqxextrapack.util.chestcavity;

import com.mojang.datafixers.util.Pair;
import dev.latvian.mods.kubejs.item.ItemStackJS;
import dev.latvian.mods.rhino.NativeObject;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.util.ItemUtils;
import net.mrqx.nfwc.mrqxextrapack.util.mixin.MixinSimpleContainerImpl;
import net.tigereye.chestcavity.chestcavities.ChestCavityInventory;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.ChestCavitySlotDefinition;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.SlotDefinition;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

import javax.annotation.Nullable;
import java.util.*;

public final class ChestCavityUtils {
    public static final String EXCRETION_SLOT = "excretion_slot";
    public static final ItemStack ORGAN_PURIFICATION_EXAMPLE_ORGAN = ItemStackJS.of("kubejs:heart").getItem().getDefaultInstance().setHoverName(Component.translatable("mrqx_extra_pack.recipe.organ_purification").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
    
    public static ChestCavityInventory getChestCavityInventory(ChestCavityEntity ccEntity) {
        return ccEntity.getChestCavityInstance().opened
            ? ccEntity.getChestCavityInstance().inventory
            : ccEntity.getChestCavityInstance().getChestCavityType().getDefaultChestCavity();
    }
    
    public static Pair<List<ChestCavitySlotDefinition>, List<Pair<Integer, Integer>>> getDirectionRelativeSlotAndAvailableDirections(InventoryTypeData invTypeData, int organIndex, int[][] directionSet) {
        SlotDefinition curRelativePosition = invTypeData.getSlotDefinition(organIndex).getRelativePosition();
        List<ChestCavitySlotDefinition> relativeSlots = new ArrayList<>();
        List<Pair<Integer, Integer>> relativeDirections = new ArrayList<>();
        for (int[] ints : directionSet) {
            int offsetX = ints[0];
            int offsetY = ints[1];
            ChestCavitySlotDefinition slotDefinition = invTypeData.getRelativeSlotDefinition(curRelativePosition.getX() + offsetX, curRelativePosition.getY() + offsetY);
            if (slotDefinition == null) {
                continue;
            }
            relativeSlots.add(slotDefinition);
            relativeDirections.add(new Pair<>(offsetX, offsetY));
        }
        return new Pair<>(relativeSlots, relativeDirections);
    }
    
    public static List<ChestCavitySlotDefinition> getDirectionRelativeSlots(InventoryTypeData invTypeData, int organIndex, int[][] directionSet) {
        SlotDefinition curRelativePosition = invTypeData.getSlotDefinition(organIndex).getRelativePosition();
        List<ChestCavitySlotDefinition> relativeSlots = new ArrayList<>();
        for (int[] ints : directionSet) {
            int offsetX = ints[0];
            int offsetY = ints[1];
            ChestCavitySlotDefinition slotDefinition = invTypeData.getRelativeSlotDefinition(curRelativePosition.getX() + offsetX, curRelativePosition.getY() + offsetY);
            if (slotDefinition == null) {
                continue;
            }
            relativeSlots.add(slotDefinition);
        }
        return relativeSlots;
    }
    
    public static List<Pair<Integer, Integer>> getAvailableRelativeSlotDirections(InventoryTypeData invTypeData, int organIndex, int[][] directionSet) {
        SlotDefinition curRelativePosition = invTypeData.getSlotDefinition(organIndex).getRelativePosition();
        List<Pair<Integer, Integer>> relativeDirections = new ArrayList<>();
        for (int[] ints : directionSet) {
            int offsetX = ints[0];
            int offsetY = ints[1];
            if (invTypeData.getRelativeSlotDefinition(curRelativePosition.getX() + offsetX, curRelativePosition.getY() + offsetY) == null) {
                continue;
            }
            relativeDirections.add(new Pair<>(offsetX, offsetY));
        }
        return relativeDirections;
    }
    
    public static int getChestCavityTagItemCount(Entity entity, String tag) {
        int count = 0;
        Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(entity);
        if (chestCavityEntity.isPresent()) {
            ChestCavityEntity ccEntity = chestCavityEntity.get();
            ChestCavityInventory inventory = getChestCavityInventory(ccEntity);
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                ItemStack itemStack = inventory.getItem(i);
                if (ItemUtils.hasTag(itemStack, tag)) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public static List<ItemStack> getChestCavityItemWithTag(Entity entity, String tag) {
        List<ItemStack> itemStacks = new ArrayList<>();
        Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(entity);
        if (chestCavityEntity.isPresent()) {
            ChestCavityEntity ccEntity = chestCavityEntity.get();
            ChestCavityInventory inventory = getChestCavityInventory(ccEntity);
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                ItemStack itemStack = inventory.getItem(i);
                if (ItemUtils.hasTag(itemStack, tag)) {
                    itemStacks.add(itemStack);
                }
            }
        }
        return itemStacks;
    }
    
    public static void setChestCavityOrgan(@Nullable NativeObject customData, ChestCavityInstance ccInstance,
                                           ItemStack organItem, Double organIndex, String slotType, boolean needUpdate) {
        setChestCavityOrgan(customData, ccInstance, organItem, organIndex.intValue(), slotType, needUpdate);
    }
    
    @SuppressWarnings("unchecked")
    public static void setChestCavityOrgan(@Nullable NativeObject customData, ChestCavityInstance ccInstance,
                                           ItemStack organItem, int organIndex, String slotType, boolean needUpdate) {
        ChestCavityInventory inventory = ccInstance.inventory;
        
        if (needUpdate) {
            inventory.setItem(organIndex, organItem);
        } else if (inventory instanceof MixinSimpleContainerImpl container) {
            container.mrqx_extra_pack$setItemNoUpdate(organIndex, organItem);
        }
        
        if (EXCRETION_SLOT.equals(slotType) && customData != null) {
            Object excretionObj = customData.get("excretionOrganList");
            Map<Integer, ItemStack> excretionOrganList;
            if (excretionObj instanceof Map) {
                excretionOrganList = (Map<Integer, ItemStack>) excretionObj;
            } else {
                excretionOrganList = new HashMap<>(16);
                customData.put("excretionOrganList", excretionOrganList);
            }
            excretionOrganList.put(organIndex, organItem);
        }
    }
}
