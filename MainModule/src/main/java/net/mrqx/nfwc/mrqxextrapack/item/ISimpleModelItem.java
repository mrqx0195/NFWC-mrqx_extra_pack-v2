package net.mrqx.nfwc.mrqxextrapack.item;

public interface ISimpleModelItem {
    default String getTexturePathPrefix() {
        return "item/";
    }
}
