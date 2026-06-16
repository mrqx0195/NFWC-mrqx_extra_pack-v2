package net.mrqx.nfwc.mrqxextrapack.tooltip;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxKeyWords;
import net.mrqx.nfwc.mrqxextrapack.item.ItemInjection;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class TooltipRegistry {
    private static final TooltipRegistry INSTANCE = new TooltipRegistry();
    private final Map<String, BaseTooltip> organTooltips = new LinkedHashMap<>();
    private final Map<String, BaseTooltip> itemTooltips = new LinkedHashMap<>();
    
    private TooltipRegistry() {
    }
    
    public static TooltipRegistry get() {
        return INSTANCE;
    }
    
    public static void registerOrganTooltips() {
        OrganRegistry.get().getAll().stream().map(BaseOrgan::getTooltip).forEach(get()::registerOrganTooltips);
    }
    
    public static void registerItemTooltips() {
        get().registerItemTooltips(ItemInjection.Tooltips.INSTANCE
            .getTooltip(Objects.requireNonNull(MrqxItems.DESIGNER_INJECTION.getId()), MrqxKeyWords.DESIGNER_TYPE_HOVER));
    }
    
    @CanIgnoreReturnValue
    public TooltipRegistry registerOrganTooltips(BaseTooltip tooltip) {
        this.organTooltips.put(tooltip.getItemId(), tooltip);
        return this;
    }
    
    @CanIgnoreReturnValue
    public TooltipRegistry registerItemTooltips(BaseTooltip tooltip) {
        this.itemTooltips.put(tooltip.getItemId(), tooltip);
        return this;
    }
    
    public Map<String, BaseTooltip> getOrganTooltips() {
        return this.organTooltips;
    }
    
    public Map<String, BaseTooltip> getItemTooltips() {
        return this.itemTooltips;
    }
}