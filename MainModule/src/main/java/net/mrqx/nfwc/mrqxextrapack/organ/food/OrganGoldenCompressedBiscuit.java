package net.mrqx.nfwc.mrqxextrapack.organ.food;

import dev.latvian.mods.kubejs.item.FoodEatenEventJS;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.Item;
import net.mrqx.nfwc.mrqxextrapack.init.js.OrganTagConstants;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.registration.CCOrganScores;

public class OrganGoldenCompressedBiscuit extends BaseOrgan {
    public OrganGoldenCompressedBiscuit() {
        super(MrqxItems.GOLDEN_COMPRESSED_BISCUIT);
        this.addScore(CCOrganScores.DEFENSE, 5)
            .addScore(CCOrganScores.SPEED, -1)
            .addStrategy("food_eaten", (customData, eventObj, organ, organIndex, slotType) -> {
                FoodEatenEventJS event = (FoodEatenEventJS) eventObj;
                Player player = event.getPlayer();
                if (player != null) {
                    int count = ChestCavityUtils.getChestCavityTagItemCount(player, "kubejs:food") + ChestCavityUtils.getChestCavityTagItemCount(player, "kubejs:magic");
                    FoodData foodData = player.getFoodData();
                    foodData.setFoodLevel(Math.min(foodData.getFoodLevel() + count, 20));
                    foodData.setSaturation(Math.min(foodData.getSaturationLevel() + count, foodData.getFoodLevel()));
                }
            })
            .addOnlyStrategy("food_eaten", (customData, eventObj, organ, organIndex, slotType) -> {
                FoodEatenEventJS event = (FoodEatenEventJS) eventObj;
                Player player = event.getPlayer();
                if (player != null) {
                    Item item = this.getItem();
                    if (item != null && !player.getCooldowns().isOnCooldown(item)) {
                        int count = ChestCavityUtils.getChestCavityTagItemCount(player, "kubejs:food") + ChestCavityUtils.getChestCavityTagItemCount(player, "kubejs:magic");
                        player.getActiveEffectsMap().forEach((key, value) -> {
                            if (key.isBeneficial()) {
                                MobEffect effect = value.getEffect();
                                int amplifier = value.getAmplifier();
                                int duration = value.getDuration();
                                boolean visible = value.isVisible();
                                boolean ambient = value.isAmbient();
                                player.removeEffect(key);
                                player.addEffect(new MobEffectInstance(effect, duration + count * 20, amplifier, visible, ambient));
                            }
                        });
                        player.getCooldowns().addCooldown(item, 20 * 60);
                    }
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.golden_compressed_biscuit.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.golden_compressed_biscuit.alt.1", OrganTagConstants.KUBEJS_FOOD, OrganTagConstants.KUBEJS_MAGIC))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.golden_compressed_biscuit.alt.2", OrganTagConstants.KUBEJS_FOOD, OrganTagConstants.KUBEJS_MAGIC));
        
        this.texturePathPrefix = "organs/";
    }
}
