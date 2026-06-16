package net.mrqx.nfwc.mrqxextrapack.mixin.titles;

import aurilux.titles.api.Title;
import aurilux.titles.common.core.TitleRegistry;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TitleRegistry.class)
public abstract class MixinTitleRegistry {
    @WrapOperation(method = "loadTitle(Lnet/minecraft/resources/ResourceLocation;Lcom/google/gson/JsonObject;)Laurilux/titles/api/Title;",
        at = @At(
            value = "INVOKE",
            target = "Laurilux/titles/api/Title$Builder;getRarity()Lnet/minecraft/world/item/Rarity;",
            remap = false
        ),
        remap = false
    )
    private Rarity wrapLoadTitle(Title.Builder instance, Operation<Rarity> original) {
        // Why EPIC rarity titles can be registered by KubeJS but cannot be registered by DataPack?
        // 我不明白（奉化口音）
        return Rarity.COMMON;
    }
}
