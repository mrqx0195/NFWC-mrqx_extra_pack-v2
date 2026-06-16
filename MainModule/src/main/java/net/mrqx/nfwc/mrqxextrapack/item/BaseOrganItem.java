package net.mrqx.nfwc.mrqxextrapack.item;

import net.minecraft.world.item.Rarity;

public class BaseOrganItem extends BaseItem implements ISimpleModelItem {
    public BaseOrganItem() {
        this(new Properties().rarity(Rarity.COMMON).stacksTo(1));
    }
    
    public BaseOrganItem(Properties pProperties) {
        super(pProperties);
    }
    
    public boolean dataGenUseCommonItemModel() {
        return true;
    }
}
