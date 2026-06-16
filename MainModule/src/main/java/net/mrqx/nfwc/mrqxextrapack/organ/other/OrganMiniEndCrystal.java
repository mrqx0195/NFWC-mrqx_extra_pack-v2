package net.mrqx.nfwc.mrqxextrapack.organ.other;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.tigereye.chestcavity.compat.kubejs.events.OpenedEntityTickJS;
import net.tigereye.chestcavity.registration.CCOrganScores;

import java.util.List;

public class OrganMiniEndCrystal extends BaseOrgan {
    public OrganMiniEndCrystal() {
        super(MrqxItems.MINI_END_CRYSTAL);
        this.addScore(CCOrganScores.DEFENSE, -5)
            .addStrategy("entity_tick", (customData, eventObj, organ, organIndex, slotType) -> {
                OpenedEntityTickJS event = (OpenedEntityTickJS) eventObj;
                LivingEntity entity = event.getEntity();
                List<EndCrystal> list = entity.level().getEntitiesOfClass(EndCrystal.class, entity.getBoundingBox().inflate(32));
                entity.heal(list.size());
                if (entity instanceof Player player) {
                    player.getFoodData().eat(list.size(), 0);
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.mini_end_crystal.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.mini_end_crystal.alt.1"));
        
        this.texturePathPrefix = "organs/";
    }
}
