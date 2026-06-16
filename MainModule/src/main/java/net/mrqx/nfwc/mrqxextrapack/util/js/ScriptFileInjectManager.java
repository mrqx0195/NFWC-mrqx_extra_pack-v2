package net.mrqx.nfwc.mrqxextrapack.util.js;

import dev.latvian.mods.kubejs.script.ScriptFileInfo;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.regex.Pattern;

@SuppressWarnings("unused")
public final class ScriptFileInjectManager {
    public enum InsertPosition {
        BEFORE,
        AFTER,
        END
    }
    
    public record InjectionRule(
        BiPredicate<ScriptFileInfo, String> filePredicate,
        BiPredicate<String, Integer> linePredicate,
        String[] linesToInsert,
        boolean multiple,
        InsertPosition position
    ) {
        public static InjectionRule byFileIdAndLinePattern(String targetFileId, Pattern linePattern, String... lines) {
            return new InjectionRule(
                (info, path) -> info.id.toString().equals(targetFileId),
                (lineContent, index) -> linePattern.matcher(lineContent).find(),
                lines,
                true,
                InsertPosition.AFTER
            );
        }
        
        public static InjectionRule byFileIdAndExactLine(String targetFileId, String exactLineContent, String... lines) {
            return new InjectionRule(
                (info, path) -> info.id.toString().equals(targetFileId),
                (lineContent, index) -> lineContent.trim().equals(exactLineContent),
                lines,
                true,
                InsertPosition.AFTER
            );
        }
        
        public static InjectionRule byLocationAndExactLine(String locationPrefix, String exactLineContent, String... lines) {
            return new InjectionRule(
                (info, path) -> info.location.startsWith(locationPrefix),
                (lineContent, index) -> lineContent.trim().equals(exactLineContent),
                lines,
                false,
                InsertPosition.AFTER
            );
        }
        
        public static InjectionRule byFileIdAndLinePatternBefore(String targetFileId, Pattern linePattern, String... lines) {
            return new InjectionRule(
                (info, path) -> info.id.toString().equals(targetFileId),
                (lineContent, index) -> linePattern.matcher(lineContent).find(),
                lines,
                true,
                InsertPosition.BEFORE
            );
        }
        
        public static InjectionRule byFileIdAndExactLineBefore(String targetFileId, String exactLineContent, String... lines) {
            return new InjectionRule(
                (info, path) -> info.id.toString().equals(targetFileId),
                (lineContent, index) -> lineContent.trim().equals(exactLineContent),
                lines,
                true,
                InsertPosition.BEFORE
            );
        }
        
        public static InjectionRule atEnd(String targetFileId, String... lines) {
            return new InjectionRule(
                (info, path) -> info.id.toString().equals(targetFileId),
                (lineContent, index) -> false,
                lines,
                false,
                InsertPosition.END
            );
        }
        
        public static InjectionRule atEndByLocation(String locationPrefix, String... lines) {
            return new InjectionRule(
                (info, path) -> info.location.startsWith(locationPrefix),
                (lineContent, index) -> false,
                lines,
                false,
                InsertPosition.END
            );
        }
    }
    
    public record PendingInsertion(
        int lineIndex,
        String[] linesToInsert,
        @Nullable InjectionRule injectionRule,
        InsertPosition position
    ) {
    }
    
    private static final List<InjectionRule> RULES = new ArrayList<>();
    
    public static void registerRule(InjectionRule rule) {
        RULES.add(rule);
    }
    
    public static void clearRules() {
        RULES.clear();
    }
    
    public static void checkAndRecord(ScriptFileInfo info, int lineIdx, String line, List<PendingInsertion> pending) {
        if (line.isEmpty()) {
            return;
        }
        
        for (InjectionRule rule : List.copyOf(RULES)) {
            if (!rule.filePredicate.test(info, info.location)) {
                continue;
            }
            
            if (rule.position == InsertPosition.END) {
                if (!rule.multiple) {
                    boolean alreadyAdded = pending.stream().anyMatch(p -> Objects.equals(p.injectionRule, rule));
                    if (alreadyAdded) {
                        continue;
                    }
                }
                pending.add(new PendingInsertion(-1, rule.linesToInsert, rule, InsertPosition.END));
                continue;
            }
            
            if (!rule.linePredicate.test(line, lineIdx)) {
                continue;
            }
            if (!rule.multiple) {
                boolean alreadyTriggered = pending.stream().anyMatch(p -> Objects.equals(p.injectionRule, rule));
                if (alreadyTriggered) {
                    continue;
                }
            }
            
            pending.add(new PendingInsertion(lineIdx, rule.linesToInsert, rule, rule.position));
        }
    }
}