package net.mrqx.nfwc.mrqxextrapack.util;

import com.github.L_Ender.cataclysm.config.CMCommonConfig;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.Abyss_Blast_Portal_Entity;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.Abyss_Mine_Entity;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.Abyss_Orb_Entity;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.The_Leviathan_Entity;
import com.github.L_Ender.cataclysm.init.ModEntities;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class EntityUtils {
    @CanIgnoreReturnValue
    public static boolean teleportRandomly(LivingEntity entity, float range) {
        if (!entity.level().isClientSide() && entity.isAlive()) {
            for (int i = 0; i < 64; ++i) {
                double d = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * (double) range;
                double e = Math.max(1.0, entity.getY() + (entity.getRandom().nextDouble() - 0.5) * (double) range);
                double f = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * (double) range;
                if (teleportTo(entity, d, e, f)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @SuppressWarnings("deprecation")
    public static boolean teleportTo(LivingEntity entity, double x, double y, double z) {
        if (entity.isVehicle()) {
            entity.stopRiding();
        }
        
        BlockPos.MutableBlockPos targetPos = new BlockPos.MutableBlockPos(x, y, z);
        
        BlockState blockState;
        for (blockState = entity.level().getBlockState(targetPos); targetPos.getY() > -64 && !blockState.blocksMotion() && !blockState.liquid(); blockState = entity.level().getBlockState(targetPos)) {
            targetPos.move(Direction.DOWN);
        }
        
        if (targetPos.getY() <= -64) {
            return false;
        } else {
            targetPos.move(Direction.UP);
            blockState = entity.level().getBlockState(targetPos);
            
            for (BlockState blockState2 = entity.level().getBlockState(targetPos.above()); blockState.liquid() || blockState.blocksMotion() || blockState2.liquid() || blockState2.blocksMotion(); blockState2 = entity.level().getBlockState(targetPos.above())) {
                targetPos.move(Direction.UP);
                blockState = entity.level().getBlockState(targetPos);
            }
            
            if (entity.level().dimensionType().hasCeiling() && targetPos.getY() >= entity.level().getHeight()) {
                return false;
            } else {
                entity.teleportTo(x, (double) targetPos.getY() + 0.1, z);
                if (!entity.isSilent()) {
                    entity.level().playSound(null, entity.xOld, entity.yOld, entity.zOld, SoundEvents.ENDERMAN_TELEPORT, entity.getSoundSource(), 1.0F, 1.0F);
                    entity.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                }
                
                return true;
            }
        }
    }
    
    /**
     * @see The_Leviathan_Entity.LeviathanAbyssBlastPortalAttackGoal#spawnUnderPortal(double, double, double, double, float, int)
     */
    public static void spawnUnderPortal(Level level, double x, double z, double minY, double maxY, float rotation, int delay) {
        BlockPos blockpos = BlockPos.containing(x, maxY, z);
        boolean flag = false;
        double d0 = 0.0F;
        
        do {
            BlockPos blockpos1 = blockpos.below();
            BlockState blockstate = level.getBlockState(blockpos1);
            if (blockstate.isFaceSturdy(level, blockpos1, Direction.UP)) {
                if (!level.isEmptyBlock(blockpos)) {
                    BlockState blockstate1 = level.getBlockState(blockpos);
                    VoxelShape voxelshape = blockstate1.getCollisionShape(level, blockpos);
                    if (!voxelshape.isEmpty()) {
                        d0 = voxelshape.max(Direction.Axis.Y);
                    }
                }
                
                flag = true;
                break;
            }
            
            blockpos = blockpos.below();
        } while (blockpos.getY() >= Mth.floor(minY) - 1);
        
        if (flag) {
            level.addFreshEntity(new Abyss_Blast_Portal_Entity(level, x, (double) blockpos.getY() + d0, z, rotation, delay,
                (float) CMCommonConfig.Leviathan.AbyssBlastDamage, (float) CMCommonConfig.Leviathan.AbyssBlastHpDamage, null));
        }
    }
    
    /**
     * @see The_Leviathan_Entity.LeviathanMineAttackGoal#spawnMines(double, double, double, float, int)
     */
    public static void spawnMines(Level level, double x, double y, double z, float rotation, int delay) {
        Abyss_Mine_Entity mine = new Abyss_Mine_Entity(level, x, y, z, rotation, delay, null);
        if (mine.level().noCollision(mine)) {
            level.addFreshEntity(mine);
        }
    }
    
    public static void shootAbyssOrb(Level level, double x, double y, double z, double xMotion, double yMotion, double zMotion) {
        Abyss_Orb_Entity fireball = new Abyss_Orb_Entity(ModEntities.ABYSS_ORB.get(), x, y, z, xMotion, yMotion, zMotion, level);
        fireball.setUp(40);
        level.addFreshEntity(fireball);
    }
}
