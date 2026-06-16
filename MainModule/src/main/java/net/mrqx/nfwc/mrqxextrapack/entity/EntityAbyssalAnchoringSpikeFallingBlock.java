package net.mrqx.nfwc.mrqxextrapack.entity;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import com.github.L_Ender.cataclysm.blockentities.AltarOfAbyss_Block_Entity;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.Abyss_Orb_Entity;
import com.github.L_Ender.cataclysm.entity.AnimationMonster.BossMonsters.The_Leviathan.Dimensional_Rift_Entity;
import com.github.L_Ender.cataclysm.entity.effect.ScreenShake_Entity;
import com.github.L_Ender.cataclysm.init.ModBlocks;
import com.github.L_Ender.cataclysm.init.ModEntities;
import com.github.L_Ender.cataclysm.init.ModSounds;
import com.hollingsworth.arsnouveau.common.block.tile.ArcanePedestalTile;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.network.PacketDistributor;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.event.AbyssAnchoringEvent;
import net.mrqx.nfwc.mrqxextrapack.mixin.accessor.AccessorFallingBlockEntity;
import net.mrqx.nfwc.mrqxextrapack.network.AbyssAnchoringParticleMessage;
import net.mrqx.nfwc.mrqxextrapack.network.NetworkManager;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxPotions;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxRecipes;
import net.mrqx.nfwc.mrqxextrapack.util.EntityUtils;
import net.mrqx.nfwc.mrqxextrapack.util.Scheduler;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

public class EntityAbyssalAnchoringSpikeFallingBlock extends FallingBlockEntity {
    public final AccessorFallingBlockEntity accessorFallingBlock;
    
    public EntityAbyssalAnchoringSpikeFallingBlock(EntityType<? extends FallingBlockEntity> type, Level level) {
        super(type, level);
        accessorFallingBlock = (AccessorFallingBlockEntity) this;
    }
    
    public EntityAbyssalAnchoringSpikeFallingBlock(Level level, double x, double y, double z, BlockState state) {
        super(EntityType.FALLING_BLOCK, level);
        accessorFallingBlock = (AccessorFallingBlockEntity) this;
        accessorFallingBlock.setBlockState(state);
        this.blocksBuilding = true;
        this.setPos(x, y, z);
        this.setDeltaMovement(Vec3.ZERO);
        this.xo = x;
        this.yo = y;
        this.zo = z;
        this.setStartPos(this.blockPosition());
    }
    
    private boolean shouldTriggerAbyssAnchoring(BlockPos landPos) {
        return this.level().getBlockState(landPos).is(ModBlocks.ALTAR_OF_ABYSS.get());
    }
    
