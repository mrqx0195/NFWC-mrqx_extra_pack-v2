package net.mrqx.nfwc.mrqxextrapack.mixin.chestcavity;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.common.extensions.IForgeItem;
import net.minecraftforge.registries.RegistryObject;
import net.tigereye.chestcavity.items.ChestOpener;
import net.tigereye.chestcavity.registration.CCEnchantments;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ChestOpener.class)
public abstract class MixinChestOpener extends Item implements IForgeItem {
    public MixinChestOpener(Properties properties) {
        super(properties);
    }
    
    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return super.canApplyAtEnchantingTable(stack, enchantment) || CCEnchantments.ENCHANTMENTS.getEntries()
            .stream().map(RegistryObject::get).anyMatch(enchantment1 -> enchantment1.equals(enchantment));
    }
    
    @Override
    public int getEnchantmentValue(ItemStack stack) {
        return 10;
    }
    
    @Override
    public boolean isEnchantable(@NotNull ItemStack stack) {
        return this.getMaxStackSize(stack) == 1;
    }
}
