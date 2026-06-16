package net.mrqx.nfwc.mrqxextrapack.event.handler;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.event.js.handler.quest.DifficultyQuestHandler;

import java.util.Set;

@Mod.EventBusSubscriber
public final class DifficultyHandler {
    public static final DifficultyLevelDef[] DIFFICULTY_LEVELS = {
        new DifficultyLevelDef(1, 1, 1, 1),
        new DifficultyLevelDef(1.5, 1, 1.5, 1),
        new DifficultyLevelDef(2, 1.5, 2, 1.5),
        new DifficultyLevelDef(4, 2, 2, 2),
        
        new DifficultyLevelDef(5, 2.5, 3, 2.5),
        new DifficultyLevelDef(10, 4, 4, 3.5),
        new DifficultyLevelDef(15, 6, 5, 5),
        new DifficultyLevelDef(25, 8, 8, 8),
        
        new DifficultyLevelDef(50, 10, 10, 10),
        new DifficultyLevelDef(100, 12, 12, 12),
        new DifficultyLevelDef(150, 15, 15, 15),
        new DifficultyLevelDef(200, 20, 20, 20),
    };
    public static final String DIFFICULTY_LEVEL_KEY = MrqxExtraPack.MODID + ":diffLevel";
    
    @SubscribeEvent
    public static void onEntityJoinLevelEvent(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof LivingEntity livingEntity && !livingEntity.getType().getCategory().isFriendly()) {
            if (livingEntity.getPersistentData().contains(DIFFICULTY_LEVEL_KEY)) {
                return;
            }
            int level = Mth.clamp(getDifficultyLevel(livingEntity), 1, DIFFICULTY_LEVELS.length);
            DifficultyLevelDef def = DIFFICULTY_LEVELS[level - 1];
            applyDifficulty(livingEntity, def, level);
        }
    }
    
    public static void applyDifficulty(LivingEntity entity, DifficultyLevelDef def, int level) {
        if (def.healthMulti() != 1) {
            AttributeInstance attribute = entity.getAttribute(Attributes.MAX_HEALTH);
            if (attribute != null) {
                attribute.setBaseValue(Math.max(attribute.getBaseValue(), 1) * def.healthMulti());
                entity.setHealth(entity.getMaxHealth());
            }
        }
        if (def.attackMulti() != 1) {
            AttributeInstance attribute = entity.getAttribute(Attributes.ATTACK_DAMAGE);
            if (attribute != null) {
                attribute.setBaseValue(Math.max(attribute.getBaseValue(), 1) * def.attackMulti());
            }
        }
        if (def.armorMulti() != 1) {
            AttributeInstance attribute = entity.getAttribute(Attributes.ARMOR);
            if (attribute != null) {
                attribute.setBaseValue(Math.max(attribute.getBaseValue(), 1) * def.armorMulti());
            }
        }
        if (def.toughnessMulti() != 1) {
            AttributeInstance attribute = entity.getAttribute(Attributes.ARMOR_TOUGHNESS);
            if (attribute != null) {
                attribute.setBaseValue(Math.max(attribute.getBaseValue(), 1) * def.toughnessMulti());
            }
        }
        entity.getPersistentData().putInt(DIFFICULTY_LEVEL_KEY, level);
    }
    
    public static int getDifficultyLevel(Entity entity) {
        return getDifficultyLevel(entity.level(), entity.getX(), entity.getY(), entity.getZ(), 256);
    }
    
    public static int getDifficultyLevel(Level level, double x, double y, double z, double distance) {
        try {
            Player player = level.getNearestPlayer(x, y, z, distance, EntitySelector.NO_SPECTATORS);
            if (player == null) {
                return 1;
            }
            AHolder holder = AHolder.player(player);
            return Mth.clamp(Set.copyOf(AStagesUtils.getStages(holder)).stream()
                .filter(stage -> stage.startsWith(DifficultyQuestHandler.DIFFICULTY_LEVEL_TASK_ID_PREFIX))
                .map(stage -> Integer.parseInt(stage.substring(DifficultyQuestHandler.DIFFICULTY_LEVEL_TASK_ID_PREFIX.length()).split("\\.")[0]))
                .findFirst().orElse(1), 1, DIFFICULTY_LEVELS.length);
        } catch (Exception ex) {
            return 1;
        }
    }
    
    public record DifficultyLevelDef(
        double healthMulti,
        double attackMulti,
        double armorMulti,
        double toughnessMulti
    ) {
    }
}
