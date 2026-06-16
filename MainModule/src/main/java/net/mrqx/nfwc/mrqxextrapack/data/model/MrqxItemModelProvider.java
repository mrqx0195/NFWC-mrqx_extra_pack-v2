package net.mrqx.nfwc.mrqxextrapack.data.model;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.DynamicFluidContainerModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.client.ClientHandler;
import net.mrqx.nfwc.mrqxextrapack.fluid.FluidIridescence;
import net.mrqx.nfwc.mrqxextrapack.item.BaseOrganItem;
import net.mrqx.nfwc.mrqxextrapack.item.ISimpleModelItem;
import net.mrqx.nfwc.mrqxextrapack.item.SimpleIncompleteItem;
import net.mrqx.nfwc.mrqxextrapack.organ.OrganRegistry;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxFluids;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;

import java.util.Objects;

public class MrqxItemModelProvider<T extends Item & ISimpleModelItem> extends ItemModelProvider {
    public MrqxItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MrqxExtraPack.MODID, existingFileHelper);
    }
    
    @SuppressWarnings("DataFlowIssue")
    @Override
    protected void registerModels() {
        MrqxItems.ITEMS.getEntries().stream().map(RegistryObject::get).forEach(item -> {
            if (item instanceof ISimpleModelItem) {
                if (item instanceof BaseOrganItem organItem) {
                    if (organItem.dataGenUseCommonItemModel()) {
                        basicOrganItem(item);
                    }
                } else {
                    //noinspection unchecked
                    basicSimpleModelItem((T) item);
                }
            } else if (item instanceof SimpleIncompleteItem simpleIncompleteItem) {
                basicSimpleIncompleteItem(simpleIncompleteItem);
            }
        });
        MrqxFluids.FLUIDS.getEntries().stream().map(RegistryObject::get).forEach(fluid -> {
            if (fluid.isSource(null) && fluid instanceof ForgeFlowingFluid forgeFlowingFluid && !(fluid instanceof FluidIridescence)) {
                fluidBucketModel(forgeFlowingFluid);
            }
        });
        
        ItemModelBuilder netherseaBrandModelBuilder = this.getBuilder(MrqxExtraPack.MODID + ":nethersea_brand")
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", ResourceLocation.fromNamespaceAndPath(MrqxExtraPack.MODID, "block/nethersea_brands/nethersea_brand_0"));
        for (int i = 0; i < 16; i++) {
            String path = MrqxExtraPack.MODID + ":item/nethersea_brands/nethersea_brand_" + i;
            this.getBuilder(path)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(MrqxExtraPack.MODID, "block/nethersea_brands/nethersea_brand_" + i));
            netherseaBrandModelBuilder.override()
                .model(new ModelFile.UncheckedModelFile(ResourceLocation.tryParse(path)))
                .predicate(ClientHandler.MODEL_PREDICATE_TYPE, i);
        }
    }
    
    @CanIgnoreReturnValue
    public ItemModelBuilder fluidBucketModel(ForgeFlowingFluid fluid) {
        return this
            .getBuilder(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(fluid.getBucket())).toString())
            .parent(new ModelFile.UncheckedModelFile(ResourceLocation.fromNamespaceAndPath("forge", "item/bucket")))
            .customLoader(DynamicFluidContainerModelBuilder::begin).fluid(fluid.getSource()).end();
    }
    
    @CanIgnoreReturnValue
    public ItemModelBuilder basicSimpleIncompleteItem(SimpleIncompleteItem simpleIncompleteItem) {
        ResourceLocation resourceLocation = simpleIncompleteItem.getOutputItemRegistryObject().getId();
        return this
            .getBuilder(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(simpleIncompleteItem)).toString())
            .parent(new ModelFile.UncheckedModelFile(Objects.requireNonNull(resourceLocation).withPrefix("item/")));
    }
    
    @CanIgnoreReturnValue
    public ItemModelBuilder basicSimpleModelItem(T item) {
        ResourceLocation resourceLocation = Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item));
        return this
            .getBuilder(resourceLocation.toString())
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", ResourceLocation.fromNamespaceAndPath(resourceLocation.getNamespace(),
                item.getTexturePathPrefix() + resourceLocation.getPath()));
    }
    
    @CanIgnoreReturnValue
    public ItemModelBuilder basicOrganItem(Item item) {
        return this
            .basicOrganItem(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item)));
    }
    
    public ItemModelBuilder basicOrganItem(ResourceLocation item) {
        return this
            .getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile("item/generated"))
            .texture("layer0", ResourceLocation.fromNamespaceAndPath(item.getNamespace(),
                "item/" + OrganRegistry.get().get(item.toString()).getTexturePathPrefix() + item.getPath()));
    }
    
    @CanIgnoreReturnValue
    public ItemModelBuilder swordItem(Item item) {
        return this
            .swordItem(Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item)));
    }
    
    public ItemModelBuilder swordItem(ResourceLocation item) {
        return this
            .getBuilder(item.toString())
            .parent(new ModelFile.UncheckedModelFile("item/handheld"))
            .texture("layer0", ResourceLocation.fromNamespaceAndPath(item.getNamespace(), "item/" + item.getPath()));
    }
}
