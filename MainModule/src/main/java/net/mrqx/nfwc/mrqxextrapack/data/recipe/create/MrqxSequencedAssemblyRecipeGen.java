package net.mrqx.nfwc.mrqxextrapack.data.recipe.create;

import com.github.elenterius.biomancy.init.ModItems;
import com.hollingsworth.arsnouveau.setup.registry.ItemsRegistry;
import com.simibubi.create.AllFluids;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.fluids.potion.PotionFluid;
import com.simibubi.create.content.fluids.transfer.FillingRecipe;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import com.simibubi.create.foundation.fluid.FluidIngredient;
import dev.latvian.mods.kubejs.KubeJS;
import dev.latvian.mods.kubejs.fluid.FluidStackJS;
import io.redspace.ironsspellbooks.registries.FluidRegistry;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import io.redspace.ironsspellbooks.registries.PotionRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import net.minecraftforge.registries.RegistryObject;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.item.SimpleIncompleteItem;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.satisfy.bakery.core.registry.ObjectRegistry;

@SuppressWarnings("unused")
public class MrqxSequencedAssemblyRecipeGen extends SequencedAssemblyRecipeGen {
    public final BaseRecipeProvider.GeneratedRecipe legendaryInk = this
        .create("legendary_ink", b -> b.require(ItemRegistry.INK_EPIC.get())
            .transitionTo(MrqxItems.INCOMPLETE_LEGENDARY_INK.get())
            .addOutput(ItemRegistry.INK_LEGENDARY.get(), 0.3F)
            .addOutput(ItemRegistry.INK_EPIC.get(), 0.25F)
            .addOutput(ItemRegistry.INK_RARE.get(), 0.2F)
            .addOutput(ItemRegistry.INK_UNCOMMON.get(), 0.15F)
            .addOutput(ItemRegistry.INK_COMMON.get(), 0.1F)
            .loops(1)
            .addStep(FillingRecipe::new, builder -> builder.require(FluidIngredient.fromFluidStack(PotionFluid.of(125, PotionRegistry.INSTANT_MANA_FOUR.get(), PotionFluid.BottleType.LINGERING))))
            .addStep(DeployerApplicationRecipe::new, builder -> builder.require(ModItems.UNSTABLE_COMPOUND.get()))
            .addStep(DeployerApplicationRecipe::new, builder -> builder.require(ItemsRegistry.MANIPULATION_ESSENCE))
        );
    public final BaseRecipeProvider.GeneratedRecipe compressedBiscuit = this
        .create("compressed_biscuit", b -> b.require(AllTags.AllItemTags.FLOUR.tag)
            .transitionTo(MrqxItems.INCOMPLETE_COMPRESSED_BISCUIT.get())
            .addOutput(MrqxItems.COMPRESSED_BISCUIT.get(), 0.9F)
            .addOutput(ObjectRegistry.CHOCOLATE_COOKIE_BLOCK.get(), 0.1F)
            .loops(64)
            .addStep(FillingRecipe::new, builder -> builder.require(AllFluids.CHOCOLATE.get(), 125))
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(DeployerApplicationRecipe::new, builder -> builder.require(AllTags.AllItemTags.FLOUR.tag))
        );
    public final BaseRecipeProvider.GeneratedRecipe goldenCompressedBiscuit = this
        .create("golden_compressed_biscuit", b -> b.require(MrqxItems.COMPRESSED_BISCUIT.get())
            .transitionTo(MrqxItems.INCOMPLETE_GOLDEN_COMPRESSED_BISCUIT.get())
            .addOutput(MrqxItems.GOLDEN_COMPRESSED_BISCUIT.get(), 0.1F)
            .addOutput(MrqxItems.COMPRESSED_BISCUIT.get(), 0.9F)
            .loops(8)
            .addStep(FillingRecipe::new, builder -> builder.require(FluidStackJS.of("kubejs:molten_gold_fluid").getFluid(), 125))
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(DeployerApplicationRecipe::new, builder -> builder.require(Tags.Items.NUGGETS_GOLD))
            .addStep(PressingRecipe::new, builder -> builder)
            .addStep(PressingRecipe::new, builder -> builder)
        );
    
    public MrqxSequencedAssemblyRecipeGen(PackOutput output) {
        super(output, MrqxExtraPack.MODID);
        MrqxItems.ITEMS.getEntries().forEach(registryObject -> {
            Item item = registryObject.get();
            if (item instanceof SimpleIncompleteItem.Paper paper) {
                paperSequencedAssemblyRecipes(paper);
            }
        });
    }
    
    private void paperSequencedAssemblyRecipes(SimpleIncompleteItem.Paper paper) {
        RegistryObject<? extends Item> outputItemRegistryObject = paper.getOutputItemRegistryObject();
        ResourceLocation id = outputItemRegistryObject.getId();
        if (id != null) {
            String path = id.getPath();
            String tag = path.substring(0, path.indexOf("_"));
            if ("rib".equals(tag)) {
                // WHY??!
                tag = "bone";
            }
            String finalTag = tag;
            this.create(path, b -> b.require(ItemTags.create(KubeJS.id(finalTag)))
                .transitionTo(paper)
                .addOutput(outputItemRegistryObject.get(), 0.5F)
                .addOutput(Items.PAPER, 0.5F)
                .loops(2)
                .addStep(DeployerApplicationRecipe::new, builder -> builder.require(Items.PAPER))
                .addStep(FillingRecipe::new, builder -> builder.require(FluidRegistry.BLOOD.get(), 125))
                .addStep(PressingRecipe::new, builder -> builder)
            );
        }
    }
}