    private void onAbyssAnchoring(BlockPos landPos) {
        Level level = this.level();
        if (level.getBlockEntity(landPos) instanceof AltarOfAbyss_Block_Entity altarOfAbyss && altarOfAbyss.summoningthis) {
            ScreenShake_Entity.ScreenShake(level, Vec3.atCenterOf(landPos), 20.0F, 0.05F, 20, 200);
            level.playSound(null, this, ModSounds.LEVIATHAN_ROAR.get(), SoundSource.BLOCKS, 5.0F, 1.0F);
            altarOfAbyss.setItem(0, ItemStack.EMPTY);
            
            LevelData levelData = level.getLevelData();
            if (levelData instanceof ServerLevelData serverLevelData) {
                double x = this.getX();
                double y = this.getY() - 1;
                double z = this.getZ();
                AbyssAnchoringParticleMessage msg = new AbyssAnchoringParticleMessage(x, y, z, 60, 102, 26, 204, 0.9F, 1, 1.2F, 13, true);
                NetworkManager.INSTANCE.send(PacketDistributor.ALL.noArg(), msg);
                for (int i = 1; i < 3; i++) {
                    int triggerTime = 3 * i + 1;
                    int finalI = i;
                    Scheduler.serverScheduleHelper(serverLevelData, MrqxExtraPack.MODID + ".onAbyssAnchoring." + this + "." + triggerTime, level.getGameTime() + triggerTime,
                        (server, manager, gameTime) -> {
                            AbyssAnchoringParticleMessage message = new AbyssAnchoringParticleMessage(x, y, z, 60, 102, 26, 204, 0.9F, 1, 1.2F, 13 + finalI, false);
                            NetworkManager.INSTANCE.send(PacketDistributor.ALL.noArg(), message);
                        });
                }
            }
            Set<ArcanePedestalTile> pedestalTileSet = this.getNearbyPedestals().stream()
                .map(blockPos -> (ArcanePedestalTile) level.getBlockEntity(blockPos))
                .filter(Objects::nonNull)
                .collect(Collectors.toUnmodifiableSet());
            
            Set<Pair<ArcanePedestalTile, RecipeAbyssalAnchoringConvert>> tileAndRecipePairSet = pedestalTileSet.stream()
                .filter(tile -> tile.getStack() != null && !tile.getStack().isEmpty())
                .map(tile -> Pair.of(tile, level.getRecipeManager().getRecipeFor(MrqxRecipes.ABYSSAL_ANCHORING_CONVERT_RECIPE_TYPE.get(), tile, level)))
                .filter(pair -> pair.getSecond().isPresent())
                .map(pair -> pair.mapSecond(Optional::get))
                .collect(Collectors.toUnmodifiableSet());
            
            AbyssAnchoringEvent event = new AbyssAnchoringEvent(this, altarOfAbyss, pedestalTileSet, tileAndRecipePairSet,
                tileAndRecipePairSet.size() <= 2 ? 1 : Math.cbrt(1.0 / (tileAndRecipePairSet.size() - 1)));
            MinecraftForge.EVENT_BUS.post(event);
            if (event.isCanceled()) {
                return;
            }
            
            double chance = event.getBaseChance();
            
            pedestalTileSet.forEach(tile -> {
                ANCHORING_ACTIONS.get(level.random.nextInt(ANCHORING_ACTIONS.size())).accept(this, tile);
                ItemStack stack = tile.getStack();
                if (stack != null && !stack.isEmpty()) {
                    if (stack.is(Items.GLASS_BOTTLE)) {
                        tile.setStack(PotionUtils.setPotion(stack, MrqxPotions.ABYSS_RAGE.get()));
                    } else if (stack.is(Items.EXPERIENCE_BOTTLE)) {
                        tile.setStack(PotionUtils.setPotion(Items.GLASS_BOTTLE.getDefaultInstance(), MrqxPotions.ABYSS_BLESS.get()));
                    }
                }
            });
            
            tileAndRecipePairSet.forEach(pair -> {
                ArcanePedestalTile tile = pair.getFirst();
                double finalChance = chance * (1 - (tile.getBlockPos().distSqr(this.blockPosition()) - 2) / 8.5);
                if (level.random.nextDouble() < finalChance) {
                    tile.setStack(pair.getSecond().assemble(tile, level.registryAccess()));
                }
            });
            
            level.getEntitiesOfClass(Player.class, this.getBoundingBox().inflate(10)).forEach(player ->
                AStagesUtils.addStage(AHolder.player(player), "mrqx_extra_pack:abyssal_anchoring_convert_recipe_unlock", true));
        }
    }
    
