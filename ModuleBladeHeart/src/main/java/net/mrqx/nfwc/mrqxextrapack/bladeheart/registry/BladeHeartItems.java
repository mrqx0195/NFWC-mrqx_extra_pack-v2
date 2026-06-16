package net.mrqx.nfwc.mrqxextrapack.bladeheart.registry;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.MrqxBladeHeart;
import net.mrqx.nfwc.mrqxextrapack.bladeheart.item.SlashBladeFilterItem;

public final class BladeHeartItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MrqxBladeHeart.MODID);
    
    public static final RegistryObject<SlashBladeFilterItem> SLASH_BLADE_FILTER_ITEM = ITEMS.register("slashblade_filter", SlashBladeFilterItem::new);
}
