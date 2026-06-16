package net.mrqx.nfwc.mrqxextrapack.client.model;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.model.data.ModelData;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.util.ModelUtils;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
@SuppressWarnings("deprecation")
public class BakedModelNetherseaBrand implements BakedModel {
    private final TextureAtlasSprite[] variantSprites = new TextureAtlasSprite[16];
    private final BakedModel baseModel;
    private final Long2ObjectMap<Map<Direction, Map<Integer, List<BakedQuad>>>> quadCache = Long2ObjectMaps.synchronize(new Long2ObjectOpenHashMap<>());
    
    public BakedModelNetherseaBrand(BakedModel baseModel) {
        this.baseModel = baseModel;
        initSprites();
    }
    
    private void initSprites() {
        TextureAtlas atlas = Minecraft.getInstance().getModelManager()
            .getAtlas(TextureAtlas.LOCATION_BLOCKS);
        
        variantSprites[0] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_0"));
        variantSprites[1] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_1"));
        variantSprites[2] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_2"));
        variantSprites[3] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_3"));
        variantSprites[4] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_4"));
        variantSprites[5] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_5"));
        variantSprites[6] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_6"));
        variantSprites[7] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_7"));
        variantSprites[8] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_8"));
        variantSprites[9] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_9"));
        variantSprites[10] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_10"));
        variantSprites[11] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_11"));
        variantSprites[12] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_12"));
        variantSprites[13] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_13"));
        variantSprites[14] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_14"));
        variantSprites[15] = atlas.getSprite(MrqxExtraPack.prefix("block/nethersea_brands/nethersea_brand_15"));
    }
    
    private int getVariantIndex(int x, int y) {
        int xMod = x & 3;
        int yMod = y & 3;
        return ((xMod << 2) | (yMod)) & 15;
    }
    
    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side,
                                    RandomSource rand, ModelData data, @Nullable RenderType renderType) {
        BlockPos pos = data.get(ModelUtils.POS_PROPERTY);
        if (pos == null) {
            return baseModel.getQuads(state, side, rand, data, renderType);
        }
        
        int variant = 0;
        if (state != null) {
            for (Map.Entry<Direction, BooleanProperty> entry : PipeBlock.PROPERTY_BY_DIRECTION.entrySet()) {
                if (state.getValue(entry.getValue())) {
                    Direction dir = entry.getKey();
                    variant = switch (dir) {
                        case UP -> getVariantIndex(-pos.getZ(), pos.getX());
                        case DOWN -> getVariantIndex(pos.getZ(), pos.getX());
                        case NORTH -> getVariantIndex(-pos.getY(), pos.getX());
                        case SOUTH -> getVariantIndex(-pos.getY(), -pos.getX());
                        case WEST -> getVariantIndex(-pos.getY(), -pos.getZ());
                        case EAST -> getVariantIndex(-pos.getY(), pos.getZ());
                        
                    };
                    break;
                }
            }
        }
        
        long posLong = pos.asLong();
        Map<Direction, Map<Integer, List<BakedQuad>>> dirMap = quadCache.get(posLong);
        if (dirMap != null) {
            Map<Integer, List<BakedQuad>> variantMap = dirMap.get(side);
            if (variantMap != null && variantMap.containsKey(variant)) {
                return variantMap.get(variant);
            }
        }
        
        TextureAtlasSprite targetSprite = variantSprites[variant];
        if (targetSprite == null) {
            initSprites();
            targetSprite = variantSprites[variant];
        }
        
        List<BakedQuad> originalQuads = baseModel.getQuads(state, side, rand, data, renderType);
        List<BakedQuad> retexturedQuads = new ArrayList<>();
        for (BakedQuad quad : originalQuads) {
            retexturedQuads.add(retextureQuad(quad, targetSprite));
        }
        
        if (side != null) {
            quadCache
                .computeIfAbsent(posLong, k -> new EnumMap<>(Direction.class))
                .computeIfAbsent(side, k -> new Int2ObjectOpenHashMap<>(6))
                .put(variant, retexturedQuads);
        }
        
        return retexturedQuads;
    }
    
    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand) {
        return baseModel.getQuads(state, side, rand);
    }
    
    private BakedQuad retextureQuad(BakedQuad original, TextureAtlasSprite newSprite) {
        int[] vertexData = original.getVertices().clone();
        TextureAtlasSprite originalSprite = original.getSprite();
        
        final int uvOffset = 4;
        final int vertexSize = 8;
        final int size = 16;
        
        for (int i = 0; i < 4; i++) {
            int baseOffset = i * vertexSize;
            float oldU = Float.intBitsToFloat(vertexData[baseOffset + uvOffset]);
            float oldV = Float.intBitsToFloat(vertexData[baseOffset + uvOffset + 1]);
            
            float localU = (oldU - originalSprite.getU0()) / (originalSprite.getU1() - originalSprite.getU0()) * size;
            float localV = (oldV - originalSprite.getV0()) / (originalSprite.getV1() - originalSprite.getV0()) * size;
            float newU = newSprite.getU(localU);
            float newV = newSprite.getV(localV);
            
            vertexData[baseOffset + uvOffset] = Float.floatToRawIntBits(newU);
            vertexData[baseOffset + uvOffset + 1] = Float.floatToRawIntBits(newV);
        }
        
        return new BakedQuad(
            vertexData,
            original.getTintIndex(),
            original.getDirection(),
            newSprite,
            original.isShade()
        );
    }
    
    public void clearCacheForChunk(int chunkX, int chunkZ) {
        quadCache.entrySet().removeIf(entry -> {
            BlockPos pos = BlockPos.of(entry.getKey());
            return (pos.getX() >> 4) == chunkX && (pos.getZ() >> 4) == chunkZ;
        });
    }
    
    @Override
    public boolean useAmbientOcclusion() {
        return baseModel.useAmbientOcclusion();
    }
    
    @Override
    public boolean isGui3d() {
        return baseModel.isGui3d();
    }
    
    @Override
    public boolean usesBlockLight() {
        return baseModel.usesBlockLight();
    }
    
    @Override
    public boolean isCustomRenderer() {
        return baseModel.isCustomRenderer();
    }
    
    @Override
    public TextureAtlasSprite getParticleIcon() {
        return baseModel.getParticleIcon();
    }
    
    @Override
    public ItemOverrides getOverrides() {
        return baseModel.getOverrides();
    }
    
    @Override
    public ItemTransforms getTransforms() {
        return baseModel.getTransforms();
    }
}