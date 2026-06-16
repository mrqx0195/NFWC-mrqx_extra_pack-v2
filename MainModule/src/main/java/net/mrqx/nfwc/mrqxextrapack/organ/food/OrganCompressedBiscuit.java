package net.mrqx.nfwc.mrqxextrapack.organ.food;

import dev.latvian.mods.kubejs.item.FoodEatenEventJS;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.init.js.OrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.registration.CCOrganScores;

public class OrganCompressedBiscuit extends BaseOrgan {
    public OrganCompressedBiscuit() {
        super(MrqxItems.COMPRESSED_BISCUIT);
        this.addScore(CCOrganScores.DEFENSE, 3)
            .addScore(CCOrganScores.SPEED, -0.5)
            .addScore(MrqxOrganScores.HYDROALLERGENIC, 0.5)
            .addStrategy("food_eaten", (customData, eventObj, organ, organIndex, slotType) -> {
                FoodEatenEventJS event = (FoodEatenEventJS) eventObj;
                Player player = event.getPlayer();
                if (player != null) {
                    int count = ChestCavityUtils.getChestCavityTagItemCount(player, "kubejs:food");
                    FoodData foodData = player.getFoodData();
                    foodData.setFoodLevel((int) Math.min(foodData.getFoodLevel() + count * 0.5, 20));
                    foodData.setSaturation((float) Math.min(foodData.getSaturationLevel() + count * 0.5, foodData.getFoodLevel()));
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.compressed_biscuit.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.compressed_biscuit.alt.1", OrganTagConstants.KUBEJS_FOOD));
        
        this.texturePathPrefix = "organs/";
    }
}
