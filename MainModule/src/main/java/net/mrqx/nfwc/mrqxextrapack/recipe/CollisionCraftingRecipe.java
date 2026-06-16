/**
 * This class is based on the original work from ProjectInfinity by codexarchonic.nekoweb.org.
 * <p>
 * Original source: <a href="https://tangled.org/codexarchonic.nekoweb.org/ProjectInfinity/tree/architectury%2F1.20">codexarchonic.nekoweb.org/ProjectInfinity</a>
 * <p>
 * License: LGPL v3.0
 *
 * @author codexarchonic.nekoweb.org
 */
package net.mrqx.nfwc.mrqxextrapack.recipe;

import com.google.gson.JsonObject;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxRecipes;

import java.util.Objects;

public abstract class CollisionCraftingRecipe implements Recipe<Container> {
    protected final Ingredient input;
    protected final ItemStack output;
    
    public CollisionCraftingRecipe(Ingredient input, ItemStack output) {
        this.input = input;
        this.output = output;
    }
    
    @Override
    public boolean matches(Container container, Level level) {
        if (level.isClientSide) {
            return false;
        }
        return input.test(container.getItem(0));
    }
    
    @Override
    public ItemStack assemble(Container container, RegistryAccess lookup) {
        return output.copy();
    }
    
    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }
    
    @Override
    public ItemStack getResultItem(RegistryAccess lookup) {
        return output.copy();
    }
    
    public Ingredient getInput() {
        return input;
    }
    
    @Override
    public boolean isSpecial() {
        return true;
    }
    
    public static class OfIridescence extends CollisionCraftingRecipe {
        public OfIridescence(Ingredient input, ItemStack output) {
            super(input, output);
        }
        
        @Override
        public ResourceLocation getId() {
            ResourceLocation id = ForgeRegistries.ITEMS.getKey(output.getItem());
            return ResourceLocation.fromNamespaceAndPath(Objects.requireNonNull(id).getNamespace(), id.getPath() + "_of_iridescence");
        }
        
        @Override
        public RecipeSerializer<?> getSerializer() {
            return MrqxRecipes.IRIDESCENCE_CRAFTING_SERIALIZER.get();
        }
        
        @Override
        public RecipeType<?> getType() {
            return MrqxRecipes.IRIDESCENCE_CRAFTING_TYPE.get();
        }
    }
    
    public static class Serializer implements RecipeSerializer<CollisionCraftingRecipe> {
        @Override
        public CollisionCraftingRecipe fromJson(ResourceLocation id, JsonObject json) {
            Ingredient input = Ingredient.fromJson(json.get("input"));
            ItemStack output = ShapedRecipe.itemStackFromJson(json.getAsJsonObject("output"));
            return new OfIridescence(input, output);
        }
        
        @Override
        public CollisionCraftingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            Ingredient input = Ingredient.fromNetwork(buf);
            ItemStack output = buf.readItem();
            return new OfIridescence(input, output);
        }
        
        @Override
        public void toNetwork(FriendlyByteBuf buf, CollisionCraftingRecipe recipe) {
            recipe.input.toNetwork(buf);
            buf.writeItem(recipe.output);
        }
    }
}
