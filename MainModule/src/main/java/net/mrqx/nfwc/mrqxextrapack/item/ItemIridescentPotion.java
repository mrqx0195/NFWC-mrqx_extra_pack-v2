/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.item;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.iridescence.Iridescence;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;

import javax.annotation.Nullable;
import java.util.List;

public class ItemIridescentPotion extends Item {
    public ItemIridescentPotion(Properties properties) {
        super(properties);
    }
    
    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
    
    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        int levelCharge = stack.getOrCreateTag().getInt("charge_level");
        if (!level.isClientSide) {
            Iridescence.tryBeginJourney(user, levelCharge, true);
        }
        if (user instanceof Player player) {
            player.awardStat(net.minecraft.stats.Stats.ITEM_USED.get(this));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
                player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
            }
        } else if (stack.isEmpty()) {
            return new ItemStack(Items.GLASS_BOTTLE);
        }
        user.gameEvent(net.minecraft.world.level.gameevent.GameEvent.DRINK);
        return stack;
    }
    
    @Override
    public int getUseDuration(ItemStack stack) {
        return 32;
    }
    
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player user, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, user, hand);
    }
    
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        int chargeLevel = stack.getOrCreateTag().getInt("charge_level");
        List<MobEffectInstance> effects = List.of(new MobEffectInstance(
            MrqxMobEffects.IRIDESCENT_EFFECT.get(),
            Iridescence.getFullEffectLength(chargeLevel), chargeLevel
        ));
        PotionUtils.addPotionTooltip(effects, tooltip, 1.0F);
    }
    
    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(this.getDescriptionId()).setStyle(Style.EMPTY.withColor(0xFF66FF));
    }
}