    @Override
    public void tick() {
        if (accessorFallingBlock.getBlockState().isAir()) {
            this.discard();
            return;
        }
        
        Block block = accessorFallingBlock.getBlockState().getBlock();
        this.time++;
        
        if (!this.isNoGravity()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0, -0.04, 0.0));
        }
        
        this.move(MoverType.SELF, this.getDeltaMovement());
        
        if (!this.level().isClientSide) {
            BlockPos blockpos = this.blockPosition();
            boolean isConcrete = block instanceof ConcretePowderBlock;
            boolean hydrated = isConcrete && accessorFallingBlock.getBlockState().canBeHydrated(this.level(), blockpos,
                this.level().getFluidState(blockpos), blockpos);
            double speedSq = this.getDeltaMovement().lengthSqr();
            
            if (isConcrete && speedSq > 1.0) {
                BlockHitResult hit = this.level().clip(new ClipContext(
                    new Vec3(this.xo, this.yo, this.zo),
                    this.position(),
                    ClipContext.Block.COLLIDER,
                    ClipContext.Fluid.SOURCE_ONLY,
                    this
                ));
                if (hit.getType() != HitResult.Type.MISS && accessorFallingBlock.getBlockState().canBeHydrated(
                    this.level(), blockpos, this.level().getFluidState(hit.getBlockPos()), hit.getBlockPos())) {
                    blockpos = hit.getBlockPos();
                    hydrated = true;
                }
            }
            
            if (!this.onGround() && !hydrated) {
                boolean b = this.time > 100 && (blockpos.getY() <= this.level().getMinBuildHeight() || blockpos.getY() > this.level().getMaxBuildHeight());
                if (b || this.time > 600) {
                    if (this.dropItem && this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
                        this.spawnAtLocation(block);
                    }
                    this.discard();
                }
            } else {
                BlockState stateAtPos = this.level().getBlockState(blockpos);
                this.setDeltaMovement(this.getDeltaMovement().multiply(0.7, -0.5, 0.7));
                
                if (!stateAtPos.is(Blocks.MOVING_PISTON)) {
                    if (!accessorFallingBlock.getCancelDrop()) {
                        if (shouldTriggerAbyssAnchoring(blockpos)) {
                            onAbyssAnchoring(blockpos);
                        }
                        
                        boolean canBeReplaced = stateAtPos.canBeReplaced(new DirectionalPlaceContext(this.level(), blockpos, Direction.DOWN, ItemStack.EMPTY, Direction.UP));
                        boolean isFreeBelow = FallingBlock.isFree(this.level().getBlockState(blockpos.below())) && (!isConcrete || !hydrated);
                        boolean canSurvive = accessorFallingBlock.getBlockState().canSurvive(this.level(), blockpos) && !isFreeBelow;
                        
                        if (canBeReplaced && canSurvive) {
                            if (accessorFallingBlock.getBlockState().hasProperty(BlockStateProperties.WATERLOGGED) &&
                                this.level().getFluidState(blockpos).getType().equals(Fluids.WATER)) {
                                accessorFallingBlock.setBlockState(accessorFallingBlock.getBlockState().setValue(BlockStateProperties.WATERLOGGED, true));
                            }
                            
                            if (this.level().setBlock(blockpos, accessorFallingBlock.getBlockState(), 3)) {
                                ((ServerLevel) this.level()).getChunkSource().chunkMap.broadcast(this,
                                    new ClientboundBlockUpdatePacket(blockpos, this.level().getBlockState(blockpos)));
                                this.discard();
                                
                                if (block instanceof Fallable fallable) {
                                    fallable.onLand(this.level(), blockpos, accessorFallingBlock.getBlockState(), stateAtPos, this);
                                }
                                
                                if (this.blockData != null && accessorFallingBlock.getBlockState().hasBlockEntity()) {
                                    BlockEntity be = this.level().getBlockEntity(blockpos);
                                    if (be != null) {
                                        CompoundTag tag = be.saveWithoutMetadata();
                                        for (String key : this.blockData.getAllKeys()) {
                                            tag.put(key, Objects.requireNonNull(this.blockData.get(key)).copy());
                                        }
                                        try {
                                            be.load(tag);
                                        } catch (Exception e) {
                                            MrqxExtraPack.LOGGER.error("Failed to load block entity from falling block", e);
                                        }
                                        be.setChanged();
                                    }
                                }
                            } else if (this.dropItem && this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
                                this.discard();
                                this.callOnBrokenAfterFall(block, blockpos);
                                this.spawnAtLocation(block);
                            }
                        } else {
                            this.discard();
                            if (this.dropItem && this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
                                this.callOnBrokenAfterFall(block, blockpos);
                                this.spawnAtLocation(block);
                            }
                        }
                    } else {
                        this.discard();
                        this.callOnBrokenAfterFall(block, blockpos);
                    }
                }
            }
        }
        
        this.setDeltaMovement(this.getDeltaMovement().scale(0.98));
    }
    
    public List<BlockPos> getNearbyPedestals() {
        return pedestalList(this.blockPosition(), 4, this.level());
    }
    
    public static EntityAbyssalAnchoringSpikeFallingBlock fall(Level level, BlockPos pos, BlockState state) {
        BlockState fallingState = state.hasProperty(BlockStateProperties.WATERLOGGED)
            ? state.setValue(BlockStateProperties.WATERLOGGED, false)
            : state;
        
        EntityAbyssalAnchoringSpikeFallingBlock entity = new EntityAbyssalAnchoringSpikeFallingBlock(
            level,
            pos.getX() + 0.5,
            pos.getY(),
            pos.getZ() + 0.5,
            fallingState
        );
        
        level.setBlock(pos, state.getFluidState().createLegacyBlock(), 3);
        level.addFreshEntity(entity);
        return entity;
    }
    
    public static List<BlockPos> pedestalList(BlockPos blockPos, int offset, Level level) {
        ArrayList<BlockPos> posList = new ArrayList<>();
        
        for (BlockPos b : BlockPos.betweenClosed(blockPos.offset(offset, -offset, offset), blockPos.offset(-offset, offset, -offset))) {
            BlockEntity var8 = level.getBlockEntity(b);
            if (var8 instanceof ArcanePedestalTile) {
                posList.add(b.immutable());
            }
        }
        
        return posList;
    }
    
    public static final List<BiConsumer<EntityAbyssalAnchoringSpikeFallingBlock, ArcanePedestalTile>> ANCHORING_ACTIONS = new ArrayList<>();
    
    static {
        ANCHORING_ACTIONS.add((fallingBlock, tile) -> {
            Level level = tile.getLevel();
            if (level != null) {
                if (level.random.nextDouble() < 0.5) {
                    EntityUtils.shootAbyssOrb(level, tile.getX(), tile.getY(), tile.getZ(), 0, 2, 0);
                }
            }
        });
        ANCHORING_ACTIONS.add((fallingBlock, tile) -> {
            Level level = tile.getLevel();
            if (level != null) {
                if (level.random.nextDouble() < 0.1) {
                    double x = tile.getX();
                    double y = tile.getY() + 1;
                    double z = tile.getZ();
                    float v = -60 * (float) Math.PI / 180;
                    for (int i = 0; i < 3; ++i) {
                        Vec3 motion = (new Vec3(0.5, -1.25, 0.5)).yRot(2 * i * v);
                        EntityUtils.shootAbyssOrb(level, x, y, z, motion.x, motion.y, motion.z);
                    }
                    
                    for (int i = 0; i < 6; ++i) {
                        Vec3 motion = (new Vec3(1, 0, 1)).yRot(i * v);
                        EntityUtils.shootAbyssOrb(level, x, y, z, motion.x, motion.y, motion.z);
                    }
                    
                    for (int i = 0; i < 3; ++i) {
                        Vec3 motion = (new Vec3(0.5, 1.25, 0.5)).yRot(i * 2 * v);
                        EntityUtils.shootAbyssOrb(level, x, y, z, motion.x, motion.y, motion.z);
                    }
                    Abyss_Orb_Entity fireball = new Abyss_Orb_Entity(ModEntities.ABYSS_ORB.get(), x, y, z, 0, 2, 0, level);
                    fireball.setUp(40);
                    level.addFreshEntity(fireball);
                }
            }
        });
        ANCHORING_ACTIONS.add((fallingBlock, tile) -> {
            Level level = tile.getLevel();
            if (level != null) {
                if (level.random.nextDouble() < 0.1) {
                    double fallingBlockY = fallingBlock.getY();
                    double tileY = tile.getY();
                    double d0 = Math.min(fallingBlockY, tileY) - (double) 50.0F;
                    double d1 = Math.max(fallingBlockY, tileY) + (double) 3.0F;
                    float f = (float) Mth.atan2(fallingBlock.getZ() - tile.getZ(), fallingBlock.getX() - tile.getX());
                    EntityUtils.spawnUnderPortal(level, tile.getX(), tile.getZ(), d0, d1, f, 0);
                }
            }
        });
        ANCHORING_ACTIONS.add((fallingBlock, tile) -> {
            Level level = tile.getLevel();
            if (level != null) {
                if (level.random.nextDouble() < 0.1) {
                    double x = tile.getX();
                    double y = tile.getY();
                    double z = tile.getZ();
                    float f = (float) Mth.atan2(z - fallingBlock.getZ(), x - fallingBlock.getX());
                    for (int l = 0; l < 35; ++l) {
                        int j = (int) (2.0F * (float) l);
                        double randomNearbyX = x + fallingBlock.random.nextGaussian() * 8;
                        double randomNearbyY = y + fallingBlock.random.nextGaussian() * 8;
                        double randomNearbyZ = z + fallingBlock.random.nextGaussian() * 8;
                        EntityUtils.spawnMines(level, randomNearbyX, randomNearbyY, randomNearbyZ, f, j);
                    }
                }
            }
        });
        ANCHORING_ACTIONS.add((fallingBlock, tile) -> {
            Level level = tile.getLevel();
            if (level != null) {
                if (level.random.nextDouble() < 0.05) {
                    ScreenShake_Entity.ScreenShake(level, tile.getBlockPos().above().getCenter(), 30.0F, 0.2F, 10, 10);
                    Dimensional_Rift_Entity portal = new Dimensional_Rift_Entity(level, tile.getX(), tile.getY() + 1, tile.getZ(), null);
                    portal.setStage(1);
                    portal.setLifespan(600);
                    level.addFreshEntity(portal);
                    LevelData levelData = level.getLevelData();
                    if (levelData instanceof ServerLevelData serverLevelData) {
                        for (int i = 1; i <= 3; i++) {
                            int triggerTime = 20 * i;
                            Scheduler.serverScheduleHelper(serverLevelData, MrqxExtraPack.MODID + ".dimensionalRiftEntity." + portal + "." + triggerTime, level.getGameTime() + triggerTime,
                                (server, manager, gameTime) -> {
                                    if (portal.getStage() < 4) {
                                        portal.setStage(portal.getStage() + 1);
                                        ScreenShake_Entity.ScreenShake(portal.level(), portal.position(), 30.0F, 0.2F, 10, 10);
                                    }
                                });
                        }
                    }
                }
            }
        });
    }
}
