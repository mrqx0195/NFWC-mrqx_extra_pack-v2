package net.mrqx.nfwc.mrqxextrapack.data.recipe;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import com.github.L_Ender.cataclysm.init.ModItems;
import com.hollingsworth.arsnouveau.api.registry.PerkRegistry;
import com.hollingsworth.arsnouveau.common.perk.DepthsPerk;
import com.hollingsworth.arsnouveau.setup.registry.ItemsRegistry;
import dev.latvian.mods.kubejs.item.ItemStackJS;
import dev.latvian.mods.kubejs.item.ingredient.IngredientJS;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.Tags;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxItemTags;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxBlocks;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.satisfy.bakery.core.registry.ObjectRegistry;

import java.util.function.Consumer;

@SuppressWarnings("DataFlowIssue")
public class MrqxRecipeProvider extends RecipeProvider {
    public MrqxRecipeProvider(PackOutput output) {
        super(output);
    }
    
    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
        paperOrgans(writer);
        abyssalAnchoringConvert(writer);
        qolRecipes(writer);
    }
    
    private static void qolRecipes(Consumer<FinishedRecipe> writer) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ItemStackJS.of("kubejs:organ_purification_tank").getItem())
            .requires(ObjectRegistry.JAR.get())
            .requires(com.github.elenterius.biomancy.init.ModItems.HEALING_ADDITIVE.get())
            .requires(com.github.elenterius.biomancy.init.ModItems.HEALING_ADDITIVE.get())
            .unlockedBy(getHasName(ObjectRegistry.JAR.get()), has(ObjectRegistry.JAR.get())).save(writer);
    }
    
    private static void abyssalAnchoringConvert(Consumer<FinishedRecipe> writer) {
        RecipeAbyssalAnchoringConvert.Builder.create(ModItems.ABYSSAL_SACRIFICE.get(), IngredientJS.of("kubejs:heart"))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ItemStackJS.of("kubejs:leviathan_rib").getItem(), IngredientJS.of("kubejs:rib"))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(MrqxBlocks.NETHERSEA_BRAND.get(), Ingredient.of(Items.SCULK_VEIN))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(PerkRegistry.getPerkItemMap().get(DepthsPerk.INSTANCE.getRegistryName()), Ingredient.of(ItemsRegistry.BLANK_THREAD))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ModItems.ABYSS_EYE.get(), Ingredient.of(Items.ENDER_EYE))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ModItems.AMETHYST_CRAB_MEAT.get(), Ingredient.of(ModItems.BLESSED_AMETHYST_CRAB_MEAT.get()))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ModBlocks.ABYSSAL_EGG.get(), Ingredient.of(Items.DRAGON_EGG))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ModItems.TIDAL_CLAWS.get(), Ingredient.of(com.github.elenterius.biomancy.init.ModItems.RAVENOUS_CLAWS.get()))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
        RecipeAbyssalAnchoringConvert.Builder.create(ModItems.MUSIC_DISC_THE_LEVIATHAN.get(), Ingredient.of(ItemTags.MUSIC_DISCS))
            .saveWithNamespace(writer, MrqxExtraPack.MODID);
    }
    
    private static void paperOrgans(Consumer<FinishedRecipe> writer) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, MrqxItems.QUILL_PEN.get())
            .requires(Tags.Items.FEATHERS)
            .requires(Items.INK_SAC)
            .requires(ItemsRegistry.AIR_ESSENCE)
            .unlockedBy(getHasName(ItemsRegistry.AIR_ESSENCE), has(ItemsRegistry.AIR_ESSENCE)).save(writer);
        
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, MrqxItems.DIVINE_PEN.get())
            .requires(MrqxItemTags.DIVINE_PEN)
            .unlockedBy(getHasName(MrqxItems.DIVINE_PEN.get()), has(MrqxItems.DIVINE_PEN.get())).save(writer);
        
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MrqxItems.DESIGNER_INJECTION.get())
            .pattern("CAU")
            .pattern("RPE")
            .pattern("LBL")
            .define('A', MrqxItems.QUILL_PEN.get())
            .define('C', ItemRegistry.INK_COMMON.get())
            .define('U', ItemRegistry.INK_UNCOMMON.get())
            .define('R', ItemRegistry.INK_RARE.get())
            .define('E', ItemRegistry.INK_EPIC.get())
            .define('L', ItemRegistry.INK_LEGENDARY.get())
            .define('B', ItemRegistry.DIVINE_SOULSHARD.get())
            .define('P', IngredientJS.of("kubejs:player_27_injection"))
            .unlockedBy(getHasName(MrqxItems.DIVINE_PEN.get()), has(MrqxItems.DIVINE_PEN.get())).save(writer, MrqxItems.DESIGNER_INJECTION.getId().withSuffix("_manual_only"));
        
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, MrqxItems.DIVINE_PEN_MAGIC.get())
            .pattern("ABA")
            .pattern("BCB")
            .pattern("ABA")
            .define('A', ItemRegistry.ARCANE_ESSENCE.get())
            .define('B', ItemRegistry.CINDER_ESSENCE.get())
            .define('C', MrqxItems.DIVINE_PEN.get())
            .unlockedBy(getHasName(MrqxItems.DIVINE_PEN.get()), has(MrqxItems.DIVINE_PEN.get())).save(writer);
    }
}
