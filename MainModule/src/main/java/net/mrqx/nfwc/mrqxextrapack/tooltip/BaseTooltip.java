package net.mrqx.nfwc.mrqxextrapack.tooltip;

import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("NoTranslation")
public class BaseTooltip {
    protected final String itemId;
    protected final List<Object> defaultTooltips = new ArrayList<>();
    protected final List<Object> ctrlTooltips = new ArrayList<>();
    protected final List<Object> shiftTooltips = new ArrayList<>();
    protected final List<Object> altTooltips = new ArrayList<>();
    protected Component shiftDescription;
    protected Component shiftHoldingDescription;
    protected Component ctrlDescription;
    protected Component ctrlHoldingDescription;
    protected Component altDescription;
    protected Component altHoldingDescription;
    
    public BaseTooltip(String itemId) {
        this.itemId = itemId;
        this.shiftDescription = Component.translatable("tooltips.kubejs.multi_state.shift.1");
        this.shiftHoldingDescription = Component.translatable("tooltips.kubejs.multi_state.shift_holding.1");
        this.ctrlDescription = Component.translatable("tooltips.kubejs.multi_state.ctrl.1");
        this.ctrlHoldingDescription = Component.translatable("tooltips.kubejs.multi_state.ctrl_holding.1");
        this.altDescription = Component.translatable("tooltips.kubejs.multi_state.alt.1");
        this.altHoldingDescription = Component.translatable("tooltips.kubejs.multi_state.alt_holding.1");
    }
    
    public BaseTooltip addDefault(Object entry) {
        defaultTooltips.add(entry);
        return this;
    }
    
    public BaseTooltip addCtrl(Object entry) {
        ctrlTooltips.add(entry);
        return this;
    }
    
    public BaseTooltip addShift(Object entry) {
        shiftTooltips.add(entry);
        return this;
    }
    
    public BaseTooltip addAlt(Object entry) {
        altTooltips.add(entry);
        return this;
    }
    
    public BaseTooltip setShiftDescription(Component desc) {
        this.shiftDescription = desc;
        return this;
    }
    
    public BaseTooltip setShiftHoldingDescription(Component desc) {
        this.shiftHoldingDescription = desc;
        return this;
    }
    
    public BaseTooltip setCtrlDescription(Component desc) {
        this.ctrlDescription = desc;
        return this;
    }
    
    public BaseTooltip setCtrlHoldingDescription(Component desc) {
        this.ctrlHoldingDescription = desc;
        return this;
    }
    
    public BaseTooltip setAltDescription(Component desc) {
        this.altDescription = desc;
        return this;
    }
    
    public BaseTooltip setAltHoldingDescription(Component desc) {
        this.altHoldingDescription = desc;
        return this;
    }
    
    public String getItemId() {
        return itemId;
    }
    
    public List<Object> getDefaultTooltips() {
        return defaultTooltips;
    }
    
    public List<Object> getCtrlTooltips() {
        return ctrlTooltips;
    }
    
    public List<Object> getShiftTooltips() {
        return shiftTooltips;
    }
    
    public List<Object> getAltTooltips() {
        return altTooltips;
    }
    
    public Component getShiftDescription() {
        return shiftDescription;
    }
    
    public Component getShiftHoldingDescription() {
        return shiftHoldingDescription;
    }
    
    public Component getCtrlDescription() {
        return ctrlDescription;
    }
    
    public Component getCtrlHoldingDescription() {
        return ctrlHoldingDescription;
    }
    
    public Component getAltDescription() {
        return altDescription;
    }
    
    public Component getAltHoldingDescription() {
        return altHoldingDescription;
    }
}