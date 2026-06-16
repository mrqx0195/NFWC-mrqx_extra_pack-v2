package net.mrqx.nfwc.mrqxextrapack.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.RegistryObject;

public class SimpleIncompleteItem extends BaseItem {
    private final RegistryObject<? extends Item> itemRegistryObject;
    
    public SimpleIncompleteItem(RegistryObject<? extends Item> itemRegistryObject) {
        this(itemRegistryObject, new Properties().rarity(Rarity.COMMON));
    }
    
    public SimpleIncompleteItem(RegistryObject<? extends Item> itemRegistryObject, Properties pProperties) {
        super(pProperties);
        this.itemRegistryObject = itemRegistryObject;
    }
    
    public RegistryObject<? extends Item> getOutputItemRegistryObject() {
        return itemRegistryObject;
    }
    
    public static class Paper extends SimpleIncompleteItem {
        public Paper(RegistryObject<? extends Item> itemRegistryObject) {
            super(itemRegistryObject);
        }
    }
}
