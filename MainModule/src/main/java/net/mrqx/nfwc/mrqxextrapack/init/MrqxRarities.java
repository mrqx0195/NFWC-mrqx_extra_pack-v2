package net.mrqx.nfwc.mrqxextrapack.init;

import net.minecraft.network.chat.HoverEvent;
import net.minecraft.world.item.Rarity;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

public final class MrqxRarities {
    public static final Rarity MRQX0195 = Rarity.create((MrqxExtraPack.MODID + "_" + "mrqx0195").toUpperCase(), (style) -> style
        .withColor(0x1F1E33)
        .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_ITEM, new HoverEvent.ItemStackInfo(MrqxItems.MRQX0195.get().getDefaultInstance())))
    );
    public static final Rarity DESIGNER = createRgbRarity("designer", 0xFFE404);
    public static final Rarity WE_MANY = createRgbRarity("we_many", 0x0151B6);
    
    private static Rarity createRgbRarity(String name, int rgbColor) {
        return Rarity.create((MrqxExtraPack.MODID + "_" + name).toUpperCase(), (style) -> style.withColor(rgbColor));
    }
}
