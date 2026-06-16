package net.mrqx.nfwc.mrqxextrapack.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxRarities;
import net.mrqx.nfwc.mrqxextrapack.item.*;
import net.mrqx.nfwc.mrqxextrapack.organ.paper.OrganDivinePen;
import net.mrqx.nfwc.mrqxextrapack.organ.paper.OrganQuillPen;

public final class MrqxItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MrqxExtraPack.MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MrqxExtraPack.MODID);
    
    /**
     * —————————— 纸器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> APPENDIX_PAPER = ITEMS.register("appendix_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> HEART_PAPER = ITEMS.register("heart_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> INTESTINE_PAPER = ITEMS.register("intestine_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> KIDNEY_PAPER = ITEMS.register("kidney_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LIVER_PAPER = ITEMS.register("liver_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LUNG_PAPER = ITEMS.register("lung_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> MUSCLE_PAPER = ITEMS.register("muscle_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> RIB_PAPER = ITEMS.register("rib_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPINE_PAPER = ITEMS.register("spine_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPLEEN_PAPER = ITEMS.register("spleen_paper", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> STOMACH_PAPER = ITEMS.register("stomach_paper", BaseOrganItem::new);
    
    public static final RegistryObject<BaseOrganItem> APPENDIX_PAPER_WRITTEN = ITEMS.register("appendix_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> HEART_PAPER_WRITTEN = ITEMS.register("heart_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> INTESTINE_PAPER_WRITTEN = ITEMS.register("intestine_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> KIDNEY_PAPER_WRITTEN = ITEMS.register("kidney_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LIVER_PAPER_WRITTEN = ITEMS.register("liver_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LUNG_PAPER_WRITTEN = ITEMS.register("lung_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> MUSCLE_PAPER_WRITTEN = ITEMS.register("muscle_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> RIB_PAPER_WRITTEN = ITEMS.register("rib_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPINE_PAPER_WRITTEN = ITEMS.register("spine_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPLEEN_PAPER_WRITTEN = ITEMS.register("spleen_paper_written", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> STOMACH_PAPER_WRITTEN = ITEMS.register("stomach_paper_written", BaseOrganItem::new);
    
    public static final RegistryObject<BaseOrganItem> QUILL_PEN = ITEMS.register("quill_pen", () -> new BaseOrganItem(new BaseOrganItem.Properties().rarity(Rarity.COMMON).durability(OrganQuillPen.LOSE_COLOR_CHALLENGE_DURATION)) {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return this.getMaxStackSize(stack) == 1;
        }
        
        @Override
        @SuppressWarnings("deprecation")
        public int getEnchantmentValue() {
            return 28;
        }
        
        @Override
        public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
            return true;
        }
    });
    public static final RegistryObject<BaseOrganItem> ENCHANTED_QUILL_PEN = ITEMS.register("enchanted_quill_pen", () -> new BaseOrganItem() {
        @Override
        public boolean isFoil(ItemStack stack) {
            return true;
        }
    });
    public static final RegistryObject<BaseOrganItem> ARCANE_QUILL_PEN = ITEMS.register("arcane_quill_pen", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> PAPER_INK = ITEMS.register("paper_ink", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> DIVINE_PEN = ITEMS.register("divine_pen", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    public static final RegistryObject<BaseOrganItem> DIVINE_PEN_MAGIC = ITEMS.register("divine_pen_magic", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    public static final RegistryObject<BaseOrganItem> DIVINE_PEN_ROSE = ITEMS.register("divine_pen_rose", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    public static final RegistryObject<BaseOrganItem> DIVINE_PEN_GULA = ITEMS.register("divine_pen_gula", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    public static final RegistryObject<BaseOrganItem> DIVINE_PEN_CHAOS = ITEMS.register("divine_pen_chaos", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    /**
     * —————————— 深海器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> APPENDIX_ASSIMILATION_MUTATION = ITEMS.register("appendix_assimilation_mutation", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> HEART_TIDAL_ELEGY = ITEMS.register("heart_tidal_elegy", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> INTESTINE_SURVIVAL_OF_THE_FITTEST = ITEMS.register("intestine_survival_of_the_fittest", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> KIDNEY_MOON_IN_THE_WATER = ITEMS.register("kidney_moon_in_the_water", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LIVER_TIDE_OBSERVATION = ITEMS.register("liver_tide_observation", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> LUNG_THE_TIDE_SURGES_THE_TIDE_RECEDES = ITEMS.register("lung_the_tide_surges_the_tide_recedes", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> MUSCLE_BONE_FRACTURE = ITEMS.register("muscle_bone_fracture", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> PANCREAS_GROUP_HUNTING = ITEMS.register("pancreas_group_hunting", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> RIB_THE_PRESSURE_TO_SURVIVE = ITEMS.register("rib_the_pressure_to_survive", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPINE_ABYSSAL_INTUITION = ITEMS.register("spine_abyssal_intuition", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> SPLEEN_ADHERING_TO_NATURE = ITEMS.register("spleen_adhering_to_nature", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> STOMACH_ABYSSAL_PREDATOR = ITEMS.register("stomach_abyssal_predator", BaseOrganItem::new);
    /**
     * —————————— 食物器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> COMPRESSED_BISCUIT = ITEMS.register("compressed_biscuit", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> GOLDEN_COMPRESSED_BISCUIT = ITEMS.register("golden_compressed_biscuit", BaseOrganItem::new);
    /**
     * —————————— 感染器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> MALIGNANT_TUMOR = ITEMS.register("malignant_tumor", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> ACTIVATED_GIANT_TUMOR = ITEMS.register("activated_giant_tumor", BaseOrganItem::new);
    /**
     * —————————— 赞助者器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> PROFOUND_MAGIC_HEART = ITEMS.register("profound_magic_heart", BaseOrganItem::new);
    /**
     * —————————— 其他散件器官 ——————————
     */
    public static final RegistryObject<BaseOrganItem> MRQX0195 = ITEMS.register("mrqx0195", () -> new BaseOrganItem(new Item.Properties().rarity(MrqxRarities.MRQX0195).stacksTo(1)));
    public static final RegistryObject<BaseOrganItem> GOLDEN_LIBRA = ITEMS.register("golden_libra", BaseOrganItem::new);
    public static final RegistryObject<BaseOrganItem> MINI_END_CRYSTAL = ITEMS.register("mini_end_crystal", BaseOrganItem::new);
    
    /**
     * —————————— 胸腔注射器 ——————————
     */
    public static final RegistryObject<ItemInjection> DESIGNER_INJECTION = ITEMS.register("designer_injection", () -> new ItemInjection(OrganDivinePen.DESIGNER_CC_INV_TYPE, new Item.Properties().rarity(MrqxRarities.DESIGNER).stacksTo(1)));
    
    /**
     * —————————— 其他物品 ——————————
     */
    public static final RegistryObject<BucketItem> UNSTABLE_NUTRIENTS_BUCKET = ITEMS.register("unstable_nutrients_bucket", () -> new BucketItem(MrqxFluids.UNSTABLE_NUTRIENTS, new Item.Properties().craftRemainder(Items.BUCKET).rarity(Rarity.COMMON).stacksTo(1)));
    /**
     * —————————— 其他物品 ——————————
     */
    public static final RegistryObject<BucketItem> HEALING_ADDITIVE_BUCKET = ITEMS.register("healing_additive_bucket", () -> new BucketItem(MrqxFluids.HEALING_ADDITIVE, new Item.Properties().craftRemainder(Items.BUCKET).rarity(Rarity.COMMON).stacksTo(1)));
    
    /**
     * —————————— 方块物品 ——————————
     */
    public static final RegistryObject<BlockItem> ABYSSAL_ANCHORING_SPIKE = ITEMS.register("abyssal_anchoring_spike",
        () -> new BlockItem(MrqxBlocks.ABYSSAL_ANCHORING_SPIKE.get(), new Item.Properties().rarity(Rarity.RARE)));
    public static final RegistryObject<BlockItem> NETHERSEA_BRAND = ITEMS.register("nethersea_brand",
        () -> new BlockItem(MrqxBlocks.NETHERSEA_BRAND.get(), new Item.Properties().rarity(MrqxRarities.WE_MANY)));
    
    /**
     * —————————— 虹彩物品 ——————————
     */
    public static final RegistryObject<BucketItem> IRIDESCENCE_BUCKET = ITEMS.register("iridescence_bucket",
        () -> new BucketItem(MrqxFluids.IRIDESCENCE_STILL,
            new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final RegistryObject<BlockItem> IRIDESCENT_WOOL = ITEMS.register("iridescent_wool",
        () -> new BlockItem(MrqxBlocks.IRIDESCENT_WOOL.get(), new Item.Properties()));
    public static final RegistryObject<BlockItem> IRIDESCENT_CARPET = ITEMS.register("iridescent_carpet",
        () -> new BlockItem(MrqxBlocks.IRIDESCENT_CARPET.get(), new Item.Properties()));
    public static final RegistryObject<Item> IRIDESCENT_STAR = ITEMS.register("iridescent_star",
        () -> new Item(new Item.Properties()) {
            @Override
            public boolean isFoil(ItemStack stack) {
                return true;
            }
        });
    public static final RegistryObject<ItemIridescentPotion> IRIDESCENT_POTION = ITEMS.register("iridescent_potion",
        () -> new ItemIridescentPotion(new Item.Properties()));
    
    /**
     * —————————— 序列组装中间产物 ——————————
     */
    public static final RegistryObject<BaseItem.SimpleModel> INCOMPLETE_LEGENDARY_INK = ITEMS.register("incomplete_legendary_ink", BaseItem.SimpleModel::new);
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_APPENDIX_PAPER = ITEMS.register("incomplete_appendix_paper", () -> new SimpleIncompleteItem.Paper(APPENDIX_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_HEART_PAPER = ITEMS.register("incomplete_heart_paper", () -> new SimpleIncompleteItem.Paper(HEART_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_INTESTINE_PAPER = ITEMS.register("incomplete_intestine_paper", () -> new SimpleIncompleteItem.Paper(INTESTINE_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_KIDNEY_PAPER = ITEMS.register("incomplete_kidney_paper", () -> new SimpleIncompleteItem.Paper(KIDNEY_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_LIVER_PAPER = ITEMS.register("incomplete_liver_paper", () -> new SimpleIncompleteItem.Paper(LIVER_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_LUNG_PAPER = ITEMS.register("incomplete_lung_paper", () -> new SimpleIncompleteItem.Paper(LUNG_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_MUSCLE_PAPER = ITEMS.register("incomplete_muscle_paper", () -> new SimpleIncompleteItem.Paper(MUSCLE_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_RIB_PAPER = ITEMS.register("incomplete_rib_paper", () -> new SimpleIncompleteItem.Paper(RIB_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_SPINE_PAPER = ITEMS.register("incomplete_spine_paper", () -> new SimpleIncompleteItem.Paper(SPINE_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_SPLEEN_PAPER = ITEMS.register("incomplete_spleen_paper", () -> new SimpleIncompleteItem.Paper(SPLEEN_PAPER));
    public static final RegistryObject<SimpleIncompleteItem.Paper> INCOMPLETE_STOMACH_PAPER = ITEMS.register("incomplete_stomach_paper", () -> new SimpleIncompleteItem.Paper(STOMACH_PAPER));
    public static final RegistryObject<SimpleIncompleteItem> INCOMPLETE_COMPRESSED_BISCUIT = ITEMS.register("incomplete_compressed_biscuit", () -> new SimpleIncompleteItem(COMPRESSED_BISCUIT));
    public static final RegistryObject<SimpleIncompleteItem> INCOMPLETE_GOLDEN_COMPRESSED_BISCUIT = ITEMS.register("incomplete_golden_compressed_biscuit", () -> new SimpleIncompleteItem(GOLDEN_COMPRESSED_BISCUIT));
    
    
    public static final RegistryObject<CreativeModeTab> MRQX_GROUP = CREATIVE_MODE_TABS.register("mrqx_extra_pack", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.mrqx_extra_pack")).icon(() -> DIVINE_PEN.get().getDefaultInstance())
        .displayItems((features, output) -> ITEMS.getEntries().forEach(item -> {
            if (item.getId() != null && !item.getId().getPath().startsWith("incomplete_")) {
                output.accept(item.get());
            }
        })).build());
}
