package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import com.almostreliable.morejs.features.enchantment.EnchantmentTableServerEventJS;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.JsOrganScores;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorEnchantmentTableEventJS;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

public class OrganEnchantedQuillPen extends BaseOrgan {
    public OrganEnchantedQuillPen() {
        super(MrqxItems.ENCHANTED_QUILL_PEN);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 0.5)
            .addScore(JsOrganScores.MAGIC_CAPACITY, 0.5)
            .addStrategy("entity_be_hurt", (customData, eventObj, organ, organIndex, slotType) -> {
                LivingDamageEvent event = (LivingDamageEvent) eventObj;
                if (event.getSource().is(DamageTypes.FALL)) {
                    event.setAmount(event.getAmount() - 3);
                }
            })
            .addStrategy("player_enchant", (customData, eventObj, organ, organIndex, slotType) -> {
                EnchantmentTableServerEventJS event = (EnchantmentTableServerEventJS) eventObj;
                if (event instanceof AccessorEnchantmentTableEventJS accessor) {
                    for (int i = 0; i < event.getSize(); i++) {
                        accessor.getMenu().costs[i] = Math.min(1, event.get(i).getRequiredLevel() - 2);
                    }
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.enchanted_quill_pen.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.enchanted_quill_pen.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.enchanted_quill_pen.alt.2"));
        
        this.texturePathPrefix = "organs/paper/";
    }
}
