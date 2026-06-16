package net.mrqx.nfwc.mrqxextrapack.mixin.accessor;

import com.almostreliable.morejs.features.enchantment.EnchantmentTableEventJS;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EnchantmentTableEventJS.class)
public interface AccessorEnchantmentTableEventJS {
    @Accessor(value = "menu", remap = false)
    EnchantmentMenu getMenu();
}
