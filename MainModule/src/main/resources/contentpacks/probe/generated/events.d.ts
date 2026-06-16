/// <reference path="./globals.d.ts" />
/// <reference path="./registries.d.ts" />
declare const ServerEvents: {
    /**
     * @at *server*
    */
recipes(handler: (event: Internal.RecipesEventJS) => void):void,
    /**
     * @at *server*
    */
specialRecipeSerializers(handler: (event: Internal.SpecialRecipeSerializerManager) => void):void,
    /**
     * @at *server*
    */
compostableRecipes(handler: (event: Internal.CompostableRecipesEventJS) => void):void,
    /**
     * @at *server*
    */
entityLootTables(handler: (event: Internal.EntityLootEventJS) => void):void,
    /**
     * @at *server*
    */
tick(handler: (event: Internal.ServerEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
command(extra: string, handler: (event: Internal.CommandEventJS) => void):void,
command(handler: (event: Internal.CommandEventJS) => void):void,
    /**
     * @at *server*
    */
blockLootTables(handler: (event: Internal.BlockLootEventJS) => void):void,
tags(type: "banner_pattern", handler: (event: TagEvent.BannerPattern) => void): void
tags(type: "minecraft:banner_pattern", handler: (event: TagEvent.BannerPattern) => void): void
tags(type: "painting_variant", handler: (event: TagEvent.PaintingVariant) => void): void
tags(type: "minecraft:painting_variant", handler: (event: TagEvent.PaintingVariant) => void): void
tags(type: "block", handler: (event: TagEvent.Block) => void): void
tags(type: "minecraft:block", handler: (event: TagEvent.Block) => void): void
tags(type: "potion", handler: (event: TagEvent.Potion) => void): void
tags(type: "minecraft:potion", handler: (event: TagEvent.Potion) => void): void
tags(type: "create:mounted_item_storage_type", handler: (event: TagEvent.MountedItemStorageType) => void): void
tags(type: "mob_effect", handler: (event: TagEvent.MobEffect) => void): void
tags(type: "minecraft:mob_effect", handler: (event: TagEvent.MobEffect) => void): void
tags(type: "fluid", handler: (event: TagEvent.Fluid) => void): void
tags(type: "minecraft:fluid", handler: (event: TagEvent.Fluid) => void): void
tags(type: "worldgen/biome", handler: (event: TagEvent.Biome) => void): void
tags(type: "minecraft:worldgen/biome", handler: (event: TagEvent.Biome) => void): void
tags(type: "worldgen/world_preset", handler: (event: TagEvent.WorldPreset) => void): void
tags(type: "minecraft:worldgen/world_preset", handler: (event: TagEvent.WorldPreset) => void): void
tags(type: "recipe_serializer", handler: (event: TagEvent.RecipeSerializer) => void): void
tags(type: "minecraft:recipe_serializer", handler: (event: TagEvent.RecipeSerializer) => void): void
tags(type: "cat_variant", handler: (event: TagEvent.CatVariant) => void): void
tags(type: "minecraft:cat_variant", handler: (event: TagEvent.CatVariant) => void): void
tags(type: "worldgen/structure", handler: (event: TagEvent.Structure) => void): void
tags(type: "minecraft:worldgen/structure", handler: (event: TagEvent.Structure) => void): void
tags(type: "worldgen/placed_feature", handler: (event: TagEvent.PlacedFeature) => void): void
tags(type: "minecraft:worldgen/placed_feature", handler: (event: TagEvent.PlacedFeature) => void): void
tags(type: "item", handler: (event: TagEvent.Item) => void): void
tags(type: "minecraft:item", handler: (event: TagEvent.Item) => void): void
tags(type: "worldgen/processor_list", handler: (event: TagEvent.ProcessorList) => void): void
tags(type: "minecraft:worldgen/processor_list", handler: (event: TagEvent.ProcessorList) => void): void
tags(type: "instrument", handler: (event: TagEvent.Instrument) => void): void
tags(type: "minecraft:instrument", handler: (event: TagEvent.Instrument) => void): void
tags(type: "attribute", handler: (event: TagEvent.Attribute) => void): void
tags(type: "minecraft:attribute", handler: (event: TagEvent.Attribute) => void): void
tags(type: "worldgen/structure_set", handler: (event: TagEvent.StructureSet) => void): void
tags(type: "minecraft:worldgen/structure_set", handler: (event: TagEvent.StructureSet) => void): void
tags(type: "enchantment", handler: (event: TagEvent.Enchantment) => void): void
tags(type: "minecraft:enchantment", handler: (event: TagEvent.Enchantment) => void): void
tags(type: "game_event", handler: (event: TagEvent.GameEvent) => void): void
tags(type: "minecraft:game_event", handler: (event: TagEvent.GameEvent) => void): void
tags(type: "entity_type", handler: (event: TagEvent.EntityType) => void): void
tags(type: "minecraft:entity_type", handler: (event: TagEvent.EntityType) => void): void
tags(type: "point_of_interest_type", handler: (event: TagEvent.PointOfInterestType) => void): void
tags(type: "minecraft:point_of_interest_type", handler: (event: TagEvent.PointOfInterestType) => void): void
tags(type: "worldgen/flat_level_generator_preset", handler: (event: TagEvent.FlatLevelGeneratorPreset) => void): void
tags(type: "minecraft:worldgen/flat_level_generator_preset", handler: (event: TagEvent.FlatLevelGeneratorPreset) => void): void
tags(type: "create:contraption_type", handler: (event: TagEvent.ContraptionType) => void): void
tags(type: "damage_type", handler: (event: TagEvent.DamageType) => void): void
tags(type: "minecraft:damage_type", handler: (event: TagEvent.DamageType) => void): void
tags(type: "moonlight:soft_fluids", handler: (event: TagEvent.SoftFluids) => void): void
    /**
     * @at *server*
    */
loaded(handler: (event: Internal.ServerEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
customCommand(extra: string, handler: (event: Internal.CustomCommandEventJS) => void):void,
customCommand(handler: (event: Internal.CustomCommandEventJS) => void):void,
    /**
     * @at *server*
    */
giftLootTables(handler: (event: Internal.GiftLootEventJS) => void):void,
    /**
     * @at *server*
    */
commandRegistry(handler: (event: Internal.CommandRegistryEventJS) => void):void,
    /**
     * @at *server*
    */
afterRecipes(handler: (event: Internal.AfterRecipesLoadedEventJS) => void):void,
    /**
     * @at *server*
    */
chestLootTables(handler: (event: Internal.ChestLootEventJS) => void):void,
    /**
     * @at *server*
    */
unloaded(handler: (event: Internal.ServerEventJS) => void):void,
    /**
     * @at *server*
    */
lowPriorityData(handler: (event: Internal.DataPackEventJS) => void):void,
    /**
     * @at *server*
    */
fishingLootTables(handler: (event: Internal.FishingLootEventJS) => void):void,
    /**
     * @at *server*
    */
genericLootTables(handler: (event: Internal.GenericLootEventJS) => void):void,
    /**
     * @at *server*
    */
highPriorityData(handler: (event: Internal.DataPackEventJS) => void):void,
};
declare const FTBTeamsEvents: {
    /**
     * @at *server*
    */
playerJoinedParty(handler: (event: Internal.PlayerTeamEventJS) => void):void,
    /**
     * @at *server*
    */
playerLeftParty(handler: (event: Internal.PlayerTeamEventJS) => void):void,
};
declare const SkillWheelEvents: {
    /**
     * @at *client*
    */
itemSelected(handler: (event: Internal.SkillWheelSelectJS) => void):void,
};
declare const BiomancyEvents: {
    /**
     * Allows you to override with [#setMobOverride] what mob the cradle spawns.
     * If you don't set the override the cradle will spawn a Flesh Blob according to its own logic.
     * 
     * Placement and rotation of the mob is handled by the cradle.
     * 
     * Canceling this event won't stop the cradle from spawning a Flesh Blob. Use the CanCradleSpawnMob event for that.
     * 
     * @at *server*
    */
onCradleSpawnMob(handler: (event: Internal.BiomancyKJSEvents$OnCradleSpawnMobEventKJS) => void):void,
    /**
     * Allows you to determine if any mob should be spawned or not.
     * Canceling this event will lead to the cradle either doing nothing or attacking anyone nearby.
     * 
     * @at *server*
    */
canCradleSpawnMob(handler: (event: Internal.BiomancyKJSEvents$CanCradleSpawnMobEventKJS) => void):void,
    /**
     * @at *server*
    */
onOrganBloomHarvest(handler: (event: Internal.BiomancyKJSEvents$OnOrganBloomHarvestEventKJS) => void):void,
};
declare const LeaderboardsEvents: {
    /**
     * @at *startup*
    */
registryLeaderboards(handler: (event: Internal.LeaderboardRegistryEventJS) => void):void,
};
declare const MoreJSEvents: {
    /**
     * @at *server*
    */
updateVillagerOffers(handler: (event: Internal.UpdateVillagerOffersEventJS) => void):void,
    /**
     * @at *server*
    */
updateAbstractVillagerOffers(handler: (event: Internal.UpdateAbstractVillagerOffersEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
teleport(handler: (event: Internal.EntityTeleportsEventJS) => void):void,
    /**
     * @at *client*
    */
enchantmentTableTooltip(handler: (event: Internal.EnchantmentTableTooltipEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
enchantmentTableEnchant(handler: (event: Internal.PlayerEnchantEventJS) => void):void,
    /**
     * @at *server*
    */
wandererTrades(handler: (event: Internal.WandererTradingEventJS) => void):void,
    /**
     * @at *startup*
    */
registerPotionBrewing(handler: (event: Internal.PotionBrewingRegisterEvent) => void):void,
    /**
     * @at *server*
    */
structureLoad(handler: (event: Internal.StructureLoadEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
playerXpChange(handler: (event: Internal.ExperiencePlayerEventJS) => void):void,
    /**
     * @at *server*
    */
filterAvailableEnchantments(handler: (event: Internal.FilterAvailableEnchantmentsEventJS) => void):void,
    /**
     * @at *server*
    */
filterEnchantedBookTrade(handler: (event: Internal.FilterEnchantedTradeEventJS) => void):void,
    /**
     * @at *server*
    */
structureAfterPlace(handler: (event: Internal.StructureAfterPlaceEventJS) => void):void,
    /**
     * @at *server*
    */
enchantmentTableIsEnchantable(handler: (event: Internal.EnchantmentTableServerEventJS) => void):void,
    /**
     * @at *server*
    */
piglinPlayerBehavior(handler: (event: Internal.PiglinPlayerBehaviorEventJS) => void):void,
    /**
     * @at *server*
    */
enchantmentTableChanged(handler: (event: Internal.EnchantmentTableServerEventJS) => void):void,
    /**
     * @at *server*
    */
playerStartTrading(handler: (event: Internal.StartTradingEventJS) => void):void,
    /**
     * @at *server*
    */
updateWandererOffers(handler: (event: Internal.UpdateAbstractVillagerOffersEventJS) => void):void,
    /**
     * @at *server*
    */
villagerTrades(handler: (event: Internal.VillagerTradingEventJS) => void):void,
};
declare const MAAEvents: {
    /**
     * @at *server*
    */
cauldronCraft(handler: (event: Internal.CauldronCraftEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
ftbQuestCheckRepeatable(extra: string, handler: (event: Internal.FTBQuestCheckRepeatableJS) => void):void,
ftbQuestCheckRepeatable(handler: (event: Internal.FTBQuestCheckRepeatableJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
ftbPlayerJoinParty(handler: (event: Internal.FTBPlayerJoinPartyJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
ftbCreateParty(handler: (event: Internal.FTBCreatePartyJS) => void):void,
    /**
     * @at *server*
    */
textInputTaskSubmit(extra: string, handler: (event: Internal.TextInputTaskSubmitJS) => void):void,
textInputTaskSubmit(handler: (event: Internal.TextInputTaskSubmitJS) => void):void,
    /**
     * @at *server*
    */
ftbCustomItemFilter(extra: string, handler: (event: Internal.FTBCustomItemFilterJS) => void):void,
ftbCustomItemFilter(handler: (event: Internal.FTBCustomItemFilterJS) => void):void,
};
declare const InfinityEvents: {
    /**
     * @at *server*
    */
timeBombResetDim(handler: (event: Internal.TimeBombResetDimJS) => void):void,
    /**
     * @at *server*
    */
itemInPortal(handler: (event: Internal.ItemInPortalJS) => void):void,
    /**
     * @at *server*
    */
infinityDimAdded(handler: (event: Internal.InfinityDimAddedJS) => void):void,
};
declare const MbtoolKJSEvents: {
    /**
     * @at *client*
    */
ScreenLoadStructures(handler: (event: Internal.MbtoolKubeJsEvents$ScreenLoadStructures) => void):void,
    /**
     * @at *server*
    */
InitMbtoolStructures(handler: (event: Internal.MbtoolKubeJsEvents$InitMbtoolStructures) => void):void,
};
declare const ArchEvents: {
    /**
     * @at *startup*
    */
registry(handler: (event: Internal.ArchEventRegisterEventJS) => void):void,
    /**
     * @at *server*
    */
handleServer(extra: string, handler: (event: Internal.ProxyEventJS) => void):void,
    /**
     * @at *client*
    */
handleClient(extra: string, handler: (event: Internal.ProxyEventJS) => void):void,
    /**
     * @at *startup*
    */
handleStartup(extra: string, handler: (event: Internal.ProxyEventJS) => void):void,
};
declare const CommonAddedEvents: {
    /**
     * @at *server*
     * 
     * @cancellable
    */
entityTame(handler: (event: Internal.EntityTameEventJS) => void):void,
    /**
     * @at *server*
    */
playerClone(handler: (event: Internal.PlayerCloneEventJS) => void):void,
    /**
     * @at *server*
    */
entityEnterChunk(handler: (event: Internal.EntityEnterChunkEventJS) => void):void,
    /**
     * @at *server*
    */
playerRespawn(handler: (event: Internal.PlayerRespawnEventJS) => void):void,
    /**
     * @at *server*
    */
playerChangeDimension(handler: (event: Internal.PlayerChangeDimensionEventJS) => void):void,
};
declare const PlayerEvents: {
    /**
     * Invoked when a player opens a chest.
     * 
     * Same as `PlayerEvents.inventoryOpened`, but only for chests.
     * 
     * @at *server, client*
    */
chestOpened(extra: Internal.MenuType_<any>, handler: (event: Internal.ChestEventJS) => void):void,
chestOpened(handler: (event: Internal.ChestEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
spellPreCast(handler: (event: Internal.SpellPreCastEventJS) => void):void,
    /**
     * @at *server*
    */
loggedOut(handler: (event: Internal.SimplePlayerEventJS) => void):void,
    /**
     * @at *startup*
    */
spellSelection(handler: (event: Internal.SpellSelectionEventJS) => void):void,
    /**
     * @at *server, client*
    */
tick(handler: (event: Internal.SimplePlayerEventJS) => void):void,
    /**
     * Invoked when a player respawns.
     * 
     * The reason of respawn can be either death or returning from the end.
     * 
     * @at *server*
    */
respawned(handler: (event: Internal.PlayerRespawnedEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
manaRegen(handler: (event: Internal.ManaRegenEventJS) => void):void,
    /**
     * Invoked when a player sends a chat message.
     * 
     * If cancelled (`PlayerEvents.chat`), the message will not be sent.
     * 
     * @at *server*
    */
decorateChat(handler: (event: Internal.PlayerChatDecorateEventJS) => void):void,
    /**
     * Invoked when a player gets an advancement.
     * 
     * @at *server*
     * 
     * @cancellable
    */
advancement(extra: string, handler: (event: Internal.PlayerAdvancementEventJS) => void):void,
advancement(handler: (event: Internal.PlayerAdvancementEventJS) => void):void,
    /**
     * Invoked when a player sends a chat message.
     * 
     * If cancelled (`PlayerEvents.chat`), the message will not be sent.
     * 
     * @at *server*
     * 
     * @cancellable
    */
chat(handler: (event: Internal.PlayerChatDecorateEventJS) => void):void,
    /**
     * Invoked when a player opens a chest.
     * 
     * Same as `PlayerEvents.inventoryOpened`, but only for chests.
     * 
     * @at *server, client*
    */
chestClosed(extra: Internal.MenuType_<any>, handler: (event: Internal.ChestEventJS) => void):void,
chestClosed(handler: (event: Internal.ChestEventJS) => void):void,
    /**
     * @at *server*
    */
loggedIn(handler: (event: Internal.SimplePlayerEventJS) => void):void,
    /**
     * Invoked when a player opens or closes a container.
     * 
     * @at *server, client*
    */
inventoryClosed(extra: Internal.MenuType_<any>, handler: (event: Internal.InventoryEventJS) => void):void,
inventoryClosed(handler: (event: Internal.InventoryEventJS) => void):void,
    /**
     * Invoked when a player's inventory changes.
     * 
     * @at *server, client*
    */
inventoryChanged(extra: Internal.Item_, handler: (event: Internal.InventoryChangedEventJS) => void):void,
inventoryChanged(handler: (event: Internal.InventoryChangedEventJS) => void):void,
    /**
     * Invoked when a player opens or closes a container.
     * 
     * @at *server, client*
    */
inventoryOpened(extra: Internal.MenuType_<any>, handler: (event: Internal.InventoryEventJS) => void):void,
inventoryOpened(handler: (event: Internal.InventoryEventJS) => void):void,
    /**
     * @at *server*
    */
spellOnCast(handler: (event: Internal.SpellOnCastEventJS) => void):void,
    /**
     * @at *server*
    */
changeMana(handler: (event: Internal.ChangeManaEventJS) => void):void,
};
declare const FTBChunksEvents: {
    /**
     * @at *server*
     * 
     * @cancellable
    */
before(extra: string, handler: (event: Internal.BeforeEventJS) => void):void,
    /**
     * @at *server*
    */
after(extra: string, handler: (event: Internal.AfterEventJS) => void):void,
};
declare const CapabilityEvents: {
    /**
     * @at *startup*
    */
dynamicItem(handler: (event: Internal.DynamicItemStackEventJS) => void):void,
    /**
     * @at *startup*
    */
blockEntity(handler: (event: Internal.BlockEntityCapEventJS) => void):void,
    /**
     * @at *startup*
    */
dynamicEntity(handler: (event: Internal.DynamicEntityEventJS) => void):void,
    /**
     * @at *startup*
    */
dynamicBE(handler: (event: Internal.DynamicBEEventJS) => void):void,
    /**
     * @at *startup*
    */
entity(handler: (event: Internal.EntityCapEventJS) => void):void,
};
declare const LootJS: {
    /**
     * @at *server*
    */
modifiers(handler: (event: Internal.LootModificationEventJS) => void):void,
};
declare const ItemEvents: {
    /**
     * Invoked when a player right clicks with an item **without targeting anything**.
     * 
     * Not to be confused with `BlockEvents.rightClick` or `ItemEvents.entityInteracted`.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
rightClicked(extra: Internal.Item_, handler: (event: Internal.ItemClickedEventJS) => void):void,
rightClicked(handler: (event: Internal.ItemClickedEventJS) => void):void,
    /**
     * Invoked when a player crafts an item.
     * 
     * @at *server, client*
    */
crafted(extra: Internal.Item_, handler: (event: Internal.ItemCraftedEventJS) => void):void,
crafted(handler: (event: Internal.ItemCraftedEventJS) => void):void,
    /**
     * Invoked when a player drops an item.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
dropped(extra: Internal.Item_, handler: (event: Internal.ItemDroppedEventJS) => void):void,
dropped(handler: (event: Internal.ItemDroppedEventJS) => void):void,
    /**
     * Invoked when registering handlers for item tooltips.
     * 
     * `text` can be a component or a list of components.
     * 
     * @at *client*
    */
tooltip(handler: (event: Internal.ItemTooltipEventJS) => void):void,
    /**
     * @at *startup*
    */
modelProperties(handler: (event: Internal.ItemModelPropertiesEventJS) => void):void,
    /**
     * Invoked when a player right clicks with an item **without targeting anything**.
     * 
     * Not to be confused with `BlockEvents.rightClick` or `ItemEvents.entityInteracted`.
     * 
     * @at *server, client*
    */
firstRightClicked(extra: Internal.Item_, handler: (event: Internal.ItemClickedEventJS) => void):void,
firstRightClicked(handler: (event: Internal.ItemClickedEventJS) => void):void,
    /**
     * Invoked after all items are registered to modify them.
     * 
     * @at *startup*
    */
modification(handler: (event: Internal.ItemModificationEventJS) => void):void,
    /**
     * Invoked when a player picks up an item. Cancelling (in `ItemEvents.canPickUp`) will prevent the item from being picked up.
     * 
     * @at *server, client*
    */
pickedUp(extra: Internal.Item_, handler: (event: Internal.ItemPickedUpEventJS) => void):void,
pickedUp(handler: (event: Internal.ItemPickedUpEventJS) => void):void,
    /**
     * @at *server, client*
    */
destroyed(extra: Internal.Item_, handler: (event: Internal.ItemDestroyedEventJS) => void):void,
destroyed(handler: (event: Internal.ItemDestroyedEventJS) => void):void,
    /**
     * Invoked when a player right clicks on an entity.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
entityInteracted(extra: Internal.Item_, handler: (event: Internal.ItemEntityInteractedEventJS) => void):void,
entityInteracted(handler: (event: Internal.ItemEntityInteractedEventJS) => void):void,
    /**
     * Invoked when the game is starting up and the item tool tiers are being registered.
     * 
     * @at *startup*
    */
toolTierRegistry(handler: (event: Internal.ItemToolTierRegistryEventJS) => void):void,
    /**
     * Invoked when an entity eats food.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
foodEaten(extra: Internal.Item_, handler: (event: Internal.FoodEatenEventJS) => void):void,
foodEaten(handler: (event: Internal.FoodEatenEventJS) => void):void,
    /**
     * Invoked when a player right clicks with an item **without targeting anything**.
     * 
     * Not to be confused with `BlockEvents.rightClick` or `ItemEvents.entityInteracted`.
     * 
     * @at *server, client*
    */
firstLeftClicked(extra: Internal.Item_, handler: (event: Internal.ItemClickedEventJS) => void):void,
firstLeftClicked(handler: (event: Internal.ItemClickedEventJS) => void):void,
    /**
     * Invoked when the game is starting up and the armor tier registry is being built.
     * 
     * @at *startup*
    */
armorTierRegistry(handler: (event: Internal.ItemArmorTierRegistryEventJS) => void):void,
    /**
     * Invoked when a player picks up an item. Cancelling (in `ItemEvents.canPickUp`) will prevent the item from being picked up.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
canPickUp(extra: Internal.Item_, handler: (event: Internal.ItemPickedUpEventJS) => void):void,
canPickUp(handler: (event: Internal.ItemPickedUpEventJS) => void):void,
    /**
     * Invoked when an item is smelted by a player.
     * 
     * @at *server, client*
    */
smelted(extra: Internal.Item_, handler: (event: Internal.ItemSmeltedEventJS) => void):void,
smelted(handler: (event: Internal.ItemSmeltedEventJS) => void):void,
};
declare const LevelEvents: {
    /**
     * @at *server*
    */
loaded(extra: string, handler: (event: Internal.SimpleLevelEventJS) => void):void,
loaded(handler: (event: Internal.SimpleLevelEventJS) => void):void,
    /**
     * @at *server*
    */
unloaded(extra: string, handler: (event: Internal.SimpleLevelEventJS) => void):void,
unloaded(handler: (event: Internal.SimpleLevelEventJS) => void):void,
    /**
     * Invoked right before an explosion happens.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
beforeExplosion(handler: (event: Internal.ExplosionEventJS$Before) => void):void,
    /**
     * @at *server, client*
    */
tick(extra: string, handler: (event: Internal.SimpleLevelEventJS) => void):void,
tick(handler: (event: Internal.SimpleLevelEventJS) => void):void,
    /**
     * Invoked right after an explosion happens.
     * 
     * @at *server, client*
    */
afterExplosion(handler: (event: Internal.ExplosionEventJS$After) => void):void,
};
declare const CustomMachineryEvents: {
    /**
     * @at *server*
    */
upgrades(handler: (event: Internal.CustomMachineUpgradeJSBuilder$UpgradeEvent) => void):void,
};
declare const AnimationJS: {
    /**
     * @at *client*
     * 
     * @cancellable
    */
playerRenderer(handler: (event: net.liopyu.animationjs.events.PlayerRenderer) => void):void,
    /**
     * @at *client*
    */
armRenderer(handler: (event: Internal.ArmRenderEvent) => void):void,
    /**
     * @at *server*
    */
universalController(handler: (event: Internal.UniversalController) => void):void,
    /**
     * @at *client*
     * 
     * @cancellable
    */
handRenderer(handler: (event: Internal.HandRenderEvent) => void):void,
    /**
     * Initializes a new PlayerModelEvent with the given player and animation context. This event provides access to the player model and various animation parameters during the setup animation phase.
     * Example Usage:
     * ```javascript
     * AnimationJS.playerModel(event => {
     *     const { playerModel, entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch } = event;
     *     // Use the playerModel and animation parameters as needed
     * });
     * ```
     * Parameters:
     * - player: The player entity associated with this event.
     * - playerModelContext: The context containing the player model and animation parameters.
     * 
     * @at *client*
    */
playerModel(handler: (event: Internal.PlayerModelEvent) => void):void,
};
declare const MusicEvents: {
    /**
     * @at *client*
    */
chooseMusic(handler: (event: Internal.ChooseMusicEvent) => void):void,
};
declare const Files: {
    /**
     * @at *server*
    */
fileChanged(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileRenamed(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
filesMerged(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
directoryDeleted(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileAccessDenied(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileBackupCreated(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileDeleted(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileCopied(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
directoryCreated(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
filePatternMatched(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileCreated(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileSizeThreshold(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileMoved(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileContentChangedSignificantly(handler: (event: Internal.FileEventJS) => void):void,
    /**
     * @at *server*
    */
fileWatchStopped(handler: (event: Internal.FileEventJS) => void):void,
};
declare const CreateEvents: {
    /**
     * @at *startup*
    */
boilerHeatHandler(handler: (event: Internal.BoilerHeaterHandlerEvent) => void):void,
    /**
     * @at *startup*
    */
pipeFluidEffect(handler: (event: Internal.SpecialFluidHandlerEvent) => void):void,
    /**
     * @at *startup*
    */
spoutHandler(handler: (event: Internal.SpecialSpoutHandlerEvent) => void):void,
};
declare const TitlesEvent: {
    /**
     * @at *server*
    */
onTitleRegistry(handler: (event: Internal.TitleRegistryEventJS) => void):void,
};
declare const CuriosEvents: {
    /**
     * @at *client*
    */
registerRenderer(handler: (event: Internal.RegisterCuriosRendererEventJS) => void):void,
};
declare const KubeLoaderEvents: {
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
tridentReleased(extra: Internal.Item_, handler: (event: Internal.TridentReleased) => void):void,
tridentReleased(handler: (event: Internal.TridentReleased) => void):void,
    /**
     * This event will be triggered at every tick you right-click on.
     * "ItemEvents.rightClicked" has a 10 tick interval.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
rightClicked(extra: Internal.Item_, handler: (event: Internal.KLRightclickedEventJS) => void):void,
rightClicked(handler: (event: Internal.KLRightclickedEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
itemHurt(extra: Internal.Item_, handler: (event: Internal.ItemHurtEventJS) => void):void,
itemHurt(handler: (event: Internal.ItemHurtEventJS) => void):void,
};
declare const WorldgenEvents: {
    /**
     * @at *startup*
    */
add(handler: (event: Internal.AddWorldgenEventJS) => void):void,
    /**
     * @at *startup*
    */
remove(handler: (event: Internal.RemoveWorldgenEventJS) => void):void,
};
declare const NetworkEvents: {
    /**
     * Invoked when a network packet is received.
     * 
     * Note that the behaviour of this event is depending on the **script type**.
     * 
     * In `server_scripts`, this event is invoked on the server side when a packet is received from a client.
     * 
     * In `client_scripts`, this event is invoked on the client side when a packet is received from the server.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
dataReceived(extra: string, handler: (event: Internal.NetworkEventJS) => void):void,
};
declare const AStageEvents: {
    /**
     * @at *server*
    */
removed(extra: string, handler: (event: Internal.StageRemovedEventJS) => void):void,
removed(handler: (event: Internal.StageRemovedEventJS) => void):void,
    /**
     * @at *server*
    */
added(extra: string, handler: (event: Internal.StageAddedEventJS) => void):void,
added(handler: (event: Internal.StageAddedEventJS) => void):void,
};
declare const ChiselEvents: {
    /**
     * @at *server*
    */
modifyGroups(handler: (event: Internal.ModifyCarvingGroupsEvent) => void):void,
};
declare const JEIEvents: {
    /**
     * @at *client*
    */
hideItems(handler: (event: Internal.HideJEIEventJS<any>) => void):void,
    /**
     * @at *client*
    */
addFluids(handler: (event: Internal.AddJEIEventJS<any>) => void):void,
    /**
     * @at *client*
    */
hideFluids(handler: (event: Internal.HideJEIEventJS<any>) => void):void,
    /**
     * @at *client*
    */
removeRecipes(handler: (event: Internal.RemoveJEIRecipesEvent) => void):void,
    /**
     * @at *client*
    */
removeCategories(handler: (event: Internal.RemoveJEICategoriesEvent) => void):void,
    /**
     * @at *client*
    */
information(handler: (event: Internal.InformationJEIEventJS) => void):void,
    /**
     * @at *client*
    */
hideCustom(handler: (event: Internal.HideCustomJEIEventJS) => void):void,
    /**
     * @at *client*
    */
subtypes(handler: (event: Internal.JEISubtypesEventJS) => void):void,
    /**
     * @at *client*
    */
addItems(handler: (event: Internal.AddJEIEventJS<any>) => void):void,
};
declare const EntityJSEvents: {
    /**
     * @at *server*
    */
buildBrain(extra: string, handler: (event: Internal.BuildBrainEventJS<any>) => void):void,
    /**
     * @at *startup*
    */
modifyEntity(handler: (event: Internal.EntityModificationEventJS) => void):void,
    /**
     * @at *server*
    */
addGoalSelectors(extra: string, handler: (event: Internal.AddGoalSelectorsEventJS<any>) => void):void,
    /**
     * This event is fired during entity creation and is responsible
     * for adding the `MemoryModuleType` and `SensorType`s the used
     * by the entity.
     * 
     * This is only posted for entities made through a builder
     * 
     * @at *server*
    */
buildBrainProvider(extra: string, handler: (event: Internal.BuildBrainProviderEventJS<any>) => void):void,
    /**
     * @at *startup*
    */
attributes(handler: (event: Internal.ModifyAttributeEventJS) => void):void,
    /**
     * @at *startup*
    */
spawnPlacement(handler: (event: Internal.RegisterSpawnPlacementsEventJS) => void):void,
    /**
     * @at *server*
    */
addGoals(extra: string, handler: (event: Internal.AddGoalTargetsEventJS<any>) => void):void,
    /**
     * @at *startup*
    */
createAttributes(handler: (event: Internal.AttributeCreationEventJS) => void):void,
    /**
     * @at *server*
    */
biomeSpawns(handler: (event: Internal.BiomeSpawnsEventJS) => void):void,
};
declare const JEIAddedEvents: {
    /**
     * @at *client*
    */
registerRecipeCatalysts(handler: (event: Internal.RegisterRecipeCatalystsEventJS) => void):void,
    /**
     * @at *client*
    */
registerRecipes(handler: (event: Internal.RegisterRecipesEventJS) => void):void,
    /**
     * @at *client*
    */
registerVanillaCategoryExtensions(handler: (event: Internal.RegisterVanillaCategoryExtensionsEventJS) => void):void,
    /**
     * @at *client*
    */
registerIngredients(handler: (event: Internal.RegisterIngredientsEventJS) => void):void,
    /**
     * @at *client*
    */
onRuntimeAvailable(handler: (event: Internal.OnRuntimeAvailableEventJS) => void):void,
    /**
     * @at *client*
    */
registerGUIHandlers(handler: (event: Internal.RegisterGUIHandlersEventJS) => void):void,
    /**
     * @at *client*
    */
registerItemSubtypes(handler: (event: Internal.RegisterItemSubtypeEventJS) => void):void,
    /**
     * @at *client*
    */
registerAdvanced(handler: (event: Internal.RegisterAdvancedEventJS) => void):void,
    /**
     * @at *client*
    */
registerFluidSubtypes(handler: (event: Internal.RegisterFluidSubtypeEventJS) => void):void,
    /**
     * @at *client*
    */
registerCategories(handler: (event: Internal.RegisterCategoriesEventJS) => void):void,
    /**
     * @at *client*
    */
registerRecipeTransferHandlers(handler: (event: Internal.RegisterRecipeTransferHandlersEventJS) => void):void,
};
declare const ProbeJSEvents: {
    /**
     * @at *server*
    */
fileSaved(extra: string, handler: (event: Internal.VSCodeFileSavedEventJS) => void):void,
fileSaved(handler: (event: Internal.VSCodeFileSavedEventJS) => void):void,
    /**
     * @at *server*
    */
generateDoc(handler: (event: Internal.DocGenerationEventJS) => void):void,
};
declare const BlockEntityEvents: {
    /**
     * @at *server*
    */
loaded(extra: Internal.Block_, handler: (event: Internal.BlockEntityEventJS) => void):void,
loaded(handler: (event: Internal.BlockEntityEventJS) => void):void,
    /**
     * @at *server*
    */
unloaded(extra: Internal.Block_, handler: (event: Internal.BlockEntityEventJS) => void):void,
unloaded(handler: (event: Internal.BlockEntityEventJS) => void):void,
    /**
     * @at *server*
    */
removed(extra: Internal.Block_, handler: (event: Internal.BlockEntityEventJS) => void):void,
removed(handler: (event: Internal.BlockEntityEventJS) => void):void,
    /**
     * @at *server*
    */
added(extra: Internal.Block_, handler: (event: Internal.BlockEntityEventJS) => void):void,
added(handler: (event: Internal.BlockEntityEventJS) => void):void,
    /**
     * @at *server, client*
    */
tick(extra: Internal.Block_, handler: (event: Internal.BlockEntityEventJS) => void):void,
tick(handler: (event: Internal.BlockEntityEventJS) => void):void,
};
declare const ChestCavityEvents: {
    /**
     * @at *server*
    */
updateOrganScore(handler: (event: Internal.UpdateOrganScoreJS) => void):void,
    /**
     * @at *server*
    */
organAddStatusEffect(handler: (event: Internal.OrganAddStatusEffectJS) => void):void,
    /**
     * @at *server*
    */
openedEntityTick(handler: (event: Internal.OpenedEntityTickJS) => void):void,
    /**
     * @at *server*
    */
evaluateChestCavity(handler: (event: Internal.EvaluateChestCavityJS) => void):void,
};
declare const JadeEvents: {
    /**
     * @at *startup*
    */
onCommonRegistration(handler: (event: Internal.WailaCommonRegistrationEventJS) => void):void,
    /**
     * @at *client*
    */
onClientRegistration(handler: (event: Internal.WailaClientRegistrationEventJS) => void):void,
};
declare const TetraJSEvents: {
    /**
     * @at *server*
    */
createArrow(extra: string, handler: (event: Internal.CreateArrowEventJS) => void):void,
createArrow(handler: (event: Internal.CreateArrowEventJS) => void):void,
    /**
     * @at *client*
    */
registerStatSorter(handler: (event: Internal.StatSorterRegisterEventJS) => void):void,
    /**
     * @at *client*
    */
workbenchTileUpdateSchematicList(handler: (event: Internal.WorkbenchTileUpdateSchematicListJS) => void):void,
    /**
     * @at *server, client*
    */
workbenchTileCraft(handler: (event: Internal.WorkbenchTileCraftEventJS) => void):void,
    /**
     * @at *startup*
    */
registerEnchantAspect(handler: (event: Internal.EnchantAspectRegisterEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
hammerBlockCraftConsumeTool(handler: (event: Internal.HammerBlockCraftConsumeToolJS) => void):void,
    /**
     * @at *client*
    */
registerStatBar(handler: (event: Internal.StatBarRegisterEventJS) => void):void,
};
declare const ISSEvents: {
    /**
     * @at *startup*
    */
modifySpell(handler: (event: Internal.SpellModificationEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
entitySpellPreCast(handler: (event: Internal.EntitySpellPreCastEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
spellPreCast(handler: (event: Internal.SpellPreCastEventJS) => void):void,
    /**
     * @at *startup*
    */
spellSelection(handler: (event: Internal.SpellSelectionEventJS) => void):void,
    /**
     * @at *server*
    */
spellOnCast(handler: (event: Internal.SpellOnCastEventJS) => void):void,
    /**
     * @at *server*
    */
entitySpellOnCast(handler: (event: Internal.EntitySpellCastEventJS) => void):void,
    /**
     * @at *server*
    */
changeMana(handler: (event: Internal.ChangeManaEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
manaRegen(handler: (event: Internal.ManaRegenEventJS) => void):void,
};
declare const OriginEvents: {
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginItemAction(extra: string, handler: (event: Internal.ItemEventKjsItemAction) => void):void,
OriginItemAction(handler: (event: Internal.ItemEventKjsItemAction) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginBlockCondition(extra: string, handler: (event: Internal.BlockEventKjsBlockCondition) => void):void,
OriginBlockCondition(handler: (event: Internal.BlockEventKjsBlockCondition) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginBlockAction(extra: string, handler: (event: Internal.BlockEventKjsBlockAction) => void):void,
OriginBlockAction(handler: (event: Internal.BlockEventKjsBlockAction) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginBiEntCondition(extra: string, handler: (event: Internal.PlayerEventKjsBiEntityCondition) => void):void,
OriginBiEntCondition(handler: (event: Internal.PlayerEventKjsBiEntityCondition) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginEntCondition(extra: string, handler: (event: Internal.PlayerEventKjsEntityCondition) => void):void,
OriginEntCondition(handler: (event: Internal.PlayerEventKjsEntityCondition) => void):void,
    /**
     * @at *server*
    */
OriginChanged(handler: (event: Internal.OriginChangedJS) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginBiEntAction(extra: string, handler: (event: Internal.PlayerEventKjsBiEntityAction) => void):void,
OriginBiEntAction(handler: (event: Internal.PlayerEventKjsBiEntityAction) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginItemCondition(extra: string, handler: (event: Internal.ItemEventKjsItemCondition) => void):void,
OriginItemCondition(handler: (event: Internal.ItemEventKjsItemCondition) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
OriginEntAction(extra: string, handler: (event: Internal.PlayerEventKjsEntityAction) => void):void,
OriginEntAction(handler: (event: Internal.PlayerEventKjsEntityAction) => void):void,
};
declare const EntityEvents: {
    /**
     * Invoked when an entity is about to be added to the world.
     * 
     * This event also fires for existing entities when they are loaded from a save.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
spawned(extra: Internal.EntityType_<any>, handler: (event: Internal.EntitySpawnedEventJS) => void):void,
spawned(handler: (event: Internal.EntitySpawnedEventJS) => void):void,
    /**
     * @at *server, client*
     * 
     * @cancellable
    */
drops(extra: Internal.EntityType_<any>, handler: (event: Internal.LivingEntityDropsEventJS) => void):void,
drops(handler: (event: Internal.LivingEntityDropsEventJS) => void):void,
    /**
     * Invoked before an entity is spawned into the world.
     * 
     * Only entities from a `BaseSpawner` or world generation will trigger this event.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
checkSpawn(extra: Internal.EntityType_<any>, handler: (event: Internal.CheckLivingEntitySpawnEventJS) => void):void,
checkSpawn(handler: (event: Internal.CheckLivingEntitySpawnEventJS) => void):void,
    /**
     * Invoked before a living entity dies.
     * 
     * **NOTE**: You need to set hp to > 0 besides cancelling the event to prevent the entity from dying.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
death(extra: Internal.EntityType_<any>, handler: (event: Internal.LivingEntityDeathEventJS) => void):void,
death(handler: (event: Internal.LivingEntityDeathEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
spellPreCast(handler: (event: Internal.EntitySpellPreCastEventJS) => void):void,
    /**
     * @at *server*
    */
spellOnCast(handler: (event: Internal.EntitySpellCastEventJS) => void):void,
    /**
     * Invoked before an entity is hurt by a damage source.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
hurt(extra: Internal.EntityType_<any>, handler: (event: Internal.LivingEntityHurtEventJS) => void):void,
hurt(handler: (event: Internal.LivingEntityHurtEventJS) => void):void,
};
declare const ItemEntityEvents: {
    /**
     * @at *server*
     * 
     * @cancellable
    */
spawned(extra: Internal.Item_, handler: (event: Internal.ItemEntityEventJS) => void):void,
spawned(handler: (event: Internal.ItemEntityEventJS) => void):void,
    /**
     * @at *server*
    */
removed(extra: Internal.Item_, handler: (event: Internal.ItemEntityEventJS) => void):void,
removed(handler: (event: Internal.ItemEntityEventJS) => void):void,
    /**
     * @at *server, client*
    */
tick(extra: Internal.Item_, handler: (event: Internal.ItemEntityEventJS) => void):void,
tick(handler: (event: Internal.ItemEntityEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
hurt(extra: Internal.Item_, handler: (event: Internal.ItemEntityHurtEventJS) => void):void,
hurt(handler: (event: Internal.ItemEntityHurtEventJS) => void):void,
};
declare const RenderJSEvents: {
    /**
     * @at *client*
    */
changeMoonColor(handler: (event: Internal.RenderJSRenderLivingEvent) => void):void,
    /**
     * @at *client*
    */
AddGuiRender(handler: (event: Internal.AddGuiRenderEvent) => void):void,
    /**
     * @at *client*
    */
bindCustomMoonTexture(handler: (event: Internal.RenderJSRenderLivingEvent) => void):void,
    /**
     * @at *client*
    */
modifyMoonSize(handler: (event: Internal.RenderJSRenderLivingEvent) => void):void,
    /**
     * @at *client*
    */
RegisterItemDecorations(handler: (event: Internal.ItemDecorationsRegisterEvent) => void):void,
    /**
     * @at *client*
    */
AddWorldRender(handler: (event: Internal.AddWorldRenderEvent) => void):void,
    /**
     * @at *client*
    */
onLivingRender(handler: (event: Internal.RenderJSRenderLivingEvent) => void):void,
};
declare const ClientEvents: {
    /**
     * @at *startup*
    */
init(handler: (event: Internal.ClientInitEventJS) => void):void,
    /**
     * Invoked when the debug info is rendered.
     * 
     * @at *client*
    */
rightDebugInfo(handler: (event: Internal.DebugInfoEventJS) => void):void,
    /**
     * Invoked when the debug info is rendered.
     * 
     * @at *client*
    */
leftDebugInfo(handler: (event: Internal.DebugInfoEventJS) => void):void,
    /**
     * @at *client*
    */
loggedIn(handler: (event: Internal.ClientEventJS) => void):void,
    /**
     * @at *client*
    */
atlasSpriteRegistry(extra: string, handler: (event: Internal.AtlasSpriteRegistryEventJS) => void):void,
    /**
     * @at *client*
    */
loggedOut(handler: (event: Internal.ClientEventJS) => void):void,
    /**
     * @at *client*
    */
paintScreen(handler: (event: Internal.PaintScreenEventJS) => void):void,
    /**
     * @at *client*
    */
tick(handler: (event: Internal.ClientEventJS) => void):void,
    /**
     * @at *client*
    */
painterUpdated(handler: (event: Internal.ClientEventJS) => void):void,
    /**
     * @at *client*
    */
lang(extra: string, handler: (event: Internal.LangEventJS) => void):void,
    /**
     * @at *client*
    */
highPriorityAssets(handler: (event: Internal.GenerateClientAssetsEventJS) => void):void,
};
declare const StartupEvents: {
    /**
     * @at *startup*
    */
init(handler: (event: Internal.StartupEventJS) => void):void,
registry(type: "minecraft:sound_event", handler: (event: Registry.SoundEvent) => void):void,
registry(type: "sound_event", handler: (event: Registry.SoundEvent) => void):void,
registry(type: "minecraft:fluid", handler: (event: Registry.Fluid) => void):void,
registry(type: "fluid", handler: (event: Registry.Fluid) => void):void,
registry(type: "minecraft:mob_effect", handler: (event: Registry.MobEffect) => void):void,
registry(type: "mob_effect", handler: (event: Registry.MobEffect) => void):void,
registry(type: "minecraft:block", handler: (event: Registry.Block) => void):void,
registry(type: "block", handler: (event: Registry.Block) => void):void,
registry(type: "minecraft:enchantment", handler: (event: Registry.Enchantment) => void):void,
registry(type: "enchantment", handler: (event: Registry.Enchantment) => void):void,
registry(type: "minecraft:entity_type", handler: (event: Registry.EntityType) => void):void,
registry(type: "entity_type", handler: (event: Registry.EntityType) => void):void,
registry(type: "minecraft:item", handler: (event: Registry.Item) => void):void,
registry(type: "item", handler: (event: Registry.Item) => void):void,
registry(type: "minecraft:potion", handler: (event: Registry.Potion) => void):void,
registry(type: "potion", handler: (event: Registry.Potion) => void):void,
registry(type: "minecraft:particle_type", handler: (event: Registry.ParticleType) => void):void,
registry(type: "particle_type", handler: (event: Registry.ParticleType) => void):void,
registry(type: "minecraft:block_entity_type", handler: (event: Registry.BlockEntityType) => void):void,
registry(type: "block_entity_type", handler: (event: Registry.BlockEntityType) => void):void,
registry(type: "minecraft:painting_variant", handler: (event: Registry.PaintingVariant) => void):void,
registry(type: "painting_variant", handler: (event: Registry.PaintingVariant) => void):void,
registry(type: "minecraft:custom_stat", handler: (event: Registry.CustomStat) => void):void,
registry(type: "custom_stat", handler: (event: Registry.CustomStat) => void):void,
registry(type: "minecraft:chunk_status", handler: (event: Registry.ChunkStatus) => void):void,
registry(type: "chunk_status", handler: (event: Registry.ChunkStatus) => void):void,
registry(type: "minecraft:rule_test", handler: (event: Registry.RuleTest) => void):void,
registry(type: "rule_test", handler: (event: Registry.RuleTest) => void):void,
registry(type: "minecraft:pos_rule_test", handler: (event: Registry.PosRuleTest) => void):void,
registry(type: "pos_rule_test", handler: (event: Registry.PosRuleTest) => void):void,
registry(type: "minecraft:menu", handler: (event: Registry.Menu) => void):void,
registry(type: "menu", handler: (event: Registry.Menu) => void):void,
registry(type: "minecraft:recipe_type", handler: (event: Registry.RecipeType) => void):void,
registry(type: "recipe_type", handler: (event: Registry.RecipeType) => void):void,
registry(type: "minecraft:recipe_serializer", handler: (event: Registry.RecipeSerializer) => void):void,
registry(type: "recipe_serializer", handler: (event: Registry.RecipeSerializer) => void):void,
registry(type: "minecraft:attribute", handler: (event: Registry.Attribute) => void):void,
registry(type: "attribute", handler: (event: Registry.Attribute) => void):void,
registry(type: "minecraft:game_event", handler: (event: Registry.GameEvent) => void):void,
registry(type: "game_event", handler: (event: Registry.GameEvent) => void):void,
registry(type: "minecraft:position_source_type", handler: (event: Registry.PositionSourceType) => void):void,
registry(type: "position_source_type", handler: (event: Registry.PositionSourceType) => void):void,
registry(type: "minecraft:stat_type", handler: (event: Registry.StatType) => void):void,
registry(type: "stat_type", handler: (event: Registry.StatType) => void):void,
registry(type: "minecraft:villager_type", handler: (event: Registry.VillagerType) => void):void,
registry(type: "villager_type", handler: (event: Registry.VillagerType) => void):void,
registry(type: "minecraft:villager_profession", handler: (event: Registry.VillagerProfession) => void):void,
registry(type: "villager_profession", handler: (event: Registry.VillagerProfession) => void):void,
registry(type: "minecraft:point_of_interest_type", handler: (event: Registry.PointOfInterestType) => void):void,
registry(type: "point_of_interest_type", handler: (event: Registry.PointOfInterestType) => void):void,
registry(type: "minecraft:memory_module_type", handler: (event: Registry.MemoryModuleType) => void):void,
registry(type: "memory_module_type", handler: (event: Registry.MemoryModuleType) => void):void,
registry(type: "minecraft:sensor_type", handler: (event: Registry.SensorType) => void):void,
registry(type: "sensor_type", handler: (event: Registry.SensorType) => void):void,
registry(type: "minecraft:schedule", handler: (event: Registry.Schedule) => void):void,
registry(type: "schedule", handler: (event: Registry.Schedule) => void):void,
registry(type: "minecraft:activity", handler: (event: Registry.Activity) => void):void,
registry(type: "activity", handler: (event: Registry.Activity) => void):void,
registry(type: "minecraft:loot_pool_entry_type", handler: (event: Registry.LootPoolEntryType) => void):void,
registry(type: "loot_pool_entry_type", handler: (event: Registry.LootPoolEntryType) => void):void,
registry(type: "minecraft:loot_function_type", handler: (event: Registry.LootFunctionType) => void):void,
registry(type: "loot_function_type", handler: (event: Registry.LootFunctionType) => void):void,
registry(type: "minecraft:loot_condition_type", handler: (event: Registry.LootConditionType) => void):void,
registry(type: "loot_condition_type", handler: (event: Registry.LootConditionType) => void):void,
registry(type: "minecraft:loot_number_provider_type", handler: (event: Registry.LootNumberProviderType) => void):void,
registry(type: "loot_number_provider_type", handler: (event: Registry.LootNumberProviderType) => void):void,
registry(type: "minecraft:loot_nbt_provider_type", handler: (event: Registry.LootNbtProviderType) => void):void,
registry(type: "loot_nbt_provider_type", handler: (event: Registry.LootNbtProviderType) => void):void,
registry(type: "minecraft:loot_score_provider_type", handler: (event: Registry.LootScoreProviderType) => void):void,
registry(type: "loot_score_provider_type", handler: (event: Registry.LootScoreProviderType) => void):void,
registry(type: "minecraft:command_argument_type", handler: (event: Registry.CommandArgumentType) => void):void,
registry(type: "command_argument_type", handler: (event: Registry.CommandArgumentType) => void):void,
registry(type: "minecraft:dimension_type", handler: (event: Registry.DimensionType) => void):void,
registry(type: "dimension_type", handler: (event: Registry.DimensionType) => void):void,
registry(type: "minecraft:dimension", handler: (event: Registry.Dimension) => void):void,
registry(type: "dimension", handler: (event: Registry.Dimension) => void):void,
registry(type: "minecraft:float_provider_type", handler: (event: Registry.FloatProviderType) => void):void,
registry(type: "float_provider_type", handler: (event: Registry.FloatProviderType) => void):void,
registry(type: "minecraft:int_provider_type", handler: (event: Registry.IntProviderType) => void):void,
registry(type: "int_provider_type", handler: (event: Registry.IntProviderType) => void):void,
registry(type: "minecraft:height_provider_type", handler: (event: Registry.HeightProviderType) => void):void,
registry(type: "height_provider_type", handler: (event: Registry.HeightProviderType) => void):void,
registry(type: "minecraft:block_predicate_type", handler: (event: Registry.BlockPredicateType) => void):void,
registry(type: "block_predicate_type", handler: (event: Registry.BlockPredicateType) => void):void,
registry(type: "minecraft:worldgen/noise_settings", handler: (event: Registry.WorldgenNoiseSettings) => void):void,
registry(type: "worldgen.noise_settings", handler: (event: Registry.WorldgenNoiseSettings) => void):void,
registry(type: "minecraft:worldgen/configured_carver", handler: (event: Registry.WorldgenConfiguredCarver) => void):void,
registry(type: "worldgen.configured_carver", handler: (event: Registry.WorldgenConfiguredCarver) => void):void,
registry(type: "minecraft:worldgen/configured_feature", handler: (event: Registry.WorldgenConfiguredFeature) => void):void,
registry(type: "worldgen.configured_feature", handler: (event: Registry.WorldgenConfiguredFeature) => void):void,
registry(type: "minecraft:worldgen/placed_feature", handler: (event: Registry.WorldgenPlacedFeature) => void):void,
registry(type: "worldgen.placed_feature", handler: (event: Registry.WorldgenPlacedFeature) => void):void,
registry(type: "minecraft:worldgen/structure", handler: (event: Registry.WorldgenStructure) => void):void,
registry(type: "worldgen.structure", handler: (event: Registry.WorldgenStructure) => void):void,
registry(type: "minecraft:worldgen/structure_set", handler: (event: Registry.WorldgenStructureSet) => void):void,
registry(type: "worldgen.structure_set", handler: (event: Registry.WorldgenStructureSet) => void):void,
registry(type: "minecraft:worldgen/processor_list", handler: (event: Registry.WorldgenProcessorList) => void):void,
registry(type: "worldgen.processor_list", handler: (event: Registry.WorldgenProcessorList) => void):void,
registry(type: "minecraft:worldgen/template_pool", handler: (event: Registry.WorldgenTemplatePool) => void):void,
registry(type: "worldgen.template_pool", handler: (event: Registry.WorldgenTemplatePool) => void):void,
registry(type: "minecraft:worldgen/biome", handler: (event: Registry.WorldgenBiome) => void):void,
registry(type: "worldgen.biome", handler: (event: Registry.WorldgenBiome) => void):void,
registry(type: "minecraft:worldgen/noise", handler: (event: Registry.WorldgenNoise) => void):void,
registry(type: "worldgen.noise", handler: (event: Registry.WorldgenNoise) => void):void,
registry(type: "minecraft:worldgen/density_function", handler: (event: Registry.WorldgenDensityFunction) => void):void,
registry(type: "worldgen.density_function", handler: (event: Registry.WorldgenDensityFunction) => void):void,
registry(type: "minecraft:worldgen/world_preset", handler: (event: Registry.WorldgenWorldPreset) => void):void,
registry(type: "worldgen.world_preset", handler: (event: Registry.WorldgenWorldPreset) => void):void,
registry(type: "minecraft:worldgen/flat_level_generator_preset", handler: (event: Registry.WorldgenFlatLevelGeneratorPreset) => void):void,
registry(type: "worldgen.flat_level_generator_preset", handler: (event: Registry.WorldgenFlatLevelGeneratorPreset) => void):void,
registry(type: "minecraft:worldgen/carver", handler: (event: Registry.WorldgenCarver) => void):void,
registry(type: "worldgen.carver", handler: (event: Registry.WorldgenCarver) => void):void,
registry(type: "minecraft:worldgen/feature", handler: (event: Registry.WorldgenFeature) => void):void,
registry(type: "worldgen.feature", handler: (event: Registry.WorldgenFeature) => void):void,
registry(type: "minecraft:worldgen/structure_placement", handler: (event: Registry.WorldgenStructurePlacement) => void):void,
registry(type: "worldgen.structure_placement", handler: (event: Registry.WorldgenStructurePlacement) => void):void,
registry(type: "minecraft:worldgen/structure_piece", handler: (event: Registry.WorldgenStructurePiece) => void):void,
registry(type: "worldgen.structure_piece", handler: (event: Registry.WorldgenStructurePiece) => void):void,
registry(type: "minecraft:worldgen/structure_type", handler: (event: Registry.WorldgenStructureType) => void):void,
registry(type: "worldgen.structure_type", handler: (event: Registry.WorldgenStructureType) => void):void,
registry(type: "minecraft:worldgen/placement_modifier_type", handler: (event: Registry.WorldgenPlacementModifierType) => void):void,
registry(type: "worldgen.placement_modifier_type", handler: (event: Registry.WorldgenPlacementModifierType) => void):void,
registry(type: "minecraft:worldgen/block_state_provider_type", handler: (event: Registry.WorldgenBlockStateProviderType) => void):void,
registry(type: "worldgen.block_state_provider_type", handler: (event: Registry.WorldgenBlockStateProviderType) => void):void,
registry(type: "minecraft:worldgen/foliage_placer_type", handler: (event: Registry.WorldgenFoliagePlacerType) => void):void,
registry(type: "worldgen.foliage_placer_type", handler: (event: Registry.WorldgenFoliagePlacerType) => void):void,
registry(type: "minecraft:worldgen/trunk_placer_type", handler: (event: Registry.WorldgenTrunkPlacerType) => void):void,
registry(type: "worldgen.trunk_placer_type", handler: (event: Registry.WorldgenTrunkPlacerType) => void):void,
registry(type: "minecraft:worldgen/tree_decorator_type", handler: (event: Registry.WorldgenTreeDecoratorType) => void):void,
registry(type: "worldgen.tree_decorator_type", handler: (event: Registry.WorldgenTreeDecoratorType) => void):void,
registry(type: "minecraft:worldgen/root_placer_type", handler: (event: Registry.WorldgenRootPlacerType) => void):void,
registry(type: "worldgen.root_placer_type", handler: (event: Registry.WorldgenRootPlacerType) => void):void,
registry(type: "minecraft:worldgen/feature_size_type", handler: (event: Registry.WorldgenFeatureSizeType) => void):void,
registry(type: "worldgen.feature_size_type", handler: (event: Registry.WorldgenFeatureSizeType) => void):void,
registry(type: "minecraft:worldgen/biome_source", handler: (event: Registry.WorldgenBiomeSource) => void):void,
registry(type: "worldgen.biome_source", handler: (event: Registry.WorldgenBiomeSource) => void):void,
registry(type: "minecraft:worldgen/chunk_generator", handler: (event: Registry.WorldgenChunkGenerator) => void):void,
registry(type: "worldgen.chunk_generator", handler: (event: Registry.WorldgenChunkGenerator) => void):void,
registry(type: "minecraft:worldgen/material_condition", handler: (event: Registry.WorldgenMaterialCondition) => void):void,
registry(type: "worldgen.material_condition", handler: (event: Registry.WorldgenMaterialCondition) => void):void,
registry(type: "minecraft:worldgen/material_rule", handler: (event: Registry.WorldgenMaterialRule) => void):void,
registry(type: "worldgen.material_rule", handler: (event: Registry.WorldgenMaterialRule) => void):void,
registry(type: "minecraft:worldgen/density_function_type", handler: (event: Registry.WorldgenDensityFunctionType) => void):void,
registry(type: "worldgen.density_function_type", handler: (event: Registry.WorldgenDensityFunctionType) => void):void,
registry(type: "minecraft:worldgen/structure_processor", handler: (event: Registry.WorldgenStructureProcessor) => void):void,
registry(type: "worldgen.structure_processor", handler: (event: Registry.WorldgenStructureProcessor) => void):void,
registry(type: "minecraft:worldgen/structure_pool_element", handler: (event: Registry.WorldgenStructurePoolElement) => void):void,
registry(type: "worldgen.structure_pool_element", handler: (event: Registry.WorldgenStructurePoolElement) => void):void,
registry(type: "minecraft:chat_type", handler: (event: Registry.ChatType) => void):void,
registry(type: "chat_type", handler: (event: Registry.ChatType) => void):void,
registry(type: "minecraft:cat_variant", handler: (event: Registry.CatVariant) => void):void,
registry(type: "cat_variant", handler: (event: Registry.CatVariant) => void):void,
registry(type: "minecraft:frog_variant", handler: (event: Registry.FrogVariant) => void):void,
registry(type: "frog_variant", handler: (event: Registry.FrogVariant) => void):void,
registry(type: "minecraft:banner_pattern", handler: (event: Registry.BannerPattern) => void):void,
registry(type: "banner_pattern", handler: (event: Registry.BannerPattern) => void):void,
registry(type: "minecraft:instrument", handler: (event: Registry.Instrument) => void):void,
registry(type: "instrument", handler: (event: Registry.Instrument) => void):void,
registry(type: "minecraft:trim_material", handler: (event: Registry.TrimMaterial) => void):void,
registry(type: "trim_material", handler: (event: Registry.TrimMaterial) => void):void,
registry(type: "minecraft:trim_pattern", handler: (event: Registry.TrimPattern) => void):void,
registry(type: "trim_pattern", handler: (event: Registry.TrimPattern) => void):void,
registry(type: "minecraft:creative_mode_tab", handler: (event: Registry.CreativeModeTab) => void):void,
registry(type: "creative_mode_tab", handler: (event: Registry.CreativeModeTab) => void):void,
registry(type: "minecraft:damage_type", handler: (event: Registry.DamageType) => void):void,
registry(type: "damage_type", handler: (event: Registry.DamageType) => void):void,
registry(type: "minecraft:rule_block_entity_modifier", handler: (event: Registry.RuleBlockEntityModifier) => void):void,
registry(type: "rule_block_entity_modifier", handler: (event: Registry.RuleBlockEntityModifier) => void):void,
registry(type: "minecraft:decorated_pot_patterns", handler: (event: Registry.DecoratedPotPatterns) => void):void,
registry(type: "decorated_pot_patterns", handler: (event: Registry.DecoratedPotPatterns) => void):void,
registry(type: "minecraft:worldgen/multi_noise_biome_source_parameter_list", handler: (event: Registry.WorldgenMultiNoiseBiomeSourceParameterList) => void):void,
registry(type: "worldgen.multi_noise_biome_source_parameter_list", handler: (event: Registry.WorldgenMultiNoiseBiomeSourceParameterList) => void):void,
registry(type: "irons_spellbooks:spells", handler: (event: Registry.Spells) => void):void,
registry(type: "irons_spellbooks:schools", handler: (event: Registry.Schools) => void):void,
registry(type: "biomancy:serum", handler: (event: Registry.Serum) => void):void,
registry(type: "biomancy:bio_forge_tab", handler: (event: Registry.BioForgeTab) => void):void,
registry(type: "minecraft:cow_variant", handler: (event: Registry.CowVariant) => void):void,
registry(type: "cow_variant", handler: (event: Registry.CowVariant) => void):void,
registry(type: "create:display_target", handler: (event: Registry.DisplayTarget) => void):void,
registry(type: "create:display_source", handler: (event: Registry.DisplaySource) => void):void,
registry(type: "minecraft:pig_variant", handler: (event: Registry.PigVariant) => void):void,
registry(type: "pig_variant", handler: (event: Registry.PigVariant) => void):void,
registry(type: "create:arm_interaction_point_type", handler: (event: Registry.ArmInteractionPointType) => void):void,
registry(type: "minecraft:wolf_variant", handler: (event: Registry.WolfVariant) => void):void,
registry(type: "wolf_variant", handler: (event: Registry.WolfVariant) => void):void,
registry(type: "create:item_attribute_type", handler: (event: Registry.ItemAttributeType) => void):void,
registry(type: "create:mounted_fluid_storage_type", handler: (event: Registry.MountedFluidStorageType) => void):void,
registry(type: "create:mounted_item_storage_type", handler: (event: Registry.MountedItemStorageType) => void):void,
registry(type: "vanillabackport:frog_variant", handler: (event: Registry.FrogVariant) => void):void,
registry(type: "minecraft:chicken_variant", handler: (event: Registry.ChickenVariant) => void):void,
registry(type: "chicken_variant", handler: (event: Registry.ChickenVariant) => void):void,
registry(type: "minecraft:wolf_sound_variant", handler: (event: Registry.WolfSoundVariant) => void):void,
registry(type: "wolf_sound_variant", handler: (event: Registry.WolfSoundVariant) => void):void,
registry(type: "minecraft:spawn_condition_type", handler: (event: Registry.SpawnConditionType) => void):void,
registry(type: "spawn_condition_type", handler: (event: Registry.SpawnConditionType) => void):void,
registry(type: "create:fan_processing_type", handler: (event: Registry.FanProcessingType) => void):void,
registry(type: "create:potato_projectile/entity_hit_action", handler: (event: Registry.PotatoProjectileEntityHitAction) => void):void,
registry(type: "create:potato_projectile/render_mode", handler: (event: Registry.PotatoProjectileRenderMode) => void):void,
registry(type: "create:potato_projectile/block_hit_action", handler: (event: Registry.PotatoProjectileBlockHitAction) => void):void,
registry(type: "create:contraption_type", handler: (event: Registry.ContraptionType) => void):void,
registry(type: "vanillabackport:cat_variant", handler: (event: Registry.CatVariant) => void):void,
registry(type: "apoli:bientity_action", handler: (event: Registry.BientityAction) => void):void,
registry(type: "apoli:bientity_condition", handler: (event: Registry.BientityCondition) => void):void,
registry(type: "apoli:biome_condition", handler: (event: Registry.BiomeCondition) => void):void,
registry(type: "apoli:block_action", handler: (event: Registry.BlockAction) => void):void,
registry(type: "apoli:block_condition", handler: (event: Registry.BlockCondition) => void):void,
registry(type: "apoli:configured_bientity_action", handler: (event: Registry.ConfiguredBientityAction) => void):void,
registry(type: "apoli:configured_bientity_condition", handler: (event: Registry.ConfiguredBientityCondition) => void):void,
registry(type: "apoli:configured_biome_condition", handler: (event: Registry.ConfiguredBiomeCondition) => void):void,
registry(type: "apoli:configured_block_action", handler: (event: Registry.ConfiguredBlockAction) => void):void,
registry(type: "apoli:configured_block_condition", handler: (event: Registry.ConfiguredBlockCondition) => void):void,
registry(type: "apoli:configured_damage_condition", handler: (event: Registry.ConfiguredDamageCondition) => void):void,
registry(type: "apoli:configured_entity_action", handler: (event: Registry.ConfiguredEntityAction) => void):void,
registry(type: "apoli:configured_entity_condition", handler: (event: Registry.ConfiguredEntityCondition) => void):void,
registry(type: "apoli:configured_fluid_condition", handler: (event: Registry.ConfiguredFluidCondition) => void):void,
registry(type: "apoli:configured_item_action", handler: (event: Registry.ConfiguredItemAction) => void):void,
registry(type: "apoli:configured_item_condition", handler: (event: Registry.ConfiguredItemCondition) => void):void,
registry(type: "apoli:configured_modifier", handler: (event: Registry.ConfiguredModifier) => void):void,
registry(type: "apoli:configured_power", handler: (event: Registry.ConfiguredPower) => void):void,
registry(type: "apoli:damage_condition", handler: (event: Registry.DamageCondition) => void):void,
registry(type: "apoli:entity_action", handler: (event: Registry.EntityAction) => void):void,
registry(type: "apoli:entity_condition", handler: (event: Registry.EntityCondition) => void):void,
registry(type: "apoli:fluid_condition", handler: (event: Registry.FluidCondition) => void):void,
registry(type: "apoli:global_power_set", handler: (event: Registry.GlobalPowerSet) => void):void,
registry(type: "apoli:item_action", handler: (event: Registry.ItemAction) => void):void,
registry(type: "apoli:item_condition", handler: (event: Registry.ItemCondition) => void):void,
registry(type: "apoli:modifier", handler: (event: Registry.Modifier) => void):void,
registry(type: "apoli:power_factory", handler: (event: Registry.PowerFactory) => void):void,
registry(type: "astages:attributes", handler: (event: Registry.Attributes) => void):void,
registry(type: "astages:restriction_types", handler: (event: Registry.RestrictionTypes) => void):void,
registry(type: "calio:player_ability", handler: (event: Registry.PlayerAbility) => void):void,
registry(type: "compactcrafting:catalyst_types", handler: (event: Registry.CatalystTypes) => void):void,
registry(type: "compactcrafting:recipe_components", handler: (event: Registry.RecipeComponents) => void):void,
registry(type: "compactcrafting:recipe_layers", handler: (event: Registry.RecipeLayers) => void):void,
registry(type: "create_factory_abstractions:generic_keys", handler: (event: Registry.GenericKeys) => void):void,
registry(type: "custommachinery:appearance_property", handler: (event: Registry.AppearanceProperty) => void):void,
registry(type: "custommachinery:component_type", handler: (event: Registry.ComponentType) => void):void,
registry(type: "custommachinery:data_type", handler: (event: Registry.DataType) => void):void,
registry(type: "custommachinery:gui_element_type", handler: (event: Registry.GuiElementType) => void):void,
registry(type: "custommachinery:processor_type", handler: (event: Registry.ProcessorType) => void):void,
registry(type: "custommachinery:requirement_type", handler: (event: Registry.RequirementType) => void):void,
registry(type: "forge:biome_modifier_serializers", handler: (event: Registry.BiomeModifierSerializers) => void):void,
registry(type: "forge:display_contexts", handler: (event: Registry.DisplayContexts) => void):void,
registry(type: "forge:entity_data_serializers", handler: (event: Registry.EntityDataSerializers) => void):void,
registry(type: "forge:fluid_type", handler: (event: Registry.FluidType) => void):void,
registry(type: "forge:global_loot_modifier_serializers", handler: (event: Registry.GlobalLootModifierSerializers) => void):void,
registry(type: "forge:holder_set_type", handler: (event: Registry.HolderSetType) => void):void,
registry(type: "forge:structure_modifier_serializers", handler: (event: Registry.StructureModifierSerializers) => void):void,
registry(type: "hourglass:time_effect", handler: (event: Registry.TimeEffect) => void):void,
registry(type: "l2screentracker:item_source", handler: (event: Registry.ItemSource) => void):void,
registry(type: "l2screentracker:tracked_entry_type", handler: (event: Registry.TrackedEntryType) => void):void,
registry(type: "lightmanscurrency:custom_data", handler: (event: Registry.CustomData) => void):void,
registry(type: "lightmanscurrency:ejection_data", handler: (event: Registry.EjectionData) => void):void,
registry(type: "lithostitched:modifier_predicate_type", handler: (event: Registry.ModifierPredicateType) => void):void,
registry(type: "lithostitched:modifier_type", handler: (event: Registry.ModifierType) => void):void,
registry(type: "lithostitched:placement_condition_type", handler: (event: Registry.PlacementConditionType) => void):void,
registry(type: "lithostitched:processor_condition_type", handler: (event: Registry.ProcessorConditionType) => void):void,
registry(type: "modulargolems:golem_type", handler: (event: Registry.GolemType) => void):void,
registry(type: "modulargolems:modifier", handler: (event: Registry.Modifier) => void):void,
registry(type: "modulargolems:stat_type", handler: (event: Registry.StatType) => void):void,
registry(type: "obscure_tooltips:item_filter_type", handler: (event: Registry.ItemFilterType) => void):void,
registry(type: "obscure_tooltips:label_provider_type", handler: (event: Registry.LabelProviderType) => void):void,
registry(type: "obscure_tooltips:tooltip_effect_type", handler: (event: Registry.TooltipEffectType) => void):void,
registry(type: "obscure_tooltips:tooltip_frame_type", handler: (event: Registry.TooltipFrameType) => void):void,
registry(type: "obscure_tooltips:tooltip_icon_type", handler: (event: Registry.TooltipIconType) => void):void,
registry(type: "obscure_tooltips:tooltip_layout_type", handler: (event: Registry.TooltipLayoutType) => void):void,
registry(type: "obscure_tooltips:tooltip_panel_type", handler: (event: Registry.TooltipPanelType) => void):void,
registry(type: "obscure_tooltips:tooltip_particle_type", handler: (event: Registry.TooltipParticleType) => void):void,
registry(type: "obscure_tooltips:tooltip_slot_type", handler: (event: Registry.TooltipSlotType) => void):void,
registry(type: "origins:badge_factory", handler: (event: Registry.BadgeFactory) => void):void,
registry(type: "origins:origins", handler: (event: Registry.Origins) => void):void,
registry(type: "lionfishapi:modded_biome_slices", handler: (event: Registry.ModdedBiomeSlices) => void):void,
registry(type: "irons_spellbooks:upgrade_orb_type", handler: (event: Registry.UpgradeOrbType) => void):void,
registry(type: "exposure:color_palette", handler: (event: Registry.ColorPalette) => void):void,
registry(type: "createdieselgenerators:fuel_type", handler: (event: Registry.FuelType) => void):void,
registry(type: "lithostitched:worldgen_modifier", handler: (event: Registry.WorldgenModifier) => void):void,
registry(type: "exposure:filter", handler: (event: Registry.Filter) => void):void,
registry(type: "forge:biome_modifier", handler: (event: Registry.BiomeModifier) => void):void,
registry(type: "exposure:lens", handler: (event: Registry.Lens) => void):void,
registry(type: "moonlight:map_markers", handler: (event: Registry.MapMarkers) => void):void,
registry(type: "forge:structure_modifier", handler: (event: Registry.StructureModifier) => void):void,
registry(type: "create:potato_projectile/type", handler: (event: Registry.PotatoProjectileType) => void):void,
registry(type: "moonlight:soft_fluids", handler: (event: Registry.SoftFluids) => void):void,
    /**
     * @at *startup*
    */
modifyCreativeTab(extra: string, handler: (event: Internal.CreativeTabEvent) => void):void,
    /**
     * @at *startup*
    */
recipeSchemaRegistry(handler: (event: Internal.RecipeSchemaRegistryEventJS) => void):void,
    /**
     * @at *startup*
    */
postInit(handler: (event: Internal.StartupEventJS) => void):void,
};
declare const BlockEvents: {
    /**
     * Invoked when a block is destroyed by a player.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
broken(extra: Internal.Block_, handler: (event: Internal.BlockBrokenEventJS) => void):void,
broken(handler: (event: Internal.BlockBrokenEventJS) => void):void,
    /**
     * Invoked when a detector block registered in KubeJS receives a block update.
     * 
     * `Powered`/`Unpowered` event will be fired when the detector block is powered/unpowered.
     * 
     * @at *server, client*
    */
detectorPowered(extra: string, handler: (event: Internal.DetectorBlockEventJS) => void):void,
detectorPowered(handler: (event: Internal.DetectorBlockEventJS) => void):void,
    /**
     * Invoked when an entity attempts to trample farmland.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
farmlandTrampled(extra: Internal.Block_, handler: (event: Internal.FarmlandTrampledEventJS) => void):void,
farmlandTrampled(handler: (event: Internal.FarmlandTrampledEventJS) => void):void,
    /**
     * Invoked when a block is placed.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
placed(extra: Internal.Block_, handler: (event: Internal.BlockPlacedEventJS) => void):void,
placed(handler: (event: Internal.BlockPlacedEventJS) => void):void,
    /**
     * Invoked when a detector block registered in KubeJS receives a block update.
     * 
     * `Powered`/`Unpowered` event will be fired when the detector block is powered/unpowered.
     * 
     * @at *server, client*
    */
detectorUnpowered(extra: string, handler: (event: Internal.DetectorBlockEventJS) => void):void,
detectorUnpowered(handler: (event: Internal.DetectorBlockEventJS) => void):void,
    /**
     * Invoked when a player left clicks on a block.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
leftClicked(extra: Internal.Block_, handler: (event: Internal.BlockLeftClickedEventJS) => void):void,
leftClicked(handler: (event: Internal.BlockLeftClickedEventJS) => void):void,
    /**
     * Invoked when a player right clicks on a block.
     * 
     * @at *server, client*
     * 
     * @cancellable
    */
rightClicked(extra: Internal.Block_, handler: (event: Internal.BlockRightClickedEventJS) => void):void,
rightClicked(handler: (event: Internal.BlockRightClickedEventJS) => void):void,
    /**
     * Invoked when a detector block registered in KubeJS receives a block update.
     * 
     * `Powered`/`Unpowered` event will be fired when the detector block is powered/unpowered.
     * 
     * @at *server, client*
    */
detectorChanged(extra: string, handler: (event: Internal.DetectorBlockEventJS) => void):void,
detectorChanged(handler: (event: Internal.DetectorBlockEventJS) => void):void,
    /**
     * @at *startup*
    */
modification(handler: (event: Internal.BlockModificationEventJS) => void):void,
};
declare const CDGEvents: {
    /**
     * @at *client*
    */
lighterSkins(handler: (event: Internal.LighterSkinsEventJS) => void):void,
    /**
     * @at *startup*
    */
molds(handler: (event: Internal.MoldEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
oilAmount(handler: (event: Internal.GetChunkOilAmountEventJS) => void):void,
};
declare const FTBQuestsEvents: {
    /**
     * @at *server*
     * 
     * @cancellable
    */
customReward(extra: string, handler: (event: Internal.CustomRewardEventJS) => void):void,
customReward(handler: (event: Internal.CustomRewardEventJS) => void):void,
    /**
     * @at *server*
    */
started(extra: string, handler: (event: Internal.QuestObjectStartedEventJS) => void):void,
started(handler: (event: Internal.QuestObjectStartedEventJS) => void):void,
    /**
     * @at *server*
    */
completed(extra: string, handler: (event: Internal.QuestObjectCompletedEventJS) => void):void,
completed(handler: (event: Internal.QuestObjectCompletedEventJS) => void):void,
    /**
     * @at *client*
    */
customFilterItem(handler: (event: Internal.CustomFilterItemEventJS) => void):void,
    /**
     * @at *server*
     * 
     * @cancellable
    */
customTask(extra: string, handler: (event: Internal.CustomTaskEventJS) => void):void,
customTask(handler: (event: Internal.CustomTaskEventJS) => void):void,
};
