package net.mrqx.nfwc.mrqxextrapack.organ.infected;

import com.mojang.datafixers.util.Pair;
import dev.latvian.mods.kubejs.server.ServerScriptManager;
import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.Hashtable;
import dev.latvian.mods.rhino.NativeObject;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsTags;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.js.OrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.Directions;
import net.mrqx.nfwc.mrqxextrapack.util.ItemUtils;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.TumorUtils;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.mrqx.nfwc.mrqxextrapack.util.js.ServerScriptObjects;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.ChestCavitySlotDefinition;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;
import net.tigereye.chestcavity.compat.kubejs.events.OpenedEntityTickJS;
import net.tigereye.chestcavity.registration.CCOrganScores;
import net.tigereye.chestcavity.util.ChestCavityUtil;

import java.util.ArrayList;
import java.util.List;

public class OrganMalignantTumor extends BaseOrgan {
    public OrganMalignantTumor() {
        super(MrqxItems.MALIGNANT_TUMOR);
        this.addStrategy("entity_tick", (customData, eventObj, organ, organIndex, slotType) -> {
            OpenedEntityTickJS event = (OpenedEntityTickJS) eventObj;
            RandomSource random = event.getLevel().random;
            if (event.getEntity().tickCount % 1200 == 0
                && random.nextInt(100) <= ChestCavityUtils.getChestCavityTagItemCount(event.getEntity(), "kubejs:infected")) {
                ChestCavityInstance chestCavity = event.getChestCavity();
                List<ChestCavitySlotDefinition> directionRelativeSlotByParam = ChestCavityUtils.getDirectionRelativeSlots(chestCavity.getInventoryTypeData(), organIndex.intValue(), Directions.FOUR_DIRECTION_OFFSET);
                List<Pair<Integer, Boolean>> slotList = new ArrayList<>();
                for (ChestCavitySlotDefinition slot : directionRelativeSlotByParam) {
                    ItemStack itemStack = chestCavity.inventory.getItem(slot.getId());
                    if (!ChestCavityUtil.lookupOrgan(itemStack, null).isEmpty()) {
                        if (!itemStack.is(JsTags.Items.KUBEJS_INFECTED) && !itemStack.is(JsTags.Items.KUBEJS_LEGEND)
                            && !itemStack.is(JsTags.Items.KUBEJS_RELIC) && !itemStack.is(JsTags.Items.KUBEJS_WARP)) {
                            slotList.add(new Pair<>(slot.getId(), true));
                        } else if (ItemUtils.is(itemStack, "kubejs:unformed_tumor") || itemStack.is(MrqxItems.MALIGNANT_TUMOR.get())) {
                            slotList.add(new Pair<>(slot.getId(), false));
                        }
                    }
                }
                if (!slotList.isEmpty()) {
                    Pair<Integer, Boolean> pair = slotList.get(random.nextInt(slotList.size()));
                    int targetSlot = pair.getFirst();
                    if (pair.getSecond()) {
                        Hashtable unformedTumorFluidConfigs = ServerScriptObjects.getUnformedTumorFluidConfigs();
                        if (unformedTumorFluidConfigs != null) {
                            Context cx = ServerScriptManager.getScriptManager().context;
                            NativeObject tumorConfigModel = (NativeObject) unformedTumorFluidConfigs.get(cx, "mrqx_extra_pack:unstable_nutrients");
                            CompoundTag nbt = new CompoundTag();
                            nbt.put("potentialOrganData", TumorUtils.genPotentialOrganData(tumorConfigModel, cx));
                            CompoundTag organData = TumorUtils.genOrganData(tumorConfigModel, cx);
                            reduceHealth(organData);
                            OrganData lookupOrgan = ChestCavityUtil.lookupOrgan(chestCavity.inventory.getItem(targetSlot), chestCavity.getChestCavityType());
                            lookupOrgan.organScores.forEach((scoreLoc, scoreValue) -> {
                                String scoreLocString = scoreLoc.toString();
                                if (!organData.contains(scoreLocString, CompoundTag.TAG_FLOAT)) {
                                    organData.putFloat(scoreLocString, scoreValue);
                                } else {
                                    organData.putFloat(scoreLocString, organData.getFloat(scoreLocString) + scoreValue);
                                }
                            });
                            nbt.put("organData", organData);
                            
                            Item item = random.nextBoolean()
                                ? ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("kubejs:unformed_tumor"))
                                : MrqxItems.MALIGNANT_TUMOR.get();
                            
                            if (item != null) {
                                ItemStack itemStack = item.getDefaultInstance();
                                itemStack.setTag(nbt);
                                ChestCavityUtils.setChestCavityOrgan(customData, chestCavity, itemStack,
                                    targetSlot, chestCavity.getInventoryTypeData().getSlotType(targetSlot), true);
                            }
                        }
                    } else {
                        ItemStack itemStack = chestCavity.inventory.getItem(targetSlot);
                        CompoundTag organNbt = organ.getOrCreateTag();
                        CompoundTag organData = organNbt.getCompound("organData");
                        CompoundTag potentialOrganData = organNbt.getCompound("potentialOrganData");
                        CompoundTag targetNbt = itemStack.getOrCreateTag();
                        CompoundTag targetOrganData = targetNbt.getCompound("organData");
                        CompoundTag targetPotentialOrganData = targetNbt.getCompound("potentialOrganData");
                        if (random.nextBoolean()) {
                            if (random.nextBoolean()) {
                                randomTransferTumorOrganData(organData, random, targetOrganData);
                            } else {
                                randomTransferTumorOrganData(potentialOrganData, random, targetPotentialOrganData);
                            }
                        } else {
                            if (random.nextBoolean()) {
                                randomTransferTumorOrganData(targetOrganData, random, organData);
                            } else {
                                randomTransferTumorOrganData(targetPotentialOrganData, random, potentialOrganData);
                            }
                        }
                    }
                }
            }
        });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.alt.1", OrganTagConstants.KUBEJS_INFECTED))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.alt.2", KeyWords.DIRECTLY_NEARBY_ORGAN_HOVER))
            .addAlt(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.alt.3",
                    OrganTagConstants.KUBEJS_INFECTED, OrganTagConstants.KUBEJS_LEGEND,
                    OrganTagConstants.KUBEJS_RELIC, OrganTagConstants.KUBEJS_WARP,
                    MrqxKeyWords.createItemComponent(ResourceLocation.parse("kubejs:unformed_tumor")).withStyle(ChatFormatting.GOLD),
                    MrqxKeyWords.createItemComponent(MrqxItems.MALIGNANT_TUMOR.get()).withStyle(ChatFormatting.GOLD)
                );
            })))
            .addAlt(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.alt.4",
                    MrqxKeyWords.createItemComponent(ResourceLocation.parse("kubejs:unformed_tumor")).withStyle(ChatFormatting.GOLD),
                    MrqxKeyWords.createItemComponent(MrqxItems.MALIGNANT_TUMOR.get()).withStyle(ChatFormatting.GOLD)
                );
            })))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.malignant_tumor.alt.5", KeyWords.fromOrganScore(CCOrganScores.HEALTH)));
        
        this.texturePathPrefix = "organs/";
    }
    
    private static void randomTransferTumorOrganData(CompoundTag organData, RandomSource random, CompoundTag targetOrganData) {
        List<String> list = organData.getAllKeys().stream().toList();
        if (!list.isEmpty()) {
            String key = list.get(random.nextInt(list.size()));
            targetOrganData.putFloat(key, organData.getFloat(key));
            reduceHealth(targetOrganData);
        }
    }
    
    private static void reduceHealth(CompoundTag targetOrganData) {
        targetOrganData.putFloat(CCOrganScores.HEALTH.toString(), Math.max(-2, targetOrganData.getFloat(CCOrganScores.HEALTH.toString()) - 2));
    }
}
