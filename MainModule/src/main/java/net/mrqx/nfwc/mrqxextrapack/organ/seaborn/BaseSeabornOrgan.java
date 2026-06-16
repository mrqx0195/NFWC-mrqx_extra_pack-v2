package net.mrqx.nfwc.mrqxextrapack.organ.seaborn;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;

public class BaseSeabornOrgan extends BaseOrgan {
    public BaseSeabornOrgan(RegistryObject<? extends Item> itemRegistryObject) {
        super(itemRegistryObject);
        
        this.texturePathPrefix = "organs/seaborn/";
    }
}
