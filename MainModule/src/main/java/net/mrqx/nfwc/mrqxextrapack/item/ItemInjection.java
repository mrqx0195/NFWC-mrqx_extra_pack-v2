package net.mrqx.nfwc.mrqxextrapack.item;

import net.liopyu.animationjs.events.IAnimationTrigger;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.mrqx.nfwc.mrqxextrapack.init.js.KeyWords;
import net.mrqx.nfwc.mrqxextrapack.tooltip.BaseTooltip;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

public class ItemInjection extends BaseItem.SimpleModel {
    public final ResourceLocation chestCavityType;
    
    public ItemInjection(ResourceLocation chestCavityType, Properties pProperties) {
        super(pProperties);
        this.chestCavityType = chestCavityType;
    }
    
    @Override
    public String getTexturePathPrefix() {
        return "item/injections/";
    }
    
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!level.isClientSide) {
            ItemStack itemstack = player.getItemInHand(usedHand);
            if (player instanceof IAnimationTrigger trigger) {
                trigger.animatorJS$triggerAnimation("kubejs:inject_animation", 3250, "linear",
                    true, true);
            }
            player.startUsingItem(usedHand);
            return InteractionResultHolder.consume(itemstack);
        }
        return super.use(level, player, usedHand);
    }
    
    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
        super.releaseUsing(stack, level, livingEntity, timeCharged);
        if (!level.isClientSide) {
            if (livingEntity instanceof IAnimationTrigger trigger) {
                trigger.animatorJS$stopAnimation("kubejs:inject_animation");
            }
        }
    }
    
    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (!level.isClientSide) {
            if (livingEntity instanceof IAnimationTrigger trigger) {
                trigger.animatorJS$stopAnimation("kubejs:inject_animation");
            }
            ChestCavityEntity.of(livingEntity).ifPresent(chestCavityEntity ->
                chestCavityEntity.getChestCavityInstance().setInventoryType(chestCavityType));
        }
        if (livingEntity instanceof Player player && player.getAbilities().instabuild) {
            return stack;
        }
        return ItemStack.EMPTY;
    }
    
    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.NONE;
    }
    
    @Override
    public int getUseDuration(ItemStack stack) {
        return 65;
    }
    
    public static class Tooltips implements IMultiStateTooltip {
        public static final Tooltips INSTANCE = new Tooltips();
        
        @Override
        public BaseTooltip getTooltip(ResourceLocation id, Component... addition) {
            String s = "tooltips." + id.toLanguageKey();
            return new BaseTooltip(id.toString())
                .setShiftDescription(KeyWords.TOOL_SHIFT)
                .setShiftHoldingDescription(KeyWords.TOOL_SHIFT_HOLDING)
                .addDefault(Component.translatable(s + ".default.1").withStyle(ChatFormatting.GRAY))
                .addShift(Component.translatable(s + ".shift.1", KeyWords.CHESTCAVITY_TYPE_HOVER, addition[0]));
        }
    }
}
