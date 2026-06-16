package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import dev.latvian.mods.rhino.NativeObject;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import io.redspace.ironsspellbooks.api.spells.SpellData;
import io.redspace.ironsspellbooks.item.Scroll;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.mrqx.nfwc.mrqxextrapack.init.AttributeScores;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorSchoolType;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.js.CallableConverter;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.chestcavities.json.ccInvType.InventoryTypeData;
import net.tigereye.chestcavity.chestcavities.json.organs.OrganData;
import net.tigereye.chestcavity.registration.CCOrganScores;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

import java.util.Map;
import java.util.Set;

public class OrganDivinePenMagic extends OrganDivinePen {
    public OrganDivinePenMagic() {
        super(MrqxItems.DIVINE_PEN_MAGIC);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 4)
            .addScore(MrqxOrganScores.HYDROPHOBIA, 2)
            .addScore(AttributeScores.getScoreFromAttributeId("attribute.irons_spellbooks.spell_power"), 10)
            .addScore(JsOrganScores.MAGIC_CAPACITY, 1);
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.divine_pen_magic.default.1").withStyle(ChatFormatting.GRAY))
            .addCtrl(MrqxKeyWords.PEN_SLOT_TYPE)
            .addCtrl(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.divine_pen_sub_common.ctrl.1", MrqxKeyWords.createItemComponent(MrqxItems.DIVINE_PEN.get()).withStyle(ChatFormatting.GOLD));
            })))
            .addCtrl(CallableConverter.toCallable((args -> {
                return Component.translatable("tooltips.mrqx_extra_pack.divine_pen_magic.ctrl.2",
                    KeyWords.fromOrganScore(JsOrganScores.MAGIC_CAPACITY),
                    MrqxKeyWords.createItemComponent(ItemRegistry.SCROLL.get()).withStyle(ChatFormatting.GOLD));
            })));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    protected boolean firstOrgan = false;
    
    @Override
    protected void endWrite(ChestCavityInstance ccInstance, NativeObject customData, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, Set<Integer> paperItemIndexes, int[] totalInk) {
        this.firstOrgan = true;
        super.endWrite(ccInstance, customData, totalOrganData, mainOrganScoreSet, paperItemIndexes, totalInk);
        this.firstOrgan = false;
    }
    
    @Override
    protected void writeStep(InventoryTypeData inventoryTypeData, ChestCavityInstance ccInstance, Set<Integer> paperItemIndexes, int slotId, int[][] writeDirectionOffset, int[] totalInk, OrganData totalOrganData, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet) {
        ItemStack slotItem = ccInstance.inventory.getItem(slotId);
        if (!slotItem.isEmpty() && slotItem.getItem() instanceof Scroll) {
            SpellData spellData = ISpellContainer.getOrCreate(slotItem).getSpellAtIndex(0);
            SchoolType schoolType = spellData.getSpell().getSchoolType();
            if (schoolType instanceof AccessorSchoolType accessorSchoolType) {
                float value = spellData.getRarity().getValue() / 5F;
                ResourceLocation powerScore = AttributeScores.getScoreFromAttribute(accessorSchoolType.getPowerAttribute().get());
                totalOrganData.organScores.put(powerScore, value);
                mainOrganScoreSet.add(powerScore);
                ResourceLocation resistanceScore = AttributeScores.getScoreFromAttribute(accessorSchoolType.getResistanceAttribute().get());
                totalOrganData.organScores.put(resistanceScore, value);
                mainOrganScoreSet.add(resistanceScore);
            }
        }
        super.writeStep(inventoryTypeData, ccInstance, paperItemIndexes, slotId, writeDirectionOffset, totalInk, totalOrganData, mainOrganScoreSet);
    }
    
    @Override
    protected void setWritableOrganScores(BasePaperOrgan paperOrgan1, Map<ResourceLocation, Float> organScores, Map<String, Float> writableOrganScores, @MonotonicNonNull Set<ResourceLocation> mainOrganScoreSet, int[] totalInk) {
        super.setWritableOrganScores(paperOrgan1, organScores, writableOrganScores, mainOrganScoreSet, totalInk);
        Float magicCapacity = organScores.get(JsOrganScores.MAGIC_CAPACITY);
        if (magicCapacity != null && magicCapacity != 0) {
            writableOrganScores.put(JsOrganScores.MAGIC_CAPACITY.toString(), magicCapacity);
            if (!this.firstOrgan) {
                totalInk[0] -= Math.abs(magicCapacity.intValue());
            }
        }
        if (this.firstOrgan) {
            this.firstOrgan = false;
        }
    }
    
    @Override
    protected void finishWrite(ChestCavityInstance ccInstance, NativeObject customData, int index, ItemStack itemStack, Map<String, Float> writableOrganScores) {
        if (itemStack.is(MrqxItems.HEART_PAPER.get())) {
            final float[] f = {writableOrganScores.getOrDefault(JsOrganScores.MAGIC_CAPACITY.toString(), 0F)};
            writableOrganScores.entrySet().stream()
                .filter(entry -> AttributeScores.ISS_MAGIC_ATTRIBUTE_SET.contains(ResourceLocation.parse(entry.getKey())))
                .forEach(entry -> f[0] += entry.getValue());
            
            if (f[0] >= 15 && writableOrganScores.getOrDefault(CCOrganScores.HEALTH.toString(), 0F) < 0) {
                itemStack = MrqxItems.PROFOUND_MAGIC_HEART.get().getDefaultInstance();
                
                CompoundTag nbt = new CompoundTag();
                CompoundTag organData = new CompoundTag();
                writableOrganScores.forEach((key, value) -> organData.putFloat(key, Math.abs(value)));
                nbt.put("organData", organData);
                itemStack.setTag(nbt);
            }
        }
        super.finishWrite(ccInstance, customData, index, itemStack, writableOrganScores);
    }
}
