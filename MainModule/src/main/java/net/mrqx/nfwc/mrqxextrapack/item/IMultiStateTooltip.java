package net.mrqx.nfwc.mrqxextrapack.item;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.mrqx.nfwc.mrqxextrapack.tooltip.BaseTooltip;

public interface IMultiStateTooltip {
    BaseTooltip getTooltip(ResourceLocation id, Component... addition);
}
