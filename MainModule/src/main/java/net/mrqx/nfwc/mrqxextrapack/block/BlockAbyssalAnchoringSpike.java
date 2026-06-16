package net.mrqx.nfwc.mrqxextrapack.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.mrqx.nfwc.mrqxextrapack.entity.EntityAbyssalAnchoringSpikeFallingBlock;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.util.ShapeUtils;

import javax.annotation.Nullable;

@SuppressWarnings("deprecation")
public class BlockAbyssalAnchoringSpike extends Block implements Fallable, SimpleWaterloggedBlock {
    public static final DirectionProperty TIP_DIRECTION = BlockStateProperties.VERTICAL_DIRECTION;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    
    private static final int DELAY_BEFORE_FALLING = 2;
    private static final float DAMAGE_PER_FALL_DISTANCE_AND_SIZE = 4.0F;
    private static final float FALL_DISTANCE_OFFSET = 2.0F;
    private static final int FALL_DAMAGE_MODIFIER = 3;
    private static final float MAX_HORIZONTAL_OFFSET = 0.125F;
    
    private static final VoxelShape BASE = Block.box(3, 0, 3, 13, 1, 13);
    private static final VoxelShape MID = Block.box(5, 1, 5, 11, 3, 11);
    private static final VoxelShape TOP = Block.box(6, 3, 6, 10, 4, 10);
    private static final VoxelShape SPIKE = Block.box(6.25, 4, 6.25, 9.75, 16, 9.75);
    
    private static final VoxelShape TIP_SHAPE_UP = Shapes.or(BASE, MID, TOP, SPIKE);
    private static final VoxelShape TIP_SHAPE_DOWN = ShapeUtils.mirror(Direction.Axis.Y, TIP_SHAPE_UP);
    
    public BlockAbyssalAnchoringSpike() {
        super(BlockBehaviour.Properties.of()
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .forceSolidOn()
            .instrument(NoteBlockInstrument.BELL)
            .noOcclusion()
            .sound(SoundType.AMETHYST_CLUSTER)
            .randomTicks()
            .strength(3, 10)
            .dynamicShape()
            .pushReaction(PushReaction.BLOCK)
            .isRedstoneConductor((state, level, pos) -> false));
        
        this.registerDefaultState(this.stateDefinition.any()
            .setValue(TIP_DIRECTION, Direction.UP)
            .setValue(WATERLOGGED, Boolean.FALSE));
    }
    
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TIP_DIRECTION, WATERLOGGED);
    }
    
    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        level.scheduleTick(pos, this, DELAY_BEFORE_FALLING);
    }
    
    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        
        if (direction != Direction.UP && direction != Direction.DOWN) {
            return state;
        }
        
        Direction tipDirection = state.getValue(TIP_DIRECTION);
        
        if (tipDirection == Direction.DOWN && level.getBlockTicks().hasScheduledTick(pos, this)) {
            return state;
        }
        
        if (direction == tipDirection.getOpposite() && !this.canSurvive(state, level, pos)) {
            if (tipDirection == Direction.DOWN) {
                level.scheduleTick(pos, this, DELAY_BEFORE_FALLING);
            } else {
                level.scheduleTick(pos, this, 1);
            }
        }
        
        return state;
    }
    
    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        if (state.getValue(TIP_DIRECTION) == Direction.UP) {
            entity.causeFallDamage(fallDistance + FALL_DISTANCE_OFFSET, FALL_DAMAGE_MODIFIER, level.damageSources().stalagmite());
        } else {
            super.fallOn(level, state, pos, entity, fallDistance);
        }
    }
    
    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.is(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get()) && state.getValue(TIP_DIRECTION) == Direction.UP) {
            if (!this.canSurvive(state, level, pos)) {
                level.destroyBlock(pos, true);
            }
        } else {
            spawnFallingBlock(state, level, pos);
        }
    }
    
    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        LevelAccessor levelaccessor = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        Direction direction = context.getNearestLookingVerticalDirection().getOpposite();
        
        Direction tipDirection = calculateTipDirection(levelaccessor, blockpos, direction);
        if (tipDirection == null) {
            return null;
        }
        
        boolean waterlogged = levelaccessor.getFluidState(blockpos).getType().equals(Fluids.WATER);
        return this.defaultBlockState()
            .setValue(TIP_DIRECTION, tipDirection)
            .setValue(WATERLOGGED, waterlogged);
    }
    
    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
    
    @Override
    public VoxelShape getOcclusionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return Shapes.empty();
    }
    
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = (state.getValue(TIP_DIRECTION) == Direction.DOWN) ? TIP_SHAPE_DOWN : TIP_SHAPE_UP;
        Vec3 offset = state.getOffset(level, pos);
        return shape.move(offset.x, 0.0D, offset.z);
    }
    
    @Override
    public boolean isCollisionShapeFullBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return false;
    }
    
    @Override
    public float getMaxHorizontalOffset() {
        return MAX_HORIZONTAL_OFFSET;
    }
    
    @Override
    public void onBrokenAfterFall(Level level, BlockPos pos, FallingBlockEntity fallingBlock) {
        if (!fallingBlock.isSilent()) {
            level.levelEvent(1045, pos, 0);
        }
    }
    
    @Override
    public DamageSource getFallDamageSource(Entity entity) {
        return entity.damageSources().fallingStalactite(entity);
    }
    
    private static void spawnFallingBlock(BlockState state, ServerLevel level, BlockPos pos) {
        BlockPos.MutableBlockPos mutablePos = pos.mutable();
        
        EntityAbyssalAnchoringSpikeFallingBlock fallingBlock = EntityAbyssalAnchoringSpikeFallingBlock.fall(level, mutablePos, state);
        int height = 1 + pos.getY() - mutablePos.getY();
        float damage = DAMAGE_PER_FALL_DISTANCE_AND_SIZE * (float) height;
        fallingBlock.setHurtsEntities(damage, Integer.MAX_VALUE);
    }
    
    @Nullable
    private static Direction calculateTipDirection(LevelReader level, BlockPos pos, Direction preferredDir) {
        if (isValidSpikePlacement(level, pos, preferredDir)) {
            return preferredDir;
        } else if (isValidSpikePlacement(level, pos, preferredDir.getOpposite())) {
            return preferredDir.getOpposite();
        }
        return null;
    }
    
    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return isValidSpikePlacement(level, pos, state.getValue(TIP_DIRECTION));
    }
    
    private static boolean isValidSpikePlacement(LevelReader level, BlockPos pos, Direction dir) {
        BlockPos supportPos = pos.relative(dir.getOpposite());
        BlockState supportState = level.getBlockState(supportPos);
        return supportState.isFaceSturdy(level, supportPos, dir);
    }
    
    @Override
    public boolean isPathfindable(BlockState state, BlockGetter level, BlockPos pos, PathComputationType type) {
        return false;
    }
}
