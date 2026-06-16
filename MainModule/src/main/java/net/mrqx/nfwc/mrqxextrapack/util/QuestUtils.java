package net.mrqx.nfwc.mrqxextrapack.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.ftb.mods.ftblibrary.snbt.SNBT;
import dev.ftb.mods.ftblibrary.snbt.SNBTCompoundTag;
import dev.ftb.mods.ftbquests.quest.TeamData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.config.MrqxCommonConfig;
import net.yorunina.maa.tasks.KubeTask;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * 主模块的子模块（如 ModuleBladeHeart、ModuleGather）可通过实现
 * {@link QuestPatchProvider} 接口并调用 {@link #registerPatchProvider}
 * 注册自己的补丁文件；或以独立 mod 形式存在时，调用
 * {@link #registerPatchModId} 注册自己的 modId，将补丁 JSON 文件放入
 * assets/{modId}/ftbquests_patches/ 目录即可自动发现。
 * <p>
 * - 生产环境中子模块以不同 modId 独立运行，主模块通过 PATCH_MOD_IDS 列表
 * 扫描所有已注册子模块的补丁资源。
 * <p>
 * - 开发环境可使用 {@link #exportPatches} 工具方法从新旧目录差异生成补丁文件。
 */
public final class QuestUtils {
    private static final List<QuestPatchProvider> PATCH_PROVIDERS = new ArrayList<>();
    private static final List<String> PATCH_MOD_IDS = new ArrayList<>();
    
    public static void extractQuestFile(ServerAboutToStartEvent event) {
        ArtifactVersion version = new DefaultArtifactVersion(MrqxCommonConfig.MOD_VERSION.get());
        if (MrqxExtraPack.version != null && version.compareTo(MrqxExtraPack.version) != 0) {
            Path gameDir = event.getServer().getServerDirectory().toPath();
            Path targetDir = gameDir.resolve("config/ftbquests");
            try {
                String oldVersionStr = MrqxCommonConfig.MOD_VERSION.get();
                if (oldVersionStr != null && !"0.0.0".equals(oldVersionStr)) {
                    Path oldBackupDir = gameDir.resolve("config/ftbquests_backup/" + oldVersionStr);
                    restoreBackup(oldBackupDir, targetDir);
                }
                applyPatches(targetDir);
                String newVersionStr = MrqxExtraPack.version.toString();
                Path newBackupDir = gameDir.resolve("config/ftbquests_backup/" + newVersionStr);
                backupQuestFiles(targetDir, newBackupDir);
                
                MrqxCommonConfig.MOD_VERSION.set(MrqxExtraPack.version.toString());
                MrqxCommonConfig.MOD_VERSION.save();
            } catch (Exception e) {
                MrqxExtraPack.LOGGER.error("Failed to sync FTBQuests files", e);
            }
        }
    }
    
    public static @Nullable Void finishTask(KubeTask kubeTask, ServerPlayer serverPlayer, TeamData teamData) {
        teamData.addProgress(kubeTask, 1);
        return null;
    }
    
    public static void registerPatchProvider(QuestPatchProvider provider) {
        PATCH_PROVIDERS.add(provider);
    }
    
    public static void registerPatchModId(String modId) {
        PATCH_MOD_IDS.add(modId);
    }
    
    public static void backupQuestFiles(Path questDir, Path backupDir) {
        if (!Files.exists(questDir)) {
            return;
        }
        try {
            Files.createDirectories(backupDir);
            try (Stream<Path> walk = Files.walk(questDir)) {
                walk.filter(Files::isRegularFile).forEach(file -> {
                    try {
                        Path relative = questDir.relativize(file);
                        Path target = backupDir.resolve(relative);
                        Files.createDirectories(target.getParent());
                        Files.copy(file, target, StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        MrqxExtraPack.LOGGER.error("Failed to back up file: {}", file, e);
                    }
                });
            }
            MrqxExtraPack.LOGGER.info("Quest files backed up to {}", backupDir);
        } catch (IOException e) {
            MrqxExtraPack.LOGGER.error("Failed to back up quest files", e);
        }
    }
    
    public static void restoreBackup(Path backupDir, Path questDir) {
        if (!Files.exists(backupDir)) {
            MrqxExtraPack.LOGGER.warn("Backup directory does not exist, skipping restore: {}", backupDir);
            return;
        }
        try {
            try (Stream<Path> walk = Files.walk(backupDir)) {
                walk.filter(Files::isRegularFile).forEach(file -> {
                    try {
                        Path relative = backupDir.relativize(file);
                        Path target = questDir.resolve(relative);
                        Files.createDirectories(target.getParent());
                        Files.copy(file, target, StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        MrqxExtraPack.LOGGER.error("Failed to restore backup file: {}", file, e);
                    }
                });
            }
            MrqxExtraPack.LOGGER.info("Quest files restored from {}", backupDir);
        } catch (IOException e) {
            MrqxExtraPack.LOGGER.error("Failed to restore backup", e);
        }
    }
    
    private static void applyPatches(Path questDir) {
        List<InputStreamProvider> patchProviders = new ArrayList<>();
        
        collectPatchesFromModResources(MrqxExtraPack.MODID, patchProviders);
        
        for (String modId : PATCH_MOD_IDS) {
            collectPatchesFromModResources(modId, patchProviders);
        }
        
        for (QuestPatchProvider provider : PATCH_PROVIDERS) {
            List<PatchFile> patchFiles = provider.getPatches();
            for (PatchFile patchFile : patchFiles) {
                patchProviders.add(() -> {
                    String json = new Gson().toJson(patchFile);
                    return new ByteArrayInputStream(json.getBytes(StandardCharsets.UTF_8));
                });
            }
        }
        
        for (InputStreamProvider provider : patchProviders) {
            try (InputStream is = provider.open()) {
                String json = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                PatchFile patchFile = new Gson().fromJson(json, PatchFile.class);
                if (patchFile == null || patchFile.patches == null || patchFile.patches.isEmpty()) {
                    continue;
                }
                
                MrqxExtraPack.LOGGER.info("Applying patch: {} (v{})",
                    patchFile.description != null ? patchFile.description : "unnamed",
                    patchFile.version != null ? patchFile.version : "unknown");
                
                for (PatchEntry entry : patchFile.patches) {
                    applySinglePatch(questDir, entry);
                }
            } catch (IOException e) {
                MrqxExtraPack.LOGGER.error("Failed to read patch file", e);
            }
        }
    }
    
    private static void collectPatchesFromModResources(String modId, List<InputStreamProvider> providers) {
        try {
            Path modSourcePath = ModList.get().getModFileById(modId).getFile().getFilePath();
            boolean isDevelopment = Files.isDirectory(modSourcePath) && !FMLLoader.isProduction();
            String prefix = "assets/" + modId + "/ftbquests_patches/";
            
            if (isDevelopment) {
                Path resourcesRoot = modSourcePath.resolve("../../../resources/main").normalize();
                if (!Files.exists(resourcesRoot)) {
                    resourcesRoot = modSourcePath.resolve("../../../src/main/resources").normalize();
                }
                if (Files.exists(resourcesRoot)) {
                    Path patchBase = resourcesRoot.resolve(prefix);
                    if (Files.exists(patchBase) && Files.isDirectory(patchBase)) {
                        try (Stream<Path> walk = Files.walk(patchBase)) {
                            walk.filter(Files::isRegularFile)
                                .filter(p -> p.toString().endsWith(".json"))
                                .forEach(file -> providers.add(() -> Files.newInputStream(file)));
                        } catch (IOException e) {
                            MrqxExtraPack.LOGGER.error("Failed to scan dev patch files for modId={}", modId, e);
                        }
                    }
                }
            } else {
                try (ZipFile zipFile = new ZipFile(modSourcePath.toFile())) {
                    Enumeration<? extends ZipEntry> entries = zipFile.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry zipEntry = entries.nextElement();
                        String name = zipEntry.getName();
                        if (name.startsWith(prefix) && !zipEntry.isDirectory() && name.endsWith(".json")) {
                            try (InputStream entryIs = zipFile.getInputStream(zipEntry)) {
                                byte[] data = entryIs.readAllBytes();
                                providers.add(() -> new ByteArrayInputStream(data));
                            }
                        }
                    }
                } catch (IOException e) {
                    MrqxExtraPack.LOGGER.error("Failed to scan dev patch files for modId={}", modId, e);
                }
            }
        } catch (Exception e) {
            MrqxExtraPack.LOGGER.error("Failed to access mod resources for modId={}", modId, e);
        }
    }
    
    private static void applySinglePatch(Path questDir, PatchEntry entry) {
        if (entry.file == null || entry.operation == null) {
            return;
        }
        Path targetFile = questDir.resolve(entry.file);
        
        switch (entry.operation) {
            case REMOVE_FILE -> {
                try {
                    if (Files.deleteIfExists(targetFile)) {
                        MrqxExtraPack.LOGGER.info("Patch: deleted file {}", entry.file);
                    }
                } catch (IOException e) {
                    MrqxExtraPack.LOGGER.error("Patch: failed to delete file {}", targetFile, e);
                }
            }
            case REPLACE_FILE -> {
                if (entry.valueSnbt == null) {
                    break;
                }
                try {
                    Files.createDirectories(targetFile.getParent());
                    SNBTCompoundTag tag = parseSnbtString(entry.valueSnbt);
                    if (tag != null && SNBT.write(targetFile, tag)) {
                        MrqxExtraPack.LOGGER.info("Patch: replaced file {}", entry.file);
                    }
                } catch (Exception e) {
                    MrqxExtraPack.LOGGER.error("Patch: failed to replace file {}", targetFile, e);
                }
            }
            case UPSERT_ELEMENT -> {
                if (entry.valueSnbt == null || entry.list == null || entry.matchField == null) {
                    break;
                }
                upsertListElement(targetFile, entry.list, entry.matchField, entry.matchValue, entry.valueSnbt);
            }
            case REMOVE_ELEMENT -> {
                if (entry.list == null || entry.matchField == null || entry.matchValue == null) {
                    break;
                }
                removeListElement(targetFile, entry.list, entry.matchField, entry.matchValue);
            }
        }
    }
    
    private static void upsertListElement(Path targetFile, String listKey, String matchField,
                                          @Nullable String matchValue, String valueSnbt) {
        if (!Files.exists(targetFile)) {
            MrqxExtraPack.LOGGER.warn("Patch: target file does not exist, skipping UPSERT_ELEMENT: {}", targetFile);
            return;
        }
        SNBTCompoundTag tag = SNBT.read(targetFile);
        if (tag == null) {
            MrqxExtraPack.LOGGER.warn("Patch: failed to read target file, skipping UPSERT_ELEMENT: {}", targetFile);
            return;
        }
        
        SNBTCompoundTag valueCompound = parseSnbtString(valueSnbt);
        if (valueCompound == null) {
            return;
        }
        
        ListTag list = tag.getList(listKey, Tag.TAG_COMPOUND);
        boolean found = false;
        
        if (matchValue != null && !matchValue.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                CompoundTag element = list.getCompound(i);
                if (matchValue.equals(element.getString(matchField))) {
                    CompoundTag merged = element.copy();
                    for (String key : valueCompound.getAllKeys()) {
                        merged.put(key, Objects.requireNonNull(valueCompound.get(key)).copy());
                    }
                    list.set(i, merged);
                    found = true;
                    MrqxExtraPack.LOGGER.debug("Patch: updated element in list {} ({}={})", listKey, matchField, matchValue);
                    break;
                }
            }
        }
        
        if (!found) {
            list.add(valueCompound.copy());
            MrqxExtraPack.LOGGER.info("Patch: appended new element to list {} ({}: {})", listKey, matchField, matchValue);
        }
        
        tag.put(listKey, list);
        if (!SNBT.write(targetFile, tag)) {
            MrqxExtraPack.LOGGER.error("Patch: failed to write updated file {}", targetFile);
        }
    }
    
    private static void removeListElement(Path targetFile, String listKey, String matchField, String matchValue) {
        if (!Files.exists(targetFile)) {
            return;
        }
        SNBTCompoundTag tag = SNBT.read(targetFile);
        if (tag == null) {
            return;
        }
        
        ListTag list = tag.getList(listKey, Tag.TAG_COMPOUND);
        ListTag newList = new ListTag();
        
        for (Tag t : list) {
            CompoundTag element = (CompoundTag) t;
            if (!matchValue.equals(element.getString(matchField))) {
                newList.add(element.copy());
            } else {
                MrqxExtraPack.LOGGER.info("Patch: removed element from list {} ({}={})", listKey, matchField, matchValue);
            }
        }
        
        tag.put(listKey, newList);
        if (!SNBT.write(targetFile, tag)) {
            MrqxExtraPack.LOGGER.error("Patch: failed to write updated file {}", targetFile);
        }
    }
    
    @Nullable
    private static SNBTCompoundTag parseSnbtString(String snbt) {
        try {
            List<String> lines = snbt.lines().toList();
            return SNBT.readLines(lines);
        } catch (Exception e) {
            MrqxExtraPack.LOGGER.error("Failed to parse SNBT string", e);
            return null;
        }
    }
    
    /**
     * 导出补丁工具方法（开发环境使用）。
     * 对比旧版任务文件目录（如 config/ftbquests_old）和当前任务文件目录，
     * 生成描述差异的 JSON 补丁文件。
     *
     * @param oldDir      旧版本任务文件目录
     * @param newDir      新版本任务文件目录
     * @param outputFile  补丁文件输出路径（.json）
     * @param version     补丁对应的模组版本号
     * @param description 补丁描述
     */
    public static void exportPatches(Path oldDir, Path newDir, Path outputFile,
                                     String version, String description) throws IOException {
        Map<String, Path> oldFiles = new HashMap<>();
        Map<String, Path> newFiles = new HashMap<>();
        
        if (Files.exists(oldDir)) {
            try (Stream<Path> walk = Files.walk(oldDir)) {
                walk.filter(Files::isRegularFile).forEach(file -> {
                    String relative = oldDir.relativize(file).toString().replace('\\', '/');
                    oldFiles.put(relative, file);
                });
            }
        }
        
        if (Files.exists(newDir)) {
            try (Stream<Path> walk = Files.walk(newDir)) {
                walk.filter(Files::isRegularFile).forEach(file -> {
                    String relative = newDir.relativize(file).toString().replace('\\', '/');
                    newFiles.put(relative, file);
                });
            }
        }
        
        Set<String> allFiles = new HashSet<>(oldFiles.keySet());
        allFiles.addAll(newFiles.keySet());
        
        List<PatchEntry> patches = new ArrayList<>();
        
        for (String relativePath : allFiles) {
            Path oldFile = oldFiles.get(relativePath);
            Path newFile = newFiles.get(relativePath);
            
            if (oldFile == null) {
                SNBTCompoundTag newTag = SNBT.read(newFile);
                if (newTag != null) {
                    PatchEntry entry = new PatchEntry();
                    entry.file = relativePath;
                    entry.operation = PatchOperation.REPLACE_FILE;
                    entry.valueSnbt = String.join("\n", SNBT.writeLines(newTag));
                    patches.add(entry);
                }
            } else if (newFile == null) {
                PatchEntry entry = new PatchEntry();
                entry.file = relativePath;
                entry.operation = PatchOperation.REMOVE_FILE;
                patches.add(entry);
            } else {
                SNBTCompoundTag oldTag = SNBT.read(oldFile);
                SNBTCompoundTag newTag = SNBT.read(newFile);
                if (oldTag != null && newTag != null) {
                    diffCompoundTags(oldTag, newTag, relativePath, patches);
                }
            }
        }
        
        if (patches.isEmpty()) {
            MrqxExtraPack.LOGGER.info("No differences detected, patch file not generated");
            return;
        }
        
        PatchFile patchFile = new PatchFile();
        patchFile.version = version;
        patchFile.description = description;
        patchFile.patches = patches;
        
        Files.createDirectories(outputFile.getParent());
        try (Writer writer = Files.newBufferedWriter(outputFile)) {
            new GsonBuilder().setPrettyPrinting().create().toJson(patchFile, writer);
        }
        
        MrqxExtraPack.LOGGER.info("Patch file exported to {} ({} entries)", outputFile, patches.size());
    }
    
    private static void diffCompoundTags(SNBTCompoundTag oldTag, SNBTCompoundTag newTag,
                                         String filePath, List<PatchEntry> patches) {
        Set<String> allKeys = new HashSet<>(oldTag.getAllKeys());
        allKeys.addAll(newTag.getAllKeys());
        
        for (String key : allKeys) {
            if (!oldTag.contains(key) && !newTag.contains(key)) {
                continue;
            }
            if (!oldTag.contains(key)) {
                continue;
            }
            if (!newTag.contains(key)) {
                continue;
            }
            
            Tag oldValue = oldTag.get(key);
            Tag newValue = newTag.get(key);
            
            if (newValue == null || oldValue == null || Objects.equals(oldValue, newValue)) {
                continue;
            }
            
            if (oldValue.getId() == Tag.TAG_LIST && newValue.getId() == Tag.TAG_LIST) {
                ListTag oldList = (ListTag) oldValue;
                ListTag newList = (ListTag) newValue;
                if (oldList.getElementType() == Tag.TAG_COMPOUND && newList.getElementType() == Tag.TAG_COMPOUND) {
                    diffListById(oldList, newList, filePath, key, patches);
                }
            }
        }
    }
    
    private static void diffListById(ListTag oldList, ListTag newList,
                                     String filePath, String listKey, List<PatchEntry> patches) {
        Map<String, CompoundTag> oldMap = new HashMap<>();
        Map<String, CompoundTag> newMap = new HashMap<>();
        
        for (Tag t : oldList) {
            CompoundTag c = (CompoundTag) t;
            String id = c.getString("id");
            if (!id.isEmpty()) {
                oldMap.put(id, c);
            }
        }
        for (Tag t : newList) {
            CompoundTag c = (CompoundTag) t;
            String id = c.getString("id");
            if (!id.isEmpty()) {
                newMap.put(id, c);
            }
        }
        
        Set<String> allIds = new HashSet<>(oldMap.keySet());
        allIds.addAll(newMap.keySet());
        
        for (String id : allIds) {
            if (newMap.containsKey(id) && !oldMap.containsKey(id)) {
                PatchEntry entry = new PatchEntry();
                entry.file = filePath;
                entry.operation = PatchOperation.UPSERT_ELEMENT;
                entry.list = listKey;
                entry.matchField = "id";
                entry.matchValue = id;
                entry.valueSnbt = String.join("\n", SNBT.writeLines(newMap.get(id)));
                patches.add(entry);
            } else if (oldMap.containsKey(id) && !newMap.containsKey(id)) {
                PatchEntry entry = new PatchEntry();
                entry.file = filePath;
                entry.operation = PatchOperation.REMOVE_ELEMENT;
                entry.list = listKey;
                entry.matchField = "id";
                entry.matchValue = id;
                patches.add(entry);
            } else if (!oldMap.get(id).equals(newMap.get(id))) {
                PatchEntry entry = new PatchEntry();
                entry.file = filePath;
                entry.operation = PatchOperation.UPSERT_ELEMENT;
                entry.list = listKey;
                entry.matchField = "id";
                entry.matchValue = id;
                entry.valueSnbt = String.join("\n", SNBT.writeLines(newMap.get(id)));
                patches.add(entry);
            }
        }
    }
    
    public enum PatchOperation {
        UPSERT_ELEMENT,
        REMOVE_ELEMENT,
        REMOVE_FILE,
        REPLACE_FILE
    }
    
    @FunctionalInterface
    public interface QuestPatchProvider {
        List<PatchFile> getPatches();
    }
    
    @FunctionalInterface
    private interface InputStreamProvider {
        InputStream open() throws IOException;
    }
    
    public static class PatchEntry {
        @Nullable
        public String file;
        @Nullable
        public PatchOperation operation;
        @Nullable
        public String list;
        @Nullable
        public String matchField;
        @Nullable
        public String matchValue;
        @Nullable
        public String valueSnbt;
    }
    
    public static class PatchFile {
        @Nullable
        public String version;
        @Nullable
        public String description;
        @Nullable
        public List<PatchEntry> patches;
    }
}