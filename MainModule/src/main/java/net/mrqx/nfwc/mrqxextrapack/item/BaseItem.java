package net.mrqx.nfwc.mrqxextrapack.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class BaseItem extends Item {
    public BaseItem() {
        this(new Properties().rarity(Rarity.COMMON));
    }
    
    public BaseItem(Properties pProperties) {
        super(pProperties);
    }
    
    public static class SimpleModel extends BaseItem implements ISimpleModelItem {
        public SimpleModel() {
            this(new Properties().rarity(Rarity.COMMON));
        }
        
        public SimpleModel(Properties pProperties) {
            super(pProperties);
        }
    }
}
