package net.mrqx.nfwc.mrqxextrapack.mixin.kubejs;

import com.llamalad7.mixinextras.sugar.Local;
import dev.latvian.mods.kubejs.script.ScriptFileInfo;
import dev.latvian.mods.kubejs.script.ScriptSource;
import net.mrqx.nfwc.mrqxextrapack.util.js.ScriptFileInjectManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@SuppressWarnings({"DataFlowIssue"})
@Mixin(ScriptFileInfo.class)
public abstract class MixinScriptFileInfo {
    
    @Unique
    private static final ThreadLocal<List<ScriptFileInjectManager.PendingInsertion>> MRQX_EXTRA_PACK$PENDING_INSERTIONS =
        ThreadLocal.withInitial(ArrayList::new);
    
    @Inject(
        method = "preload(Ldev/latvian/mods/kubejs/script/ScriptSource;)V",
        at = @At(
            value = "INVOKE",
            target = "Ljava/lang/String;startsWith(Ljava/lang/String;)Z",
            remap = false,
            ordinal = 0
        ),
        remap = false
    )
    private void onProcessLine(ScriptSource source, CallbackInfo ci,
                               @Local(name = "i") int i, @Local(name = "tline") String tline) {
        ScriptFileInjectManager.checkAndRecord((ScriptFileInfo) (Object) this, i, tline, MRQX_EXTRA_PACK$PENDING_INSERTIONS.get());
    }
    
    @Inject(
        method = "preload(Ldev/latvian/mods/kubejs/script/ScriptSource;)V",
        at = @At("TAIL"),
        remap = false
    )
    private void applyInjections(CallbackInfo ci) {
        List<ScriptFileInjectManager.PendingInsertion> insertions = MRQX_EXTRA_PACK$PENDING_INSERTIONS.get();
        try {
            if (insertions.isEmpty()) {
                return;
            }
            
            ScriptFileInfo self = (ScriptFileInfo) (Object) this;
            String[] lines = self.lines;
            
            List<ScriptFileInjectManager.PendingInsertion> endInsertions = new ArrayList<>();
            List<ScriptFileInjectManager.PendingInsertion> lineBased = new ArrayList<>();
            
            for (ScriptFileInjectManager.PendingInsertion ins : insertions) {
                if (ins.position() == ScriptFileInjectManager.InsertPosition.END) {
                    endInsertions.add(ins);
                } else {
                    lineBased.add(ins);
                }
            }
            
            if (!lineBased.isEmpty()) {
                lineBased.sort(Comparator.comparingInt(ScriptFileInjectManager.PendingInsertion::lineIndex).reversed());
                
                for (ScriptFileInjectManager.PendingInsertion ins : lineBased) {
                    int insertAt = ins.position() == ScriptFileInjectManager.InsertPosition.BEFORE
                        ? ins.lineIndex()
                        : ins.lineIndex() + 1;
                    lines = mrqx_Extra_Pack$insertLinesAt(lines, insertAt, ins.linesToInsert());
                }
            }
            
            for (ScriptFileInjectManager.PendingInsertion ins : endInsertions) {
                lines = mrqx_Extra_Pack$appendLines(lines, ins.linesToInsert());
            }
            
            self.lines = lines;
        } finally {
            MRQX_EXTRA_PACK$PENDING_INSERTIONS.remove();
        }
    }
    
    @Unique
    private String[] mrqx_Extra_Pack$insertLinesAt(String[] original, int position, String[] toInsert) {
        int newLength = original.length + toInsert.length;
        String[] result = new String[newLength];
        
        System.arraycopy(original, 0, result, 0, position);
        System.arraycopy(toInsert, 0, result, position, toInsert.length);
        System.arraycopy(original, position, result, position + toInsert.length, original.length - position);
        
        return result;
    }
    
    @Unique
    private String[] mrqx_Extra_Pack$appendLines(String[] original, String[] toAppend) {
        int newLength = original.length + toAppend.length;
        String[] result = new String[newLength];
        System.arraycopy(original, 0, result, 0, original.length);
        System.arraycopy(toAppend, 0, result, original.length, toAppend.length);
        return result;
    }
}