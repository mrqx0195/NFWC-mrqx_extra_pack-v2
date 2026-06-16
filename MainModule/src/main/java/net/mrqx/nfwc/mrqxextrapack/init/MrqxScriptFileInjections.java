package net.mrqx.nfwc.mrqxextrapack.init;

import net.mrqx.nfwc.mrqxextrapack.MrqxExtraPack;
import net.mrqx.nfwc.mrqxextrapack.util.js.ScriptFileInjectManager;

public final class MrqxScriptFileInjections {
    public static final String INJECT_MESSAGE = "// " + MrqxExtraPack.MODID + ": Inject from " + MrqxScriptFileInjections.class.getName();
    
    public static void init() {
        clientInjections();
        serverInjections();
    }
    
    private static void clientInjections() {
        ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.atEnd(
            "client_scripts:import.js",
            splitToArrayAndAddMessage("""
                const $MrqxAttributeOrganScores = Java.loadClass('net.mrqx.nfwc.mrqxextrapack.init.AttributeScores')
                """)
        ));
        ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.byFileIdAndExactLine(
            "client_scripts:tooltips/organ_common.js", ".yellow().underlined()",
            splitToArrayAndAddMessage("""
                if (score.toString().startsWith('mrqx_extra_pack:attribute_organ_score.')) {
                    let attributeDescriptionId = score.toString().split('mrqx_extra_pack:attribute_organ_score.')[1]
                
                    scoreString = Text.translate('tooltips.mrqx_extra_pack.score_tag.attribute_organ_score',
                        Text.translate(attributeDescriptionId))
                        .hover([
                            Text.translate('tooltips.mrqx_extra_pack.score_tag.attribute_organ_score',
                                Text.translate(attributeDescriptionId)).gold(),
                            NewLine,
                            Text.translate('tooltips.mrqx_extra_pack.score_tag.hover.attribute_organ_score',
                                Text.translate(attributeDescriptionId).gold().underlined(), FloorFix($MrqxAttributeOrganScores.getAttributeValueFromPerScore(attributeDescriptionId), 2))
                        ])
                        .yellow().underlined()
                }
                """)
        ));
    }
    
    private static void serverInjections() {
        ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.byFileIdAndExactLine(
            "server_scripts:domain/organ/registry/organ/food/worm_larva.js", "let replaceItem",
            splitToArrayAndAddMessage("""
                if (pItem.is('mrqx_extra_pack:divine_pen')) {
                    replaceItem = Item.of('mrqx_extra_pack:divine_pen_gula')
                }
                """)
        ));
        ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.byFileIdAndExactLine(
            "server_scripts:domain/common/gen_shop_machine.js", ".addWeightRandom(CreateSimpleTradeModel([Item.of('minecraft:name_tag')], 100), 100)",
            splitToArrayAndAddMessage("""
                .addWeightRandom(CreateSimpleTradeModel([Item.of('gateways:gate_pearl', '{gateway:"mrqx_extra_pack:curios_of_god"}')], 500).setTradeLimitRule(1), 10)
                .addWeightRandom(CreateSimpleTradeModel([Item.of('gateways:gate_pearl', '{gateway:"mrqx_extra_pack:endless_revenge_abyss_echo"}')], 500).setTradeLimitRule(1), 10)
                .addWeightRandom(CreateSimpleTradeModel([Item.of('gateways:gate_pearl', '{gateway:"mrqx_extra_pack:endless_revenge_ancient_factory"}')], 500).setTradeLimitRule(1), 10)
                """)
        ));
        {
            ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.atEnd(
                "server_scripts:recipes/machine/growth_vat/nutrients_fluid_config/nutrients_fluid.js",
                splitToArrayAndAddMessage("""
                    const MrqxUnstableNutrientsOrganDataWeightModel = new WeightRandomModel()
                        .addWeightRandom({ name: 'chestcavity:defense', mean: 0, sigma: 4 }, 30)
                        .addWeightRandom({ name: 'chestcavity:strength', mean: 0, sigma: 4 }, 30)
                        .addWeightRandom({ name: 'chestcavity:health', mean: 0, sigma: 2 }, 10)
                        .addWeightRandom({ name: 'chestcavity:nerves', mean: 0, sigma: 2 }, 10)
                        .addWeightRandom({ name: 'chestcavity:endurance', mean: 0, sigma: 1.5 }, 10)
                        .addWeightRandom({ name: 'chestcavity:breath_recovery', mean: 0, sigma: 1.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:breath_capacity', mean: 0, sigma: 1.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:detoxification', mean: 0, sigma: 1.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:filtration', mean: 0, sigma: 1.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:nutrition', mean: 0, sigma: 1.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:digestion', mean: 0, sigma: 1.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:metabolism', mean: 0, sigma: 1.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:fire_resistant', mean: 0, sigma: 1.5 }, 3)
                        .addWeightRandom({ name: 'chestcavity:knockback_resistant', mean: 0, sigma: 1.5 }, 3)
                    
                    const MrqxUnstableNutrientsPotentialOrganDataWeightModel = new WeightRandomModel()
                        .addWeightRandom({ name: 'kubejs:extreme_fitness', mean: 0, sigma: 2 }, 30)
                        .addWeightRandom({ name: 'kubejs:extreme_strength', mean: 0, sigma: 2 }, 30)
                        .addWeightRandom({ name: 'kubejs:crit_damage', mean: 0, sigma: 1.5 }, 10)
                        .addWeightRandom({ name: 'kubejs:crit_chance', mean: 0, sigma: 1.5 }, 10)
                        .addWeightRandom({ name: 'kubejs:dragon_blood', mean: 0, sigma: 1.5 }, 5)
                    
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('mrqx_extra_pack:unstable_nutrients')
                            .setOrganDataModel(MrqxUnstableNutrientsOrganDataWeightModel)
                            .setPotentialOrganDataModel(MrqxUnstableNutrientsPotentialOrganDataWeightModel)
                            .setOrganDataCount(1)
                            .setPotentialOrganDataCount(3)
                    )
                    
                    const MalignantTumorMutationConfigModel = new TumorMutationConfigModel()
                        .setCondition((machine, fluid, item, slotId, organData) => {
                            return organData.getFloat('chestcavity:health') < 0 && Math.random() > 0.8 && fluid.id == 'mrqx_extra_pack:unstable_nutrients'
                        })
                        .setResult((machine, fluid, item, slotId, organData) => {
                            let tumorNbt = new $CompoundTag()
                            organData.putFloat('chestcavity:health', -Math.abs(organData.getFloat('chestcavity:health')))
                            let targetOrganData = new $CompoundTag()
                            organData.allKeys.toArray().forEach(key => {
                                targetOrganData.putFloat(key, FloorFix(organData.getFloat(key) * 1.2, 2))
                            })
                            tumorNbt.put('organData', targetOrganData)
                            return Item.of('mrqx_extra_pack:malignant_tumor', tumorNbt)
                        })
                    RegistryTumorMutationConfig(MalignantTumorMutationConfigModel)
                    
                    const InkOrganDataWeightModel = new WeightRandomModel()
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.blood_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.blood_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.cast_time_reduction', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.casting_movespeed', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.cooldown_reduction', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.eldritch_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.eldritch_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ender_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ender_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.evocation_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.evocation_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.fire_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.fire_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.holy_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.holy_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ice_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ice_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.lightning_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.lightning_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.mana_regen', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.max_mana', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.nature_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.nature_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.spell_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.summon_damage', mean: 0.5, sigma: 0.5 }, 5)
                    
                    const InkPotentialOrganDataWeightModel = new WeightRandomModel()
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.blood_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.blood_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.cast_time_reduction', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.casting_movespeed', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.cooldown_reduction', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.eldritch_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.eldritch_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ender_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ender_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.evocation_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.evocation_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.fire_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.fire_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.holy_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.holy_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ice_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.ice_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.lightning_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.lightning_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.mana_regen', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.max_mana', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.nature_magic_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.nature_spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.spell_power', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.spell_resist', mean: 0.5, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'mrqx_extra_pack:attribute_organ_score.attribute.irons_spellbooks.summon_damage', mean: 0.5, sigma: 0.5 }, 5)
                    
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:common_ink')
                            .setOrganDataModel(InkOrganDataWeightModel)
                            .setPotentialOrganDataModel(InkPotentialOrganDataWeightModel)
                            .setOrganDataCount(1)
                            .setPotentialOrganDataCount(1)
                    )
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:uncommon_ink')
                            .setOrganDataModel(InkOrganDataWeightModel)
                            .setPotentialOrganDataModel(InkPotentialOrganDataWeightModel)
                            .setOrganDataCount(2)
                            .setPotentialOrganDataCount(1)
                    )
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:rare_ink')
                            .setOrganDataModel(InkOrganDataWeightModel)
                            .setPotentialOrganDataModel(InkPotentialOrganDataWeightModel)
                            .setOrganDataCount(1)
                            .setPotentialOrganDataCount(2)
                    )
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:epic_ink')
                            .setOrganDataModel(InkOrganDataWeightModel)
                            .setPotentialOrganDataModel(InkPotentialOrganDataWeightModel)
                            .setOrganDataCount(2)
                            .setPotentialOrganDataCount(2)
                    )
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:legendary_ink')
                            .setOrganDataModel(InkOrganDataWeightModel)
                            .setPotentialOrganDataModel(InkPotentialOrganDataWeightModel)
                            .setOrganDataCount(3)
                            .setPotentialOrganDataCount(2)
                    )
                    
                    const BloodOrganDataWeightModel = new WeightRandomModel()
                        .addWeightRandom({ name: 'chestcavity:defense', mean: 3, sigma: 1 }, 30)
                        .addWeightRandom({ name: 'chestcavity:strength', mean: 3, sigma: 1 }, 30)
                        .addWeightRandom({ name: 'chestcavity:health', mean: 1.5, sigma: 0.5 }, 10)
                        .addWeightRandom({ name: 'chestcavity:nerves', mean: 1.5, sigma: 0.5 }, 10)
                        .addWeightRandom({ name: 'chestcavity:endurance', mean: 1, sigma: 0.5 }, 10)
                        .addWeightRandom({ name: 'chestcavity:breath_recovery', mean: 1, sigma: 0.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:breath_capacity', mean: 1, sigma: 0.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:detoxification', mean: 1, sigma: 0.5 }, 8)
                        .addWeightRandom({ name: 'chestcavity:filtration', mean: 1, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:nutrition', mean: 1, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:digestion', mean: 1, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:metabolism', mean: 1, sigma: 0.5 }, 5)
                        .addWeightRandom({ name: 'chestcavity:fire_resistant', mean: 1, sigma: 0.5 }, 3)
                        .addWeightRandom({ name: 'chestcavity:knockback_resistant', mean: 1, sigma: 0.5 }, 3)
                    
                    const BloodPotentialOrganDataWeightModel = new WeightRandomModel()
                    
                    RegistryUnformedTumorFluidConfig(
                        new UnformedTumorFluidConfigModel('irons_spellbooks:blood')
                            .setOrganDataModel(BloodOrganDataWeightModel)
                            .setPotentialOrganDataModel(BloodPotentialOrganDataWeightModel)
                            .setOrganDataCount(3)
                            .setPotentialOrganDataCount(0)
                    )
                    """)
            ));
        }
        {
            ScriptFileInjectManager.registerRule(ScriptFileInjectManager.InjectionRule.byFileIdAndExactLine(
                "server_scripts:recipes/machine/mantle_energy_extractor/mantle_energy_extractor.js", "ServerEvents.recipes(event => {",
                splitToArrayAndAddMessage("""
                    event.recipes.custommachinery.custom_machine('kubejs:mantle_energy_extractor', 6000)
                        .requireFunctionToStart(ctx => {
                            const machine = ctx.getMachine()
                            const data = machine.getData()
                            const depthBar = Math.round(data.getFloat('depth_bar'))
                            const block = ctx.getBlock()
                            const level = block.getLevel()
                            if (HadUnderEternalWinter(level.getServer())) return ctx.error('')
                            let crystal = machine.getItemStored('input_crystal')
                            if (!crystal || !crystal.is('kubejs:source_focus_crystal')) return ctx.error('')
                            if (depthBar <= 2000) return ctx.error('')
                            let target = machine.getItemStored('input_target')
                            if (!target || !target.is('mrqx_extra_pack:malignant_tumor')) return ctx.error('')
                            return ctx.success()
                        })
                            .requireFunctionOnEnd(ctx => {
                            const machine = ctx.getMachine()
                            const data = machine.getData()
                            const block = ctx.getBlock()
                            const level = block.getLevel()
                            const server = level.getServer()
                            let crystal = machine.getItemStored('input_crystal')
                            if (crystal && crystal.is('kubejs:source_focus_crystal') && Math.random() < 0.1) {
                                machine.setItemStored('input_crystal', 'kubejs:exhausted_source_focus_crystal')
                            }
                            const depthBar = Math.round(data.getFloat('depth_bar'))
                            IncreaseEternalWinterCounter(server, 2)
                            const pos = block.getPos()
                            const biome = level.getBiome(pos).get()
                            const biomeTemp = biome.getBaseTemperature()
                            if (biomeTemp > -0.5) {
                                if (Math.random() < 1 - depthBar / MantleEnergyExtractorMaxDepth) {
                                    let targetBiome = getBiome2LowerTemperature(biomeTemp, biome.getDownfall())
                                    SetBiomeByChunk(level, GetChunkAccess(level, pos), targetBiome)
                                    IncreaseEternalWinterCounter(server, 2)
                                }
                            }
                            const outputExtract = machine.getItemStored('output_extract')
                            const outputItem = Item.of('mrqx_extra_pack:activated_giant_tumor', 1)
                            if (!outputExtract || outputExtract.isEmpty()) {
                                machine.setItemStored('output_extract', outputItem)
                            } else if (outputExtract.is('mrqx_extra_pack:activated_giant_tumor')) {
                                const currentCount = outputExtract.getCount()
                                const maxStack = outputItem.getMaxStackSize()
                                const newCount = Math.min(currentCount + 1, maxStack)
                                machine.setItemStored('output_extract', outputItem.withCount(newCount))
                            }
                            machine.setItemStored('input_target', Item.empty)
                            return ctx.success()
                        })
                        .produceItem('kubejs:flame_crystal', 'output_flame')
                        .requireSourcePerTick(128)
                        .requireSource(1000)
                        .resetOnError()
                    """)
            ));
        }
    }
    
    public static String[] splitToArrayAndAddMessage(String input) {
        return (INJECT_MESSAGE + '\n' + input + '\n' + INJECT_MESSAGE).split("\n");
    }
}
