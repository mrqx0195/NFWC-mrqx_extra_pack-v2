package net.mrqx.nfwc.mrqxextrapack.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;
import net.minecraftforge.common.crafting.conditions.NotCondition;
import net.minecraftforge.registries.ForgeRegistries;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxRecipes;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public record RecipeAbyssalAnchoringConvert(RecipeType<?> type, ResourceLocation id, String group,
                                            Ingredient ingredient, ItemStack result) implements Recipe<Container> {
    public RecipeAbyssalAnchoringConvert(ResourceLocation id, String group, Ingredient ingredient, ItemStack result) {
        this(MrqxRecipes.ABYSSAL_ANCHORING_CONVERT_RECIPE_TYPE.get(), id, group, ingredient, result);
    }
    
    @Override
    public boolean matches(Container pInv, Level pLevel) {
        return this.ingredient.test(pInv.getItem(0));
    }
    
    @Override
    public ItemStack assemble(Container pContainer, RegistryAccess pRegistryAccess) {
        return this.result.copy();
    }
    
    @Override
    public boolean canCraftInDimensions(int pWidth, int pHeight) {
        return true;
    }
    
    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> nonnulllist = NonNullList.create();
        nonnulllist.add(this.ingredient);
        return nonnulllist;
    }
    
    @Override
    public ItemStack getResultItem(RegistryAccess pRegistryAccess) {
        return this.getResultItem();
    }
    
    public ItemStack getResultItem() {
        return this.result;
    }
    
    @Override
    public String getGroup() {
        return this.group;
    }
    
    @Override
    public ResourceLocation getId() {
        return this.id;
    }
    
    @Override
    public RecipeSerializer<?> getSerializer() {
        return MrqxRecipes.ABYSSAL_ANCHORING_CONVERT_RECIPE_SERIALIZER.get();
    }
    
    @Override
    public RecipeType<?> getType() {
        return this.type;
    }
    
    public static class Builder implements RecipeBuilder {
        private final Item result;
        private final Ingredient ingredient;
        @Nullable
        private String group;
        private final List<ICondition> recipeConditions;
        private final Serializer serializer;
        
        public Builder(ItemLike result, Ingredient ingredient) {
            this.result = result.asItem();
            this.ingredient = ingredient;
            this.recipeConditions = new ArrayList<>();
            this.serializer = MrqxRecipes.ABYSSAL_ANCHORING_CONVERT_RECIPE_SERIALIZER.get();
        }
        
        public static Builder create(ItemLike result, Ingredient ingredient) {
            return new Builder(result, ingredient);
        }
        
        @Override
        public Builder unlockedBy(String pCriterionName, CriterionTriggerInstance pCriterionTrigger) {
            return this;
        }
        
        @Override
        public Builder group(@Nullable String pGroupName) {
            this.group = pGroupName;
            return this;
        }
        
        @Override
        public Item getResult() {
            return this.result;
        }
        
        @Override
        public void save(Consumer<FinishedRecipe> pFinishedRecipeConsumer) {
            this.save(pFinishedRecipeConsumer, getDefaultRecipeId(this.getResult()));
        }
        
        public void saveWithNamespace(Consumer<FinishedRecipe> pFinishedRecipeConsumer, String namespace) {
            this.save(pFinishedRecipeConsumer, ResourceLocation.fromNamespaceAndPath(namespace, getDefaultRecipeId(this.getResult()).getPath()));
        }
        
        @Override
        public void save(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ResourceLocation pRecipeId) {
            pFinishedRecipeConsumer.accept(new Builder.Result(pRecipeId, this.group == null ? "" : this.group, this.ingredient, this.result, this.recipeConditions, this.serializer));
        }
        
        public Builder whenModLoaded(String modid) {
            return withCondition(new ModLoadedCondition(modid));
        }
        
        public Builder whenModMissing(String modid) {
            return withCondition(new NotCondition(new ModLoadedCondition(modid)));
        }
        
        public Builder withCondition(ICondition condition) {
            recipeConditions.add(condition);
            return this;
        }
        
        public static ResourceLocation getDefaultRecipeId(ItemLike pItemLike) {
            return Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(pItemLike.asItem())).withPrefix("abyssal_anchoring_convert/");
        }
        
        record Result(ResourceLocation id, String group, Ingredient ingredient, Item result,
                      List<ICondition> recipeConditions, Serializer serializer) implements FinishedRecipe {
            
            @Override
            public void serializeRecipeData(JsonObject pJson) {
                if (!this.group.isEmpty()) {
                    pJson.addProperty("group", this.group);
                }
                pJson.add("ingredient", this.ingredient.toJson());
                pJson.addProperty("result", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(this.result)).toString());
                if (recipeConditions.isEmpty()) {
                    return;
                }
                JsonArray conditions = new JsonArray();
                recipeConditions.forEach(c -> conditions.add(CraftingHelper.serialize(c)));
                pJson.add("conditions", conditions);
            }
            
            @Override
            public RecipeSerializer<?> getType() {
                return this.serializer;
            }
            
            @Override
            public ResourceLocation getId() {
                return this.id;
            }
            
            @Override
            @Nullable
            public JsonObject serializeAdvancement() {
                return null;
            }
            
            @Override
            @Nullable
            public ResourceLocation getAdvancementId() {
                return null;
            }
        }
    }
    
    public static class Serializer implements RecipeSerializer<RecipeAbyssalAnchoringConvert> {
        private final CookieBaker<RecipeAbyssalAnchoringConvert> factory;
        
        public Serializer(CookieBaker<RecipeAbyssalAnchoringConvert> pFactory) {
            this.factory = pFactory;
        }
        
        public Serializer() {
            this(RecipeAbyssalAnchoringConvert::new);
        }
        
        @Override
        public RecipeAbyssalAnchoringConvert fromJson(ResourceLocation pRecipeId, JsonObject pJson) {
            String s = GsonHelper.getAsString(pJson, "group", "");
            JsonElement jsonelement = GsonHelper.isArrayNode(pJson, "ingredient") ? GsonHelper.getAsJsonArray(pJson, "ingredient") : GsonHelper.getAsJsonObject(pJson, "ingredient");
            Ingredient ingredient = Ingredient.fromJson(jsonelement, false);
            if (!pJson.has("result")) {
                throw new com.google.gson.JsonSyntaxException("Missing result, expected to find a string or object");
            }
            ItemStack itemstack;
            if (pJson.get("result").isJsonObject()) {
                itemstack = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(pJson, "result"));
            } else {
                String s1 = GsonHelper.getAsString(pJson, "result");
                ResourceLocation resourcelocation = ResourceLocation.parse(s1);
                itemstack = new ItemStack(ForgeRegistries.ITEMS.getDelegate(resourcelocation).orElseThrow(() -> new IllegalStateException("Item: " + s1 + " does not exist")));
            }
            return this.factory.create(pRecipeId, s, ingredient, itemstack);
        }
        
        @Override
        public RecipeAbyssalAnchoringConvert fromNetwork(ResourceLocation pRecipeId, FriendlyByteBuf pBuffer) {
            String s = pBuffer.readUtf();
            Ingredient ingredient = Ingredient.fromNetwork(pBuffer);
            ItemStack itemstack = pBuffer.readItem();
            return this.factory.create(pRecipeId, s, ingredient, itemstack);
        }
        
        @Override
        public void toNetwork(FriendlyByteBuf pBuffer, RecipeAbyssalAnchoringConvert pRecipe) {
            pBuffer.writeUtf(pRecipe.group());
            pRecipe.ingredient().toNetwork(pBuffer);
            pBuffer.writeItem(pRecipe.result());
        }
        
        public interface CookieBaker<T extends RecipeAbyssalAnchoringConvert> {
            T create(ResourceLocation pId, String pGroup, Ingredient pIngredient, ItemStack pResult);
        }
    }
}
