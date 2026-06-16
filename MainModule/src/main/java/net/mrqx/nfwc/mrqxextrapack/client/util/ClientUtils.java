package net.mrqx.nfwc.mrqxextrapack.client.util;

import com.github.L_Ender.cataclysm.init.ModParticle;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.common.Internal;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.ElementalInjuryDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.capability.elementalinjury.IElementalInjuryData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.ISeabornData;
import net.mrqx.nfwc.mrqxextrapack.capability.seaborn.SeabornDataCapabilityProvider;
import net.mrqx.nfwc.mrqxextrapack.compat.jei.MrqxJeiPlugin;
import net.mrqx.nfwc.mrqxextrapack.network.*;
import net.mrqx.nfwc.mrqxextrapack.util.ParticleUtils;
import net.tigereye.chestcavity.chestcavities.ChestCavityType;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

import java.util.Optional;
import java.util.function.Consumer;

@OnlyIn(Dist.CLIENT)
public final class ClientUtils {
    public static Consumer<ChestCavitySyncMessage> onChestCavitySyncMessage() {
        return msg -> {
            Optional<ChestCavityEntity> optional = ChestCavityEntity.of();
            optional.ifPresent((chestCavityEntity) -> {
                ChestCavityInstance instance = chestCavityEntity.getChestCavityInstance();
                LocalPlayer player = Minecraft.getInstance().player;
                if (player != null) {
                    if (instance == null) {
                        chestCavityEntity.setChestCavityInstance(new ChestCavityInstance(new ChestCavityType(), player));
                        instance = chestCavityEntity.getChestCavityInstance();
                    }
                    instance.fromTag(msg.chestCavityInstance, player);
                }
            });
        };
    }
    
    public static Consumer<AbyssAnchoringParticleMessage> onAbyssAnchoringParticleMessage() {
        return msg -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                ParticleUtils.roarParticle(level, msg.x, msg.y, msg.z, msg.duration, msg.r, msg.g, msg.b, msg.a, msg.start, msg.inc, msg.end);
                if (msg.flag) {
                    level.addParticle(ModParticle.SHOCK_WAVE.get(), msg.x, msg.y, msg.z, 0, 0, 0);
                }
            }
        };
    }
    
    public static Consumer<SeabornSyncMessage> onSeabornSyncMessage() {
        return msg -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                Entity entity = level.getEntity(msg.entityId);
                if (entity != null) {
                    entity.getCapability(SeabornDataCapabilityProvider.SEABORN_DATA).ifPresent(data -> {
                        if (msg.tag != null) {
                            ISeabornData.deserializeNBT(msg.tag, data);
                        }
                    });
                }
            }
        };
    }
    
    public static Consumer<ElementalInjurySyncMessage> onElementalInjurySyncMessage() {
        return msg -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                Entity entity = level.getEntity(msg.entityId);
                if (entity != null) {
                    entity.getCapability(ElementalInjuryDataCapabilityProvider.ELEMENTAL_INJURY_DATA).ifPresent(data -> {
                        if (msg.tag != null) {
                            IElementalInjuryData.deserializeNBT(msg.tag, data);
                        }
                    });
                }
            }
        };
    }
    
    public static Consumer<NetherseaBrandDetectionEntityMessage> onNetherseaBrandDetectionEntityMessage() {
        return msg -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                Entity entity = level.getEntity(msg.entityId);
                if (entity != null) {
                    NetherseaBrandDetectionEntityMessage.ENTITY_FLAG_MAP.put(entity.getId(), true);
                    NetherseaBrandDetectionEntityMessage.ENTITY_TICK_MAP.put(entity.getId(), entity.tickCount);
                }
            }
        };
    }
    
    public static Consumer<ShopTraderSyncMessage> onShopTraderSyncMessage() {
        return msg -> {
            ShopTraderClientCache.setData(msg.itemTrades(), msg.gachaTrades());
            try {
                IJeiRuntime jeiRuntime = Internal.getJeiRuntime();
                if (!msg.itemTrades().isEmpty()) {
                    jeiRuntime.getRecipeManager().addRecipes(
                        MrqxJeiPlugin.SHOP_ITEM_TRADER_TYPE,
                        msg.itemTrades()
                    );
                }
                if (!msg.gachaTrades().isEmpty()) {
                    jeiRuntime.getRecipeManager().addRecipes(
                        MrqxJeiPlugin.SHOP_GACHA_TRADER_TYPE,
                        msg.gachaTrades()
                    );
                }
            } catch (Exception ignored) {
            }
        };
    }
}
