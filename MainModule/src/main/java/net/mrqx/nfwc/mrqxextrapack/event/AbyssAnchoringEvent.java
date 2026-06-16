package net.mrqx.nfwc.mrqxextrapack.event;

import com.github.L_Ender.cataclysm.blockentities.AltarOfAbyss_Block_Entity;
import com.hollingsworth.arsnouveau.common.block.tile.ArcanePedestalTile;
import com.mojang.datafixers.util.Pair;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import net.mrqx.nfwc.mrqxextrapack.entity.EntityAbyssalAnchoringSpikeFallingBlock;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;

import java.util.Set;

@Cancelable
public class AbyssAnchoringEvent extends Event {
    private final EntityAbyssalAnchoringSpikeFallingBlock spikeFallingBlock;
    private final AltarOfAbyss_Block_Entity altarOfAbyss;
    private final Set<ArcanePedestalTile> pedestalTileSet;
    private final Set<Pair<ArcanePedestalTile, RecipeAbyssalAnchoringConvert>> tileAndRecipePairSet;
    private double baseChance;
    
    public AbyssAnchoringEvent(EntityAbyssalAnchoringSpikeFallingBlock spikeFallingBlock, AltarOfAbyss_Block_Entity altarOfAbyss,
                               Set<ArcanePedestalTile> pedestalTileSet, Set<Pair<ArcanePedestalTile, RecipeAbyssalAnchoringConvert>> tileAndRecipePairSet,
                               double baseChance
    ) {
        this.spikeFallingBlock = spikeFallingBlock;
        this.altarOfAbyss = altarOfAbyss;
        this.pedestalTileSet = pedestalTileSet;
        this.tileAndRecipePairSet = tileAndRecipePairSet;
        this.baseChance = baseChance;
    }
    
    public EntityAbyssalAnchoringSpikeFallingBlock getSpikeFallingBlock() {
        return spikeFallingBlock;
    }
    
    public AltarOfAbyss_Block_Entity getAltarOfAbyss() {
        return altarOfAbyss;
    }
    
    public Set<ArcanePedestalTile> getPedestalTileSet() {
        return pedestalTileSet;
    }
    
    public Set<Pair<ArcanePedestalTile, RecipeAbyssalAnchoringConvert>> getTileAndRecipePairSet() {
        return tileAndRecipePairSet;
    }
    
    public double getBaseChance() {
        return baseChance;
    }
    
    public void setBaseChance(double baseChance) {
        this.baseChance = baseChance;
    }
}
