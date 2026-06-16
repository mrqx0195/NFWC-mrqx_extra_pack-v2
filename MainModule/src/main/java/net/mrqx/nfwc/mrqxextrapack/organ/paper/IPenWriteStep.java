package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;

import java.util.Set;

public interface IPenWriteStep {
    void writeStep(OrganDivinePen organDivinePen, InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance, Set<Integer> paperItemIndexes, int slotId, int[][] writeDirectionOffset, int[] totalInk, OrganData totalOrganData);
}
