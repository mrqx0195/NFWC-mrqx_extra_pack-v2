package net.mrqx.nfwc.mrqxextrapack.mixin.titles;

import aurilux.titles.api.Title;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Title.class)
public abstract class MixinTitle {
    @Shadow(remap = false)
    public abstract Rarity getRarity();
    
    @WrapOperation(method = "createComponent(Ljava/lang/String;)Lnet/minecraft/network/chat/MutableComponent;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/network/chat/MutableComponent;withStyle(Lnet/minecraft/ChatFormatting;)Lnet/minecraft/network/chat/MutableComponent;"
        ),
        remap = false
    )
    private MutableComponent wrapCreateComponent(MutableComponent instance, ChatFormatting format, Operation<MutableComponent> original) {
        Rarity rarity = this.getRarity();
        return instance.withStyle(style -> rarity.equals(Rarity.COMMON) ? style.withColor(ChatFormatting.GRAY) : rarity.getStyleModifier().apply(style));
    }
}
