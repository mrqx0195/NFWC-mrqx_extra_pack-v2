package net.mrqx.nfwc.mrqxextrapack.client.event;

import com.alessandro.astages.api.AStagesUtils;
import com.alessandro.astages.api.holder.AHolder;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.common.Internal;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mrqx.nfwc.mrqxextrapack.client.shader.ColorlessEffect;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.MrqxJeiPlugin;
import net.mrqx.nfwc.mrqxextrapack.network.NetherseaBrandDetectionEntityMessage;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.ChestCavityInventory;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

@Mod.EventBusSubscriber(Dist.CLIENT)
public final class ClientTickHandler {
    @SubscribeEvent
    public static void onClientTickEvent(TickEvent.ClientTickEvent event) {
        LocalPlayer player = Minecraft.getInstance().player;
        ColorlessEffect.saturationLevel = 1;
        ChestCavityEntity.of(player).ifPresent(ccEntity -> {
            if (ccEntity.getChestCavityInstance() != null) {
                ChestCavityInventory inventory = ChestCavityUtils.getChestCavityInventory(ccEntity);
                for (int i = 0; i < inventory.getMaxStackSize(); i++) {
                    ItemStack itemStack = inventory.getItem(i);
                    if (itemStack.is(MrqxItems.QUILL_PEN.get()) && itemStack.getDamageValue() > 0) {
                        ColorlessEffect.saturationLevel = 0.8f;
                        ColorlessEffect.saturationLevel *= 1 - (float) itemStack.getDamageValue() / itemStack.getMaxDamage();
                    }
                }
            }
        });
        if (player != null) {
            try {
                IJeiRuntime jeiRuntime = Internal.getJeiRuntime();
                if (AStagesUtils.hasStage(AHolder.player(player), "mrqx_extra_pack:abyssal_anchoring_convert_recipe_unlock")) {
                    jeiRuntime.getRecipeManager().unhideRecipeCategory(MrqxJeiPlugin.ABYSSAL_ANCHORING_CONVERT_JEI_TYPE);
                } else {
                    jeiRuntime.getRecipeManager().hideRecipeCategory(MrqxJeiPlugin.ABYSSAL_ANCHORING_CONVERT_JEI_TYPE);
                }
            } catch (Exception ignored) {
            }
        }
    }
    
    @SubscribeEvent
    public static void onRenderTickEvent(TickEvent.RenderTickEvent event) {
        if (event.phase.equals(TickEvent.Phase.END)) {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                NetherseaBrandDetectionEntityMessage.ENTITY_FLAG_MAP.forEach((id, flag) -> {
                    Entity entity = level.getEntity(id);
                    if (entity != null) {
                        if (entity.tickCount - 11 > NetherseaBrandDetectionEntityMessage.ENTITY_TICK_MAP.getOrDefault(id.intValue(), -1)) {
                            NetherseaBrandDetectionEntityMessage.ENTITY_FLAG_MAP.remove(id.intValue());
                            NetherseaBrandDetectionEntityMessage.ENTITY_TICK_MAP.remove(id.intValue());
                        }
                    } else {
                        NetherseaBrandDetectionEntityMessage.ENTITY_FLAG_MAP.remove(id.intValue());
                        NetherseaBrandDetectionEntityMessage.ENTITY_TICK_MAP.remove(id.intValue());
                    }
                });
            }
        }
    }
}
