package net.mrqx.nfwc.mrqxextrapack.data.gateway;

import com.github.L_Ender.cataclysm.init.ModEntities;
import com.simibubi.create.AllItems;
import dev.latvian.mods.kubejs.item.ItemStackJS;
import dev.shadowsoffire.gateways.gate.*;
import dev.shadowsoffire.gateways.gate.endless.ApplicationMode;
import dev.shadowsoffire.gateways.gate.endless.EndlessGateway;
import dev.shadowsoffire.gateways.gate.endless.EndlessModifier;
import dev.shadowsoffire.gateways.gate.normal.NormalGateway;
import dev.shadowsoffire.placebo.util.StepFunction;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;

import java.util.List;
import java.util.Optional;

public class MrqxGatewayProvider extends AbstractGatewayProvider {
    public MrqxGatewayProvider(PackOutput output) {
        super(output, MrqxExtraPack.MODID);
    }
    
    @Override
    public String getName() {
        return MrqxExtraPack.MODID + " Gateways DataGen";
    }
    
    @Override
    public void generate() {
        // 无尽复仇：古代工厂
        this.registerGateway("endless_revenge_ancient_factory", new EndlessGateway(
            Gateway.Size.LARGE,
            TextColor.fromRgb(0xAE2334),
            new Wave(
                List.of(new WaveEntity.StandardWaveEntity(ModEntities.THE_WATCHER.get(), Optional.empty(), Optional.empty(), List.of(), true, 5)),
                List.of(),
                List.of(
                    new Reward.EntityLootReward(ModEntities.THE_WATCHER.get(), null, 1),
                    new Reward.XpReward(8, 8)
                ),
                2 * 60 * 20, 100
            ),
            List.of(
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(1, 1024), List.of(),
                    List.of(new Reward.XpReward(4, 4)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.03F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.03F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.03F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.OnlyOnEveryNWaves(2),
                    List.of(new WaveEntity.StandardWaveEntity(ModEntities.THE_PROWLER.get(), Optional.empty(), Optional.empty(), List.of(), true, 2)),
                    List.of(), List.of(), 2 * 60 * 20, 100
                ),
                new EndlessModifier(
                    new ApplicationMode.OnlyOnEveryNWaves(5),
                    List.of(new WaveEntity.StandardWaveEntity(ModEntities.THE_HARBINGER.get(), Optional.empty(),
                        Optional.of(new CompoundTag()).map(tag -> {
                            tag.putBoolean("Is_Act", true);
                            return tag;
                        }),
                        List.of(), true, 1)),
                    List.of(new Reward.EntityLootReward(ModEntities.THE_HARBINGER.get(), null, 1)),
                    List.of(), 2 * 60 * 20, 200
                ),
                
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(2, 10), List.of(),
                    List.of(
                        new Reward.StackReward(AllItems.PRECISION_MECHANISM.asStack()),
                        new Reward.EntityLootReward(ModEntities.THE_WATCHER.get(), null, 1),
                        new Reward.XpReward(35, 35)
                    ),
                    List.of(
                        attributeModifier(Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.05F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(5, 10), List.of(),
                    List.of(
                        new Reward.StackReward(ItemStackJS.of("kubejs:flame_fragment")),
                        new Reward.EntityLootReward(ModEntities.THE_PROWLER.get(), null, 1),
                        new Reward.XpReward(100, 100)
                    ),
                    List.of(
                        attributeModifier(Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F))
                    ), 0, 0
                ),
                
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(4, 1024), List.of(), List.of(),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.2F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.2F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.2F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(10, 1024), List.of(), List.of(),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.5F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.5F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.5F))
                    ), 0, 0
                )
            ),
            List.of(), SpawnAlgorithms.INWARD_SPIRAL, GateRules.DEFAULT, new BossEventSettings(BossEventSettings.Mode.BOSS_BAR, true)
        ));
        // 无尽复仇：深渊回响
        this.registerGateway("endless_revenge_abyss_echo", new EndlessGateway(
            Gateway.Size.LARGE,
            TextColor.fromRgb(0x420091),
            new Wave(
                List.of(
                    new WaveEntity.StandardWaveEntity(ModEntities.DEEPLING.get(), Optional.empty(), Optional.empty(), List.of(), true, 3),
                    new WaveEntity.StandardWaveEntity(ModEntities.DEEPLING_BRUTE.get(), Optional.empty(), Optional.empty(), List.of(), true, 1),
                    new WaveEntity.StandardWaveEntity(ModEntities.DEEPLING_ANGLER.get(), Optional.empty(), Optional.empty(), List.of(), true, 1)
                ),
                List.of(),
                List.of(
                    new Reward.EntityLootReward(ModEntities.DEEPLING.get(), null, 1),
                    new Reward.EntityLootReward(ModEntities.DEEPLING_BRUTE.get(), null, 1),
                    new Reward.EntityLootReward(ModEntities.DEEPLING_ANGLER.get(), null, 1),
                    new Reward.XpReward(8, 8)
                ),
                2 * 60 * 20, 100
            ),
            List.of(
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(1, 1024), List.of(),
                    List.of(new Reward.XpReward(4, 4)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.02F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.02F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.02F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.OnlyOnEveryNWaves(2),
                    List.of(new WaveEntity.StandardWaveEntity(ModEntities.CORAL_GOLEM.get(), Optional.empty(), Optional.empty(), List.of(), true, 2)),
                    List.of(), List.of(), 2 * 60 * 20, 100
                ),
                new EndlessModifier(
                    new ApplicationMode.OnlyOnEveryNWaves(3),
                    List.of(new WaveEntity.StandardWaveEntity(ModEntities.CORALSSUS.get(), Optional.empty(), Optional.empty(), List.of(), true, 2)),
                    List.of(), List.of(), 2 * 60 * 20, 100
                ),
                new EndlessModifier(
                    new ApplicationMode.OnlyOnEveryNWaves(7),
                    List.of(new WaveEntity.StandardWaveEntity(ModEntities.THE_LEVIATHAN.get(), Optional.empty(), Optional.empty(), List.of(), true, 1)),
                    List.of(new Reward.EntityLootReward(ModEntities.THE_LEVIATHAN.get(), null, 1)),
                    List.of(), 2 * 60 * 20, 200
                ),
                
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(2, 10), List.of(),
                    List.of(
                        new Reward.LootTableReward(BuiltInLootTables.FISHING, 3, "mrqx_extra_pack.loot_desc.fishing"),
                        new Reward.EntityLootReward(ModEntities.CORAL_GOLEM.get(), null, 1),
                        new Reward.XpReward(10, 10)
                    ),
                    List.of(
                        attributeModifier(Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.01F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(3, 10), List.of(),
                    List.of(
                        new Reward.LootTableReward(BuiltInLootTables.FISHING, 5, "mrqx_extra_pack.loot_desc.fishing"),
                        new Reward.EntityLootReward(ModEntities.CORALSSUS.get(), null, 1),
                        new Reward.XpReward(15, 15)
                    ),
                    List.of(
                        attributeModifier(Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.02F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(7, 10), List.of(),
                    List.of(
                        new Reward.LootTableReward(BuiltInLootTables.FISHING_TREASURE, 3, "mrqx_extra_pack.loot_desc.fishing_treasure"),
                        new Reward.EntityLootReward(ModEntities.THE_PROWLER.get(), null, 1),
                        new Reward.XpReward(250, 250)
                    ),
                    List.of(
                        attributeModifier(Attributes.MOVEMENT_SPEED, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.05F))
                    ), 0, 0
                ),
                
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(4, 1024), List.of(), List.of(),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(6, 1024), List.of(), List.of(),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.1F))
                    ), 0, 0
                ),
                new EndlessModifier(
                    new ApplicationMode.AfterEveryNWaves(16, 1024), List.of(), List.of(),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.4F)),
                        attributeModifier(Attributes.ATTACK_DAMAGE, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.4F)),
                        attributeModifier(Attributes.ARMOR, Operation.MULTIPLY_TOTAL, StepFunction.constant(0.4F))
                    ), 0, 0
                )
            ),
            List.of(), SpawnAlgorithms.INWARD_SPIRAL, GateRules.DEFAULT, new BossEventSettings(BossEventSettings.Mode.BOSS_BAR, true)
        ));
        // 神赐魔装
        this.registerGateway("curios_of_god", new NormalGateway(
            Gateway.Size.LARGE,
            TextColor.fromRgb(0x9400D3),
            List.of(
                new Wave(
                    List.of(new WaveEntity.StandardWaveEntity(EntityType.GIANT, Optional.empty(), Optional.empty(), List.of(), true, 1)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_BASE, StepFunction.constant(15.0F)),
                        attributeModifier(AttributeRegistry.SPELL_RESIST.get(), Operation.ADDITION, StepFunction.constant(5.0F))
                    ),
                    List.of(),
                    400, 200
                ),
                new Wave(
                    List.of(new WaveEntity.StandardWaveEntity(EntityType.GIANT, Optional.empty(), Optional.empty(), List.of(), true, 1)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_BASE, StepFunction.constant(15.0F)),
                        attributeModifier(Attributes.ARMOR, Operation.ADDITION, StepFunction.constant(150.0F)),
                        attributeModifier(Attributes.ARMOR_TOUGHNESS, Operation.ADDITION, StepFunction.constant(50.0F))
                    ),
                    List.of(),
                    400, 200
                ),
                new Wave(
                    List.of(new WaveEntity.StandardWaveEntity(EntityType.GIANT, Optional.empty(),
                        Optional.of(new CompoundTag()).map(tag -> {
                            ListTag effects = new ListTag();
                            CompoundTag effect = new CompoundTag();
                            effect.putString("forge:id", "minecraft:instant_health");
                            effect.putInt("Amplifier", 2);
                            effect.putInt("Duration", 1600);
                            effect.putBoolean("ShowParticles", false);
                            effects.add(effect);
                            tag.put("ActiveEffects", effects);
                            return tag;
                        }),
                        List.of(), true, 1)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_BASE, StepFunction.constant(9.0F))
                    ),
                    List.of(),
                    400, 200
                ),
                new Wave(
                    List.of(new WaveEntity.StandardWaveEntity(EntityType.GIANT, Optional.empty(),
                        Optional.of(new CompoundTag()).map(tag -> {
                            ListTag effects = new ListTag();
                            CompoundTag e1 = new CompoundTag();
                            e1.putString("forge:id", "irons_spellbooks:oakskin");
                            e1.putInt("Amplifier", 8);
                            e1.putInt("Duration", 72000);
                            e1.putBoolean("ShowParticles", false);
                            effects.add(e1);
                            CompoundTag e2 = new CompoundTag();
                            e2.putString("forge:id", "minecraft:resistance");
                            e2.putInt("Amplifier", 3);
                            e2.putInt("Duration", 72000);
                            e2.putBoolean("ShowParticles", false);
                            effects.add(e2);
                            tag.put("ActiveEffects", effects);
                            return tag;
                        }),
                        List.of(), true, 1)),
                    List.of(
                        attributeModifier(Attributes.MAX_HEALTH, Operation.MULTIPLY_BASE, StepFunction.constant(9.0F))
                    ),
                    List.of(),
                    400, 200
                )
            ),
            List.of(
                new Reward.CommandReward("/curios add curio <summoner> 1", "mrqx_extra_pack.reward.curios_curio"),
                new Reward.XpReward(1000, 1000)
            ),
            List.of(
                new Failure.ExplosionFailure(4.0F, true, true)
            ),
            SpawnAlgorithms.OPEN_FIELD,
            new GateRules(5.0, 64.0, true, false, false, true, false, 0.0, 32.0, 0.0F),
            new BossEventSettings(BossEventSettings.Mode.BOSS_BAR, true)
        ));
    }
}
