package net.mrqx.nfwc.mrqxextrapack.bladeheart.mixin;

import mods.flammpfeil.slashblade.registry.combo.ComboState;
import mods.flammpfeil.slashblade.slasharts.SlashArts;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

@Mixin(value = ComboState.class, remap = false)
public interface AccessorComboState {
    @Accessor("next")
    Function<LivingEntity, ResourceLocation> getNextFunction();
    
    @Accessor("nextOfTimeout")
    Function<LivingEntity, ResourceLocation> getNOfTimeoutFunction();
    
    @Accessor("holdAction")
    Consumer<LivingEntity> getHoldActionConsumer();
    
    @Accessor("tickAction")
    Consumer<LivingEntity> getTickActionConsumer();
    
    @Accessor("hitEffect")
    BiConsumer<LivingEntity, LivingEntity> getHitEffectBiConsumer();
    
    @Accessor("clickAction")
    Consumer<LivingEntity> getClickActionConsumer();
    
    @Accessor("releaseAction")
    BiFunction<LivingEntity, Integer, SlashArts.ArtsType> getReleaseActionBiFunction();
}
