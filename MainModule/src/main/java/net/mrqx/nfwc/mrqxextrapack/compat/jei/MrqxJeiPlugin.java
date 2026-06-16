package net.mrqx.nfwc.mrqxextrapack.compat.jei;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import com.google.common.collect.Lists;
import com.hollingsworth.arsnouveau.setup.registry.BlockRegistry;
import io.github.lightman314.lightmanscurrency.LCTags;
import io.github.lightman314.lightmanscurrency.common.core.ModBlockEntities;
import io.github.lightman314.lightmanscurrency.common.core.ModRegistries;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.client.util.ShopTraderClientCache;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.category.AbyssalAnchoringConvertCategory;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.category.JeiShopGachaTraderCategory;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.category.JeiShopItemTraderCategory;
import net.mrqx.nfwc.mrqxextrapack.recipe.RecipeAbyssalAnchoringConvert;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxRecipes;

import java.util.List;

@JeiPlugin
public class MrqxJeiPlugin implements IModPlugin {
    public static final RecipeType<RecipeAbyssalAnchoringConvert> ABYSSAL_ANCHORING_CONVERT_JEI_TYPE = RecipeType
        .create(MrqxExtraPack.MODID, "abyssal_anchoring_convert", RecipeAbyssalAnchoringConvert.class);
    public static final RecipeType<JeiShopItemTradeData> SHOP_ITEM_TRADER_TYPE = RecipeType
        .create(MrqxExtraPack.MODID, "shop_item_trader", JeiShopItemTradeData.class);
    public static final RecipeType<JeiShopGachaTradeData> SHOP_GACHA_TRADER_TYPE = RecipeType
        .create(MrqxExtraPack.MODID, "shop_gacha_trader", JeiShopGachaTradeData.class);
    
    @Override
    public ResourceLocation getPluginUid() {
        return MrqxExtraPack.prefix(MrqxExtraPack.MODID + "_jei_plugin");
    }
    
    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(ABYSSAL_ANCHORING_CONVERT_JEI_TYPE, findRecipesByType(MrqxRecipes.ABYSSAL_ANCHORING_CONVERT_RECIPE_TYPE.get()));
        
        List<JeiShopItemTradeData> itemTrades = ShopTraderClientCache.getItemTrades();
        if (!itemTrades.isEmpty()) {
            registration.addRecipes(SHOP_ITEM_TRADER_TYPE, itemTrades);
        }
        List<JeiShopGachaTradeData> gachaTrades = ShopTraderClientCache.getGachaTrades();
        if (!gachaTrades.isEmpty()) {
            registration.addRecipes(SHOP_GACHA_TRADER_TYPE, gachaTrades);
        }
    }
    
    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalysts(ABYSSAL_ANCHORING_CONVERT_JEI_TYPE,
            MrqxItems.ABYSSAL_ANCHORING_SPIKE.get(),
            ModBlocks.ALTAR_OF_ABYSS.get().asItem(),
            BlockRegistry.ARCANE_PEDESTAL.get().asItem()
        );
        
        Lists.reverse(ModRegistries.BLOCKS.getEntries().stream().map(RegistryObject::get).toList()).forEach(block -> {
            if (ModBlockEntities.ITEM_TRADER.get().isValid(block.defaultBlockState())) {
                registration.addRecipeCatalyst(block.asItem(), SHOP_ITEM_TRADER_TYPE);
            }
        });
        Lists.reverse(ModRegistries.BLOCKS.getEntries().stream().map(RegistryObject::get).toList()).forEach(block -> {
            if (ModBlockEntities.GACHA_MACHINE.get().isValid(block.defaultBlockState())) {
                registration.addRecipeCatalyst(block.asItem(), SHOP_GACHA_TRADER_TYPE);
            }
        });
        ModRegistries.ITEMS.getEntries().stream().map(RegistryObject::getHolder).forEach(item ->
            item.ifPresent(holder -> {
                if (holder.is(LCTags.Items.COINS)) {
                    registration.addRecipeCatalyst(holder.get(), SHOP_ITEM_TRADER_TYPE);
                    registration.addRecipeCatalyst(holder.get(), SHOP_GACHA_TRADER_TYPE);
                }
            })
        );
    }
    
    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
            new AbyssalAnchoringConvertCategory(registration.getJeiHelpers().getGuiHelper()),
            new JeiShopItemTraderCategory(registration.getJeiHelpers().getGuiHelper()),
            new JeiShopGachaTraderCategory(registration.getJeiHelpers().getGuiHelper())
        );
    }
    
    private static final Minecraft MINECRAFT = Minecraft.getInstance();
    
    /**
     * This method is adapted from The-Last-Smith-Resharpened by 0999312.
     * <p>
     * Original source: <a href="https://github.com/0999312/The-Last-Smith-Resharpened/blob/main/src/main/java/cn/mmf/tls/compat/jei/JEICompat.java">0999312/The-Last-Smith-Resharpened/.../JEICompat.java</a>
     * <p>
     * License: <a href="https://github.com/0999312/The-Last-Smith-Resharpened/blob/main/LICENSE">MIT License</a>
     *
     * @author 0999312
     */
    private static <C extends Container, T extends Recipe<C>> List<T> findRecipesByType(net.minecraft.world.item.crafting.RecipeType<T> type) {
        if (MINECRAFT.level != null) {
            return MINECRAFT.level.getRecipeManager().getAllRecipesFor(type);
        }
        return List.of();
    }
}
