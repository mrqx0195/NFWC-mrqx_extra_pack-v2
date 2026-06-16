package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.recipe.CollisionCraftingRecipe;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;

public final class MrqxRecipes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, MrqxExtraPack.MODID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MrqxExtraPack.MODID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = RECIPE_SERIALIZER;
    
    public static final RegistryObject<RecipeType<RecipeAbyssalAnchoringConvert>> ABYSSAL_ANCHORING_CONVERT_RECIPE_TYPE = RECIPE_TYPES
        .register("abyssal_anchoring_convert", () -> recipeType("abyssal_anchoring_convert"));
    public static final RegistryObject<RecipeAbyssalAnchoringConvert.Serializer> ABYSSAL_ANCHORING_CONVERT_RECIPE_SERIALIZER = RECIPE_SERIALIZER
        .register("abyssal_anchoring_convert", RecipeAbyssalAnchoringConvert.Serializer::new);
    
    public static final RegistryObject<RecipeType<CollisionCraftingRecipe>> IRIDESCENCE_CRAFTING_TYPE = RECIPE_TYPES
        .register("collision_iridescence", () -> recipeType("collision_iridescence"));
    public static final RegistryObject<CollisionCraftingRecipe.Serializer> IRIDESCENCE_CRAFTING_SERIALIZER = RECIPE_SERIALIZERS
        .register("collision_iridescence", CollisionCraftingRecipe.Serializer::new);
    
    private static <T extends Recipe<?>> RecipeType<T> recipeType(String name) {
        String s = MrqxExtraPack.prefix(name).toString();
        return new RecipeType<>() {
            @Override
            public String toString() {
                return s;
            }
        };
    }
}
