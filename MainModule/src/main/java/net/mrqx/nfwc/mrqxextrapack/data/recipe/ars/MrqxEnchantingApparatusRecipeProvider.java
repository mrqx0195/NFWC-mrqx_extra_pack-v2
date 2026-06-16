package net.mrqx.nfwc.mrqxextrapack.data.recipe.ars;

import com.hollingsworth.arsnouveau.api.enchanting_apparatus.EnchantingApparatusRecipe;
import com.hollingsworth.arsnouveau.common.datagen.ApparatusRecipeBuilder;
import com.hollingsworth.arsnouveau.common.datagen.SimpleDataProvider;
import com.hollingsworth.arsnouveau.setup.registry.RegistryHelper;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MrqxEnchantingApparatusRecipeProvider extends SimpleDataProvider {
    public final List<EnchantingApparatusRecipe> recipes = new ArrayList<>();
    
    public MrqxEnchantingApparatusRecipeProvider(DataGenerator generatorIn) {
        super(generatorIn);
    }
    
    @Override
    public void collectJsons(CachedOutput pOutput) {
        this.collectRecipes();
        
        for (EnchantingApparatusRecipe recipe : this.recipes) {
            this.saveStable(pOutput, recipe.asRecipe(), getRecipePath(this.output, recipe.getId().getPath()));
        }
    }
    
    public ApparatusRecipeBuilder builder() {
        return ApparatusRecipeBuilder.builder();
    }
    
    public void addRecipe(EnchantingApparatusRecipe recipe) {
        this.recipes.add(recipe);
    }
    
    public void collectRecipes() {
        this.addRecipe(this.builder().withResult(MrqxItems.ARCANE_QUILL_PEN)
            .withReagent(MrqxItems.ENCHANTED_QUILL_PEN)
            .withPedestalItem(4, ItemRegistry.ARCANE_ESSENCE)
            .withPedestalItem(2, Ingredient.of(Tags.Items.DUSTS_GLOWSTONE))
            .withPedestalItem(2, Ingredient.of(Tags.Items.DUSTS_REDSTONE)).build());
        
    }
    
    protected static Path getRecipePath(Path pathIn, Item item) {
        return getRecipePath(pathIn, RegistryHelper.getRegistryName(item).getPath());
    }
    
    protected static Path getRecipePath(Path pathIn, String str) {
        return pathIn.resolve("data/mrqx_extra_pack/recipes/enchanting_apparatus/" + str + ".json");
    }
    
    @Override
    public String getName() {
        return "MrqxEnchantingApparatusRecipeProvider";
    }
}
