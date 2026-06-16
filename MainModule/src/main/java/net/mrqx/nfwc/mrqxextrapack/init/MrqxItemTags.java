package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

public final class MrqxItemTags {
    public static final TagKey<Item> PAPER = ItemTags.create(MrqxExtraPack.prefix("paper"));
    public static final TagKey<Item> PEN = ItemTags.create(MrqxExtraPack.prefix("pen"));
    public static final TagKey<Item> DIVINE_PEN = ItemTags.create(MrqxExtraPack.prefix("divine_pen"));
    public static final TagKey<Item> IRIDESCENT = ItemTags.create(MrqxExtraPack.prefix("iridescent"));
    public static final TagKey<Item> CULTURE = ItemTags.create(MrqxExtraPack.prefix("culture"));
}
