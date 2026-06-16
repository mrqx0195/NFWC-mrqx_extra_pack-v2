package net.mrqx.nfwc.mrqxextrapack.block;

import com.github.elenterius.biomancy.block.ownable.OwnableBlock;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.simibubi.create.foundation.block.ProperWaterloggedBlock;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.mrqx.nfwc.mrqxextrapack.block.blockentity.BlockEntityNetherseaBrand;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Function;

@SuppressWarnings("deprecation")
public class BlockNetherseaBrand extends OwnableBlock implements ProperWaterloggedBlock {
    public final MultifaceSpreader netherseaBrandSpreader = new MultifaceSpreader(new SpreaderConfig(this));
    
    public BlockNetherseaBrand(Properties properties) {
        super(properties);
        this.registerDefaultState(getDefaultMultifaceState(this.stateDefinition));
        this.shapesCache = this.getShapeForEachState(BlockNetherseaBrand::calculateMultifaceShape);
        this.canRotate = Direction.Plane.HORIZONTAL.stream().allMatch(this::isFaceSupported);
        this.canMirrorX = Direction.Plane.HORIZONTAL.stream().filter(Direction.Axis.X).filter(this::isFaceSupported).count() % 2L == 0L;
        this.canMirrorZ = Direction.Plane.HORIZONTAL.stream().filter(Direction.Axis.Z).filter(this::isFaceSupported).count() % 2L == 0L;
    }
    
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityNetherseaBrand(pos, state);
    }
    
    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return createTickerHelper(blockEntityType, MrqxBlocks.NETHERSEA_BRAND_BLOCK_ENTITY.get(), BlockEntityNetherseaBrand::tick);
    }
    
    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
    
    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return context instanceof NetherseaBrandCollisionContext
            ? state.getShape(level, pos)
            : super.getCollisionShape(state, level, pos, context);
    }
    
    public static class SpreaderConfig implements MultifaceSpreader.SpreadConfig {
        protected BlockNetherseaBrand block;
        
        public SpreaderConfig(BlockNetherseaBrand block) {
            this.block = block;
        }
        
        @Override
        @Nullable
        public BlockState getStateForPlacement(BlockState currentState, BlockGetter level, BlockPos pos, Direction lookingDirection) {
            return this.block.getStateForPlacement(currentState, level, pos, lookingDirection);
        }
        
        protected boolean stateCanBeReplaced(BlockGetter level, BlockPos pos, BlockPos spreadPos, Direction direction, BlockState state) {
            BlockState blockstate = level.getBlockState(spreadPos.relative(direction));
            if (!blockstate.is(MrqxBlocks.NETHERSEA_BRAND.get()) && !blockstate.is(Blocks.MOVING_PISTON)) {
                if (pos.distManhattan(spreadPos) == 2) {
                    BlockPos blockpos = pos.relative(direction.getOpposite());
                    if (level.getBlockState(blockpos).isFaceSturdy(level, blockpos, direction)) {
                        return false;
                    }
                }
                
                FluidState fluidstate = state.getFluidState();
                if (!fluidstate.isEmpty() && !fluidstate.is(Fluids.WATER)) {
                    return false;
                } else if (state.is(BlockTags.FIRE)) {
                    return false;
                } else {
                    return state.canBeReplaced() || state.isAir() || state.is(this.block) || state.is(Blocks.WATER) && state.getFluidState().isSource();
                }
            } else {
                return false;
            }
        }
        
        @Override
        public boolean canSpreadInto(BlockGetter level, BlockPos pos, MultifaceSpreader.SpreadPos spreadPos) {
            BlockState blockstate = level.getBlockState(spreadPos.pos());
            return this.stateCanBeReplaced(level, pos, spreadPos.pos(), spreadPos.face(), blockstate) && this.block.isValidStateForPlacement(level, blockstate, spreadPos.pos(), spreadPos.face());
        }
        
        @Override
        public boolean isOtherBlockValidAsSource(BlockState otherBlock) {
            return !otherBlock.is(MrqxBlocks.NETHERSEA_BRAND.get());
        }
        
        @SuppressWarnings("DataFlowIssue")
        @Override
        public boolean placeBlock(LevelAccessor level, MultifaceSpreader.SpreadPos pos, BlockState state, boolean markForPostprocessing) {
            boolean flag = MultifaceSpreader.SpreadConfig.super.placeBlock(level, pos, state, markForPostprocessing);
            BlockPos blockPos = pos.pos();
            if (level.getBlockEntity(blockPos) instanceof BlockEntityNetherseaBrand blockEntity) {
                Direction.stream().forEach(direction1 -> {
                    if (level.getBlockEntity(blockPos.relative(direction1)) instanceof BlockEntityNetherseaBrand blockEntity2) {
                        blockEntity.setOwner(blockEntity2.getOptionalOwnerUUID().orElse(null));
                    } else {
                        Direction.stream().forEach(direction2 -> {
                            if (level.getBlockEntity(blockPos.relative(direction1).relative(direction2)) instanceof BlockEntityNetherseaBrand blockEntity2) {
                                blockEntity.setOwner(blockEntity2.getOptionalOwnerUUID().orElse(null));
                            }
                        });
                    }
                });
            }
            return flag;
        }
    }
    
    /**
     * @see net.minecraft.world.level.block.MultifaceBlock
     */
    
    private static final VoxelShape ALL_AABB = Block.box(0, 0, 0, 16, 16, 16);
    private static final VoxelShape UP_AABB = Block.box(0, 15, 0, 16, 16, 16);
    private static final VoxelShape DOWN_AABB = Block.box(0, 0, 0, 16, 1, 16);
    private static final VoxelShape WEST_AABB = Block.box(0, 0, 0, 1, 16, 16);
    private static final VoxelShape EAST_AABB = Block.box(15, 0, 0, 16, 16, 16);
    private static final VoxelShape NORTH_AABB = Block.box(0, 0, 0, 16, 16, 1);
    private static final VoxelShape SOUTH_AABB = Block.box(0, 0, 15, 16, 16, 16);
    private static final Map<Direction, BooleanProperty> PROPERTY_BY_DIRECTION = PipeBlock.PROPERTY_BY_DIRECTION;
    private static final Map<Direction, VoxelShape> SHAPE_BY_DIRECTION = Util.make(Maps.newEnumMap(Direction.class), (map) -> {
        map.put(Direction.NORTH, NORTH_AABB);
        map.put(Direction.EAST, EAST_AABB);
        map.put(Direction.SOUTH, SOUTH_AABB);
        map.put(Direction.WEST, WEST_AABB);
        map.put(Direction.UP, UP_AABB);
        map.put(Direction.DOWN, DOWN_AABB);
    });
    protected static final Direction[] DIRECTIONS = Direction.values();
    private final ImmutableMap<BlockState, VoxelShape> shapesCache;
    private final boolean canRotate;
    private final boolean canMirrorX;
    private final boolean canMirrorZ;
    
    public static Set<Direction> availableFaces(BlockState state) {
        if (!(state.getBlock() instanceof BlockNetherseaBrand)) {
            return Set.of();
        } else {
            Set<Direction> set = EnumSet.noneOf(Direction.class);
            
            for (Direction direction : Direction.values()) {
                if (hasFace(state, direction)) {
                    set.add(direction);
                }
            }
            
            return set;
        }
    }
    
    public static Set<Direction> unpack(byte packedDirections) {
        Set<Direction> set = EnumSet.noneOf(Direction.class);
        
        for (Direction direction : Direction.values()) {
            if ((packedDirections & (byte) (1 << direction.ordinal())) > 0) {
                set.add(direction);
            }
        }
        
        return set;
    }
    
    public static byte pack(Collection<Direction> directions) {
        byte b0 = 0;
        
        for (Direction direction : directions) {
            b0 = (byte) (b0 | 1 << direction.ordinal());
        }
        
        return b0;
    }
    
    protected boolean isFaceSupported(Direction face) {
        return true;
    }
    
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        for (Direction direction : DIRECTIONS) {
            if (this.isFaceSupported(direction)) {
                builder.add(getFaceProperty(direction));
            }
        }
        builder.add(WATERLOGGED);
    }
    
    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!hasAnyFace(state)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            return hasFace(state, direction) && !canAttachTo(level, direction, neighborPos, neighborState) ? removeFace(state, getFaceProperty(direction)) : state;
        }
    }
    
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = this.shapesCache.get(state);
        return shape == null ? ALL_AABB : shape;
    }
    
    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        boolean flag = false;
        
        for (Direction direction : DIRECTIONS) {
            if (hasFace(state, direction)) {
                BlockPos blockpos = pos.relative(direction);
                if (!canAttachTo(level, direction, blockpos, level.getBlockState(blockpos))) {
                    return false;
                }
                
                flag = true;
            }
        }
        
        return flag;
    }
    
    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext useContext) {
        return !useContext.getItemInHand().is(MrqxItems.NETHERSEA_BRAND.get()) || hasAnyVacantFace(state);
    }
    
    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        BlockState blockstate = level.getBlockState(blockpos);
        return Arrays.stream(context.getNearestLookingDirections()).map(direction -> this.getStateForPlacement(blockstate, level, blockpos, direction)).filter(Objects::nonNull).findFirst().orElse(null);
    }
    
    public boolean isValidStateForPlacement(BlockGetter level, BlockState state, BlockPos pos, Direction direction) {
        boolean b = !state.is(this) || !hasFace(state, direction);
        if (this.isFaceSupported(direction) && b) {
            BlockPos blockpos = pos.relative(direction);
            return canAttachTo(level, direction, blockpos, level.getBlockState(blockpos));
        } else {
            return false;
        }
    }
    
    @Nullable
    public BlockState getStateForPlacement(BlockState currentState, BlockGetter level, BlockPos pos, Direction lookingDirection) {
        if (!this.isValidStateForPlacement(level, currentState, pos, lookingDirection)) {
            return null;
        } else {
            BlockState blockstate;
            if (currentState.is(this)) {
                blockstate = currentState;
            } else if (this.isWaterloggable() && currentState.getFluidState().isSourceOfType(Fluids.WATER)) {
                blockstate = this.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, Boolean.TRUE);
            } else {
                blockstate = this.defaultBlockState();
            }
            
            return blockstate.setValue(getFaceProperty(lookingDirection), Boolean.TRUE);
        }
    }
    
    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return !this.canRotate ? state : this.mapDirections(state, rotation::rotate);
    }
    
    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.FRONT_BACK && !this.canMirrorX) {
            return state;
        } else {
            return mirror == Mirror.LEFT_RIGHT && !this.canMirrorZ ? state : this.mapDirections(state, mirror::mirror);
        }
    }
    
    private BlockState mapDirections(BlockState state, Function<Direction, Direction> directionalFunction) {
        BlockState blockstate = state;
        
        for (Direction direction : DIRECTIONS) {
            if (this.isFaceSupported(direction)) {
                blockstate = blockstate.setValue(getFaceProperty(directionalFunction.apply(direction)), state.getValue(getFaceProperty(direction)));
            }
        }
        
        return blockstate;
    }
    
    public static boolean hasFace(BlockState state, Direction direction) {
        BooleanProperty booleanproperty = getFaceProperty(direction);
        return state.hasProperty(booleanproperty) && state.getValue(booleanproperty);
    }
    
    public static boolean canAttachTo(BlockGetter level, Direction direction, BlockPos pos, BlockState state) {
        return Block.isFaceFull(state.getBlockSupportShape(level, pos), direction.getOpposite()) || Block.isFaceFull(state.getCollisionShape(level, pos), direction.getOpposite());
    }
    
    private boolean isWaterloggable() {
        return this.stateDefinition.getProperties().contains(BlockStateProperties.WATERLOGGED);
    }
    
    private static BlockState removeFace(BlockState state, BooleanProperty faceProp) {
        BlockState blockstate = state.setValue(faceProp, Boolean.FALSE);
        return hasAnyFace(blockstate) ? blockstate : Blocks.AIR.defaultBlockState();
    }
    
    public static BooleanProperty getFaceProperty(Direction direction) {
        return PROPERTY_BY_DIRECTION.get(direction);
    }
    
    private static BlockState getDefaultMultifaceState(StateDefinition<Block, BlockState> stateDefinition) {
        BlockState blockstate = stateDefinition.any();
        
        for (BooleanProperty booleanproperty : PROPERTY_BY_DIRECTION.values()) {
            if (blockstate.hasProperty(booleanproperty)) {
                blockstate = blockstate.setValue(booleanproperty, Boolean.FALSE);
            }
        }
        
        if (blockstate.hasProperty(WATERLOGGED)) {
            blockstate = blockstate.setValue(WATERLOGGED, Boolean.FALSE);
        }
        
        return blockstate;
    }
    
    private static VoxelShape calculateMultifaceShape(BlockState state) {
        VoxelShape voxelshape = Shapes.empty();
        
        for (Direction direction : DIRECTIONS) {
            if (hasFace(state, direction)) {
                voxelshape = Shapes.or(voxelshape, SHAPE_BY_DIRECTION.get(direction));
            }
        }
        
        return voxelshape.isEmpty() ? Shapes.block() : voxelshape;
    }
    
    protected static boolean hasAnyFace(BlockState state) {
        return Arrays.stream(DIRECTIONS).anyMatch(direction -> hasFace(state, direction));
    }
    
    private static boolean hasAnyVacantFace(BlockState state) {
        return Arrays.stream(DIRECTIONS).anyMatch(direction -> !hasFace(state, direction));
    }
}
