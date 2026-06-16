package net.mrqx.nfwc.mrqxextrapack.organ;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class OrganRegistry {
    private static final OrganRegistry INSTANCE = new OrganRegistry();
    private final Map<String, BaseOrgan> organs = new LinkedHashMap<>();
    
    private OrganRegistry() {
    }
    
    public static OrganRegistry get() {
        return INSTANCE;
    }
    
    public OrganRegistry register(BaseOrgan organ) {
        organs.put(organ.getItemId(), organ);
        return this;
    }
    
    public OrganRegistry registerAll(Iterable<BaseOrgan> organs) {
        organs.forEach(this::register);
        return this;
    }
    
    public BaseOrgan get(String itemId) {
        return organs.get(itemId);
    }
    
    public Collection<BaseOrgan> getAll() {
        return organs.values();
    }
    
    public boolean contains(String itemId) {
        return organs.containsKey(itemId);
    }
}