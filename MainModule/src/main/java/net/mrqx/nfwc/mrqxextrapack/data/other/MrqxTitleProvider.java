package net.mrqx.nfwc.mrqxextrapack.data.other;

import aurilux.titles.api.Title;
import aurilux.titles.api.TitleProvider;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Rarity;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxRarities;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public class MrqxTitleProvider extends TitleProvider {
    @Nullable
    protected Consumer<Title> writer;
    
    public MrqxTitleProvider(PackOutput packOutput) {
        super(packOutput);
    }
    
    @Override
    protected void registerTitles(Consumer<Title> writer) {
        this.writer = writer;
        registerSimpleTitle(MrqxExtraPack.prefix("mrqx_sponsor"), MrqxRarities.MRQX0195);
        
        registerSimpleTitle(MrqxExtraPack.prefix("writer"), Rarity.UNCOMMON);
        registerSimpleTitle(MrqxExtraPack.prefix("ink_collector"), Rarity.EPIC);
        registerSimpleTitle(MrqxExtraPack.prefix("designer"), MrqxRarities.DESIGNER);
        
        registerSimpleTitle(MrqxExtraPack.prefix("abyss_anchor"), Rarity.UNCOMMON);
        registerSimpleTitle(MrqxExtraPack.prefix("seaborn"), Rarity.EPIC);
        registerSimpleTitle(MrqxExtraPack.prefix("we_many"), MrqxRarities.WE_MANY);
        
        registerSimpleTitle(MrqxExtraPack.prefix("giant_tumor"), Rarity.UNCOMMON);
    }
    
    protected Title register(Consumer<Title.Builder> consumer) {
        Title.Builder builder = Title.Builder.create(MrqxExtraPack.MODID);
        consumer.accept(builder);
        return builder.save(writer);
    }
    
    @CanIgnoreReturnValue
    protected Title registerSimpleTitle(ResourceLocation id, Rarity rarity) {
        return register(builder -> builder
            .id(id)
            .defaultDisplay("titles." + id.toLanguageKey() + ".defaultDisplay")
            .variantDisplay("titles." + id.toLanguageKey() + ".variantDisplay")
            .flavorText("titles." + id.toLanguageKey() + ".flavorText")
            .setPrefix()
            .rarity(rarity)
            .type(Title.AwardType.ADVANCEMENT)
        );
    }
}
