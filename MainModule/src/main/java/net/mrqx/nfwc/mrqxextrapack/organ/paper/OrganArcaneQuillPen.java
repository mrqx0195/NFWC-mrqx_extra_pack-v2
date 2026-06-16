package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import com.squoshi.irons_spells_js.events.EntitySpellCastEventJS;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.item.InkItem;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

public class OrganArcaneQuillPen extends BaseOrgan {
    public OrganArcaneQuillPen() {
        super(MrqxItems.ARCANE_QUILL_PEN);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 0.5)
            .addScore(JsOrganScores.MAGIC_CAPACITY, 0.5)
            .addOnlyStrategy("iss_entity_spell_cast", (customData, eventObj, organ, organIndex, slotType) -> {
                EntitySpellCastEventJS event = (EntitySpellCastEventJS) eventObj;
                if (event.getEntity() instanceof LivingEntity entity) {
                    ItemStack mainHandItem = entity.getMainHandItem();
                    ItemStack offHandItem = entity.getOffhandItem();
                    Level level = entity.level();
                    if (offHandItem.is(Items.PAPER) && level.random.nextDouble() < 0.1) {
                        offHandItem.shrink(1);
                        ItemStack itemStack = ItemRegistry.SCROLL.get().getDefaultInstance();
                        
                        AbstractSpell spell = event.getSpell();
                        int spellLevel = 1;
                        if (mainHandItem.getItem() instanceof InkItem ink) {
                            spellLevel = spell.getMinLevelForRarity(ink.getRarity());
                        }
                        ISpellContainer.createScrollContainer(spell, spellLevel, itemStack);
                        ItemEntity itemEntity = new ItemEntity(level, entity.getX(), entity.getY(), entity.getZ(), itemStack, 0, 0, 0);
                        level.addFreshEntity(itemEntity);
                    }
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.arcane_quill_pen.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.arcane_quill_pen.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.arcane_quill_pen.alt.2"));
        
        this.texturePathPrefix = "organs/paper/";
    }
}
