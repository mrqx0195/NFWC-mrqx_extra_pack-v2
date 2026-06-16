package net.mrqx.nfwc.mrqxextrapack.util.js;

import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrganRegistrar {
    public static Map<String, Object> exportOrganData() {
        Map<String, Object> result = new LinkedHashMap<>();
        for (BaseOrgan organ : OrganRegistry.get().getAll()) {
            Map<String, Object> organData = new LinkedHashMap<>();
            organData.put("pseudoOrgan", organ.isPseudoOrgan());
            
            List<Map<String, Object>> scores = new ArrayList<>();
            for (BaseOrgan.ScoreEntry se : organ.getScores()) {
                Map<String, Object> scoreMap = new LinkedHashMap<>();
                scoreMap.put("id", se.id());
                scoreMap.put("value", se.value());
                scores.add(scoreMap);
            }
            organData.put("scores", scores);
            
            Map<String, Object> strategies = new LinkedHashMap<>();
            for (Map.Entry<String, BaseOrgan.StrategyEntry> entry : organ.getStrategies().entrySet()) {
                String eventId = entry.getKey();
                BaseOrgan.StrategyEntry strat = entry.getValue();
                Map<String, Object> stratMap = new LinkedHashMap<>();
                
                List<Map<String, Object>> defaultList = new ArrayList<>();
                for (BaseOrgan.PriorityFunc pf : strat.defaultFuncs) {
                    Map<String, Object> pfMap = new LinkedHashMap<>();
                    pfMap.put("func", pf.func());
                    pfMap.put("priority", pf.priority());
                    defaultList.add(pfMap);
                }
                stratMap.put("default", defaultList);
                
                List<Map<String, Object>> onlyList = new ArrayList<>();
                for (BaseOrgan.PriorityFunc pf : strat.onlyFuncs) {
                    Map<String, Object> pfMap = new LinkedHashMap<>();
                    pfMap.put("func", pf.func());
                    pfMap.put("priority", pf.priority());
                    onlyList.add(pfMap);
                }
                stratMap.put("only", onlyList);
                
                strategies.put(eventId, stratMap);
            }
            organData.put("strategies", strategies);
            
            result.put(organ.getItemId(), organData);
        }
        return result;
    }
}