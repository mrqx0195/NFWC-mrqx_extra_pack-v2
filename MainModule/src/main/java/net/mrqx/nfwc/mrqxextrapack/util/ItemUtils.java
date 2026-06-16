package net.mrqx.nfwc.mrqxextrapack.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

public final class ItemUtils {
    public static boolean hasTag(ItemStack itemStack, String tag) {
        return itemStack.is(ItemTags.create(ResourceLocation.parse(tag)));
    }
    
    public static boolean is(ItemStack itemStack, String id) {
        return itemStack.is(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse(id)));
    }
}
