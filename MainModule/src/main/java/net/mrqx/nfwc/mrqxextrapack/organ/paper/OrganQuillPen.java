package net.mrqx.nfwc.mrqxextrapack.organ.paper;

import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.mrqx.nfwc.mrqxextrapack.init.MrqxOrganScores;
import net.mrqx.nfwc.mrqxextrapack.organ.BaseOrgan;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxItems;
import net.mrqx.nfwc.mrqxextrapack.registry.MrqxMobEffects;
import net.mrqx.nfwc.mrqxextrapack.util.chestcavity.ChestCavityUtils;
import net.tigereye.chestcavity.chestcavities.ChestCavityInventory;
import net.tigereye.chestcavity.chestcavities.instance.ChestCavityInstance;
import net.tigereye.chestcavity.interfaces.ChestCavityEntity;

import java.util.Optional;

public class OrganQuillPen extends BaseOrgan {
    public static final int LOSE_COLOR_CHALLENGE_DURATION = 6000;
    
    public OrganQuillPen() {
        super(MrqxItems.QUILL_PEN);
        this.addScore(MrqxOrganScores.HYDROALLERGENIC, 1)
            .addStrategy("entity_be_hurt", (customData, eventObj, organ, organIndex, slotType) -> {
                LivingDamageEvent event = (LivingDamageEvent) eventObj;
                if (event.getSource().is(DamageTypes.FALL)) {
                    event.setAmount(event.getAmount() - 1);
                } else if (event.getSource().is(DamageTypes.FELL_OUT_OF_WORLD)) {
                    LivingEntity entity = event.getEntity();
                    MobEffectInstance effect = entity.getEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get());
                    if (effect != null && effect.getDuration() >= OrganQuillPen.LOSE_COLOR_CHALLENGE_DURATION) {
                        Optional<ChestCavityEntity> chestCavityEntity = ChestCavityEntity.of(event.getEntity());
                        chestCavityEntity.ifPresent(ccEntity -> {
                            ChestCavityInstance chestCavity = ccEntity.getChestCavityInstance();
                            ChestCavityInventory inventory = chestCavity.inventory;
                            if (inventory.hasAnyMatching(itemStack -> checkInk(itemStack, ItemRegistry.INK_COMMON.get()))
                                && inventory.hasAnyMatching(itemStack -> checkInk(itemStack, ItemRegistry.INK_UNCOMMON.get()))
                                && inventory.hasAnyMatching(itemStack -> checkInk(itemStack, ItemRegistry.INK_RARE.get()))
                                && inventory.hasAnyMatching(itemStack -> checkInk(itemStack, ItemRegistry.INK_EPIC.get()))
                                && inventory.hasAnyMatching(itemStack -> checkInk(itemStack, ItemRegistry.INK_LEGENDARY.get()))
                            ) {
                                inventory.removeItemType(ItemRegistry.INK_COMMON.get(), 64);
                                inventory.removeItemType(ItemRegistry.INK_UNCOMMON.get(), 64);
                                inventory.removeItemType(ItemRegistry.INK_RARE.get(), 64);
                                inventory.removeItemType(ItemRegistry.INK_EPIC.get(), 64);
                                inventory.removeItemType(ItemRegistry.INK_LEGENDARY.get(), 64);
                                
                                entity.removeEffect(MrqxMobEffects.IRIDESCENT_EFFECT.get());
                                entity.addEffect(new MobEffectInstance(MrqxMobEffects.LOSE_COLOR.get(), LOSE_COLOR_CHALLENGE_DURATION + 20, 0, true, true));
                                
                                ItemStack newOrgan = organ.copy();
                                newOrgan.setDamageValue(newOrgan.getDamageValue() + 1);
                                ChestCavityUtils.setChestCavityOrgan(customData, chestCavity, newOrgan,
                                    organIndex, chestCavity.getInventoryTypeData().getSlotType(organIndex.intValue()), true);
                                
                                Level level = entity.level();
                                if (!level.isClientSide) {
                                    BlockPos spawnPos = level.getSharedSpawnPos();
                                    MinecraftServer server = level.getServer();
                                    if (!level.dimension().equals(Level.OVERWORLD) && server != null) {
                                        level = server.overworld();
                                    }
                                    Vec3 sourcePos = entity.position();
                                    entity.setXRot(0F);
                                    entity.setYRot(0F);
                                    entity.teleportTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.5, spawnPos.getZ() + 0.5);
                                    
                                    while (!level.noCollision(entity, entity.getBoundingBox())) {
                                        entity.teleportTo(entity.getX(), entity.getY() + 1, entity.getZ());
                                    }
                                    
                                    level.gameEvent(entity, GameEvent.TELEPORT, sourcePos);
                                }
                            }
                        });
                    }
                }
            });
        
        this.baseTooltip
            .addDefault(Component.translatable("tooltips.mrqx_extra_pack.quill_pen.default.1").withStyle(ChatFormatting.GRAY))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.quill_pen.alt.1"))
            .addAlt(Component.translatable("tooltips.mrqx_extra_pack.quill_pen.alt.2"));
        
        this.texturePathPrefix = "organs/paper/";
    }
    
    private static boolean checkInk(ItemStack itemStack, Item item) {
        return itemStack.is(item) && itemStack.getCount() == itemStack.getMaxStackSize();
    }
}
