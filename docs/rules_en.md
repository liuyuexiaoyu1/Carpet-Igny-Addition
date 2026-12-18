# Rules

Tip: You can use `Ctrl+F` to find rule(s)

## wardenNeverDig

Wardens will not burrow underground unless they hear sounds.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## playerLevitationFreeShulkerBullet

Players will not receive levitation effect when hit by shulker bullets.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## playerMiningFatigueFreeGuardian

When a player is locked on by a Guardian or Elder Guardian, they will not suffer from mining effect.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## showRuleChangeHistory

Records and displays rule change history including operator, timestamp, newValue, and original value when rules are modified.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## wetSpongeCanAbsorbLava

Wet sponges can absorb lava and turn into regular sponges when touching lava.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## commandPlayerEnderChestDrop

Controls permission level for players to drop ender chest items.  
Usage: `/player <player> drop all` - drops inventory + ender chest items (if permitted);  
`/player <player> drop inventory` - drops only inventory items;  
`/player <player> drop enderchest` - drops only ender chest items.  
Without permission: 'all' drops only inventory items; otherwise: 'all' drops both inventory and ender chest items.  
Real players: only OPs can drop their ender chest items.  
Fake players: follows above permission settings.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## noWardenDarkness

Players near wardens will not receive darkness effect.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## floatingIceWater

When ice is broken without silk touch and there are no blocks beneath it, water will be generated (even if the ice is floating).

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noZombifiedPiglinNetherPortalSpawn

When the Nether portal in the Overworld receives a random tick, zombified piglin will not naturally spawn in the Nether portal in the Overworld.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## projectileDuplicationReintroduced `MC>=1.21.2`

Reintroduces the projectile residual tick duplication behavior from versions below 1.21.2 (can be considered as restoring duplication behaviors for potions, eggs, snowballs, etc.).

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `PORTING`

## skeletonsPickupSwordsReintroduced `MC>=1.21.4`

Reintroducing the skeleton pickup swords behavior from Minecraft versions below 1.21.4

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `PORTING`

## teleportInheritMinecartsMotionReintroduced `MC>=1.21.2`

Ports the feature from versions Minecraft 1.21-1.21.1 where minecarts carrying passengers transfer their motion to passengers during the teleport tick when crossing dimensions to version Minecraft 1.21.2 and above.

Minecart entities with `Infinity` (`Double.MAX_VALUE`) motion (Motion attribute) no longer work in Minecraft `1.21.11` and above; the `allowInvalidMotion` rule must be enabled for these versions.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `PORTING`

## tntMinecartEmptyDamageSourceFix `MC<1.21.9`

Fixed the source of empty damage in TNT minecarts. [MC-279548](https://bugs.mojang.com/browse/MC-279548)

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## fakePlayerBoatYawFix `MC<1.21.11`

Fake players will not correct yaw when riding boats. [#2100](https://github.com/gnembon/fabric-carpet/issues/2100)

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `BUGFIX`

## killFakePlayerRemoveVehicle

When removing a fake player, remove the vehicle they are riding in.  
canBoatTrade: Remove the vehicle when there are villagers or wandering merchants on it, other entities are not removed.

- Type: `boolean`
- Default Value: `true`
- Suggested Options: `false`, `canBoatTrade`, `true`
- Categories: `IGNY`, `FEATURE`

## candlePlaceOnIncompleteBlock

Candle can place on incomplete block.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## commandfixnotepitch

`/fixnotepitch` permission.

- Type: `string`
- Default Value: `ops`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## fixnotepitchUpdateBlock

Control `commandFixnotepitch` to sending block update.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## happyGhastNoClip `MC>1.21.6`

Happy Ghast has players who ride while ignoring block collisions and can pass through blocks.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## noWitherEffect

Wither, Wither Skeleton, and Wither Rose cannot grant players the Wither effect.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## locatorBarNoFakePlayer `MC>=1.21.6`

The locator bar does not show fake players.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## fakePlayerLoginLogoutNoChatInfo

When a fake player logs in and logs out, the prompt of login and logout will not be displayed in the chat historys

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## commandPlayerOperate

Use the /playerOperate command to manage player actions.

- Type: `string`
- Default Value: `ops`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## commandClearLightQueue

Clears the light queue of the world.

- Type: `string`
- Default Value: `ops`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## fakePlayerNoBreakingCoolDown

Fake players keep breaking without a cooldown for breaking.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## creativeDestroyWaterloggedBlockNoWater

Creative players can destroy waterlogged blocks without generating water.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## trialSpawnerCoolDown `MC>=1.20.5`

Customize the monster spawning cooldown after the trial spawner generates rewards.

- Type: `int`
- Default Value: `36000`
- Categories: `IGNY`, `FEATURE`

## playerOperationLimiter

Enables per-tick operation rate limiting for both real and fake players. This master switch controls whether the following four limit rules take effect.

From [Plusls Carpet Addition](https://github.com/Nyan-Work/plusls-carpet-addition)

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## realPlayerBreakLimitPerTick

Maximum number of blocks a real player can break per game tick. Set to 0 to disable. Requires `playerOperationLimiter` to be enabled.

- Type: `int`
- Default value: `0`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## realPlayerPlaceLimitPerTick

Maximum number of blocks a real player can place per game tick. Set to 0 to disable. Requires `playerOperationLimiter` to be enabled.

- Type: `int`
- Default value: `0`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## fakePlayerBreakLimitPerTick

Maximum number of blocks a fake player can break per game tick. Set to 0 to disable. Requires `playerOperationLimiter` to be enabled.

- Type: `int`
- Default value: `0`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## fakePlayerPlaceLimitPerTick

Maximum number of blocks a fake player can place per game tick. Set to 0 to disable. Requires `playerOperationLimiter` to be enabled.

- Type: `int`
- Default value: `0`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## generateNetherPortal

In the Overworld and Nether dimensions, using flint and steel or fire charges on obsidian and nether portal blocks allows you to place a nether portal perpendicular to the clicked block face.  
Use the vanilla logic when sneaking and clicking.  
If right-clicking the top or bottom face of an obsidian block, the generated nether portal will face the player's direction.  
If right-clicking a nether portal block, placement is only allowed on its four side faces.  
If the player is in creative mode, this rule can also be used in the End dimension.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## placeComposterCompost

hen placing the composter, the compost level should be set to a value within the specified range, with a minimum of 0 and a maximum of 8,Triggered when the sneak button is pressed.

- Type: `int`
- Default value: `0`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## enderDragonDeathRiseLimit

Limits the maximum Y-coordinate the Ender Dragon can rise to after death. Set to -1145 to disable the limit.

- Type: `int`
- Default value: `-1145`
- Categories: `IGNY`, `FEATURE`

## enderDragonDeathDropExp

Sets the amount of experience dropped when the Ender Dragon dies. Set to -1 to use vanilla behavior.  
The first dragon kill grants 12,000 experience (set rule value to 12000).  
Subsequent dragon kills grant 500 experience (set rule value to 500).

- Type: `int`
- Default value: `-1`
- Categories: `IGNY`, `FEATURE`

## instantSpawnEnderDragon

Skips the respawn animation and instantly spawns the Ender Dragon when end crystals are placed to revive it.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## maxEndPortalSize

Sets the maximum size of the End portal (minimum is 3). Set to -1 to use vanilla behavior.

- Type: `int`
- Default value: `-1`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## allowRectangularEndPortal

Allows rectangular End portals (each side must be at least 3 blocks long). Only effective when maxEndPortalSize is not -1.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## instantVaultSpawnLoot `MC>=1.20.5`

When generating loot from the vault, skip the animation and directly generate all loot.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## trialSpawnerLootMultiplier `MC>=1.20.5`

The loot multiplier after the trial spawner generates rewards.

- Type: `int`
- Default value: `1`
- Categories: `IGNY`, `FEATURE`

## trialSpawnerDropKeyProbability `MC>=1.20.5`

The probability of a Trial Key dropping as a loot from a Trial Spawner, Set to -1 to use vanilla behavior.

- Type: `int`
- Default value: `-1`
- Categories: `IGNY`, `FEATURE`

## instantTrialSpawnerSpawnLoot `MC>=1.20.5`

Skip the animation when the trial spawner generates loot, and directly spawn all the spoils.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## simpleSoundSuppression `MC>=1.20.5`

Create an update suppressor based on 'IllegalArgumentException' by naming a Calibrated Sculk Sensor with a specified name.  
When the rule value is false, the rule is inactive.  
When the rule value is true, Calibrated Sculk Sensors named '声音抑制器' or 'soundSuppression' can be used to create sound suppressors.  
When the rule value is any other string, Calibrated Sculk Sensors named that string can be used to create sound suppressors.

- Type: `string`
- Default value: `false`
- Categories: `IGNY`, `FEATURE`

## safeSoundSuppression `MC>=1.20`

When the sound suppressor has no redstone signal input, it has no effect.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## twoChangedRuleValueSetDefault

When changing a rule value with the /carpet command, if the new value is the same as the previous one, reset it to the default.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `COMMAND`, `FEATURE`

## optimizedEntityList

Optimizes stacked living entities; separate each entity with a comma `,`, set it to '#none' to disable it.  
It disables most movement and squeezing calculations for these entities, improving performance.

- Type: `string`
- Default value: `#none`
- Suggested options: `#none`, `minecraft:warden`, `minecraft:piglin`, `minecraft:warden,minecraft:piglin`
- Categories: `IGNY`, `OPTIMIZATION`, `FEATURE`

## optimizedEntityLimit

Enables optimization when the number of stacked entities reaches the value set by this rule. The entity must be included in the optimizedEntityList rule.

- Type: `int`
- Default value: `100`
- Categories: `IGNY`, `OPTIMIZATION`, `FEATURE`

## optimizedTNTErrorScopeFix

Fixes an issue where entities like Wind Charges have their explosions incorrectly optimized when optimizedTNT Rule is enabled. [#1928](https://github.com/gnembon/fabric-carpet/issues/1928)

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `BUGFIX`

## commandCustomPlayerPickupItem

Use /customPlayerPickupItem to control player custom pickup items.

- Type: `string`
- Default Value: `ops`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## commandCustomItemMaxStackSize `MC>=1.20.5`

Use /customItemMaxStackSize to control the maximum stack size of the item.

- Type: `string`
- Default Value: `ops`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## playerHungryValueNoDecrease

The player's hunger value will not decrease.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## playerLowHungryValueCanSprint

When the player's hunger level is below 7 points, they can sprint.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## instantFrogEat

Allows frogs to scan and instantly consume nearby edible entities every game tick.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## allowInvalidMotion

Allows entity motion (`Motion attribute`) to be `Infinity` (`Double.MAX_VALUE`), reverting the changes made in Minecraft `25w45a`.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## accelerateBabyVillagerGrowth

Players can feed baby villagers bread, carrots, potatoes, wheat, wheat seeds, beetroots, beetroot seeds, torchflower seeds, or pitcher pods to accelerate their growth.  
Each feeding reduces the remaining growth time by approximately 10%. A minimum of 100 ticks is reduced per feeding, and feeding has no effect once the remaining growth time reaches 200 ticks.  
Particles are displayed upon successful feeding.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## lightningBoltNoFire

Lightning Bolt will not generate fire blocks or ignite entities.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## dispenserTrade

Dispensers can trade with villagers.  
Name the dispenser after the target villager's trade slot (number 1-10), then place it facing the villager.  
Any single slot or combination of slots in the dispenser that fulfills the trade's currency requirement will trigger the trade.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## dispenserTradeFailDisperseItem

When a dispenser trade fails, do not eject the currency items; instead, cause the dispenser to fail its ejection attempt.

- Type: `boolean`
- Default value: `true`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## renewableCalcite

Using pointed dripstone to convert quartz blocks into calcite via random ticks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## pureShulkerBoxDispense

When a dispenser places a dyed or renamed shulker box, it will be reverted to a regular, unnamed shulker box while preserving its contents.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## structureBlockNoBlockUpdate

When loading a structure with structure blocks, the placed blocks do not trigger block updates.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## spawnMaxCountIgnoresChunkOverlap

Count overlapping spawnable chunks between players towards the spawn cap, i.e. calculate the spawn cap based on online player count.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## prioritizeFlyingUseItem

Prioritize using items over interacting with blocks while flying or riptiding.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## optimizedSpawning

Optimizes performance by canceling spawn cycles for any category that has reached its mobcap.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `OPTIMIZATION`

## dyedFrog

Feed tadpoles with dye to determine their frog variant upon maturing. Feeding slimeballs will result in vanilla behavior.  
Green Dye -> Cold Frog (Green)  
Orange Dye -> Temperate Frog (Brown)  
Light Gray Dye -> Warm Frog (White)

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## betterLoyaltyTrident

Tridents with the Loyalty enchantment will trigger their return if they exceed the player's simulation distance or go beyond the world's minimum/maximum build height.  
Loyalty will not trigger if both the player and the trident are outside the world's build height limits.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## removeSyncmaticaPermission

Sets the permission level required to remove schematics in [Syncmatica](https://github.com/sakura-ryoko/syncmatica).

- Type: `boolean`
- Default value: `true`
- Suggested options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`

## disableWatchDog

Disables the Minecraft watchdog, preventing the server from stopping due to lag.

- Type: `boolean`
- Default value: `true`
- Suggested options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`

## podzolSpread

Podzol will spread like grass and mycelium to nearby dirt blocks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noOwnerTntLootingIII

If the owner of the primed TNT entity is null when it explodes, then any entities killed by the explosion should apply the Looting III effect.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## globalDaylightDetector

Daylight detectors are no longer restricted by dimensions. In the absence of skylight, they will calculate brightness based on the Overworld time.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noteBlockSelfCheck

When placed, a note block checks its block state once, just like a piston.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## noCreativeDestroyAttachmentDrops

When a player in Creative Mode breaks a block, any blocks attached to it (support-dependent blocks) will not drop as items when they are destroyed.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## showRuleSource

Display the Name of the Mod that registered the current rule in the rule details.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`

## theEndCanCreateNetherPortal

Allows Nether portals to be created and activated in the End dimension.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## renewableEndGatewayPortal

Allows players to create an End Gateway portal by surrounding an air block with Dragon Eggs at the same height and lighting a fire in the center.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## endGatewayPortalNoCooldown

Removes the 40gt cooldown for End Gateways, whether triggered by an entity entry or the periodic 2400gt cooldown.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## liquidSourceCanDestroy

Allows fluid sources to be targeted and destroyed.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## betterSprintGameTick

When conditions are not met, tick sprint (warp) will pause and the tick rate will revert to 20.  
`true`: Pauses when no real player is present on the server.  
`playerJoin`: Pauses when a new real player joins, until they log out.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `true`, `playerJoin`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## tripwireHookDupeReintroduced `MC>=26.1`

Reintroduces tripwire hook duplication by skipping block state checks upon destruction, reverting changes made in 26.1-pre-2.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `PORTING`

## showClassMixinList

Displays the Mixin classes of all injected classes in the stack trace of a crash report.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`

## piglinNeutralBehavior

Piglins remain neutral towards players unless they are attacked first.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## fakePlayerMemoryLeakFix `MC<26.1`

Resolve fake player memory leak by disabling packet sending and preventing queue buildup. [#2169](https://github.com/gnembon/fabric-carpet/issues/2169)

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `BUGFIX`

## liquidNeverSpread

Prevent the fluid from spreading horizontally or downwards.  
`liquid_source`: Only liquid sources will not spread.  
`true`: Neither liquid sources nor flowing liquids will spread.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `true`, `liquid_source`
- Categories: `IGNY`, `FEATURE`

## superEffectLevel

Allows the maximum level of effects given via the /effect command to reach 2147483647.

Takes effect after reloading the world/save if set to default.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## simpleEntityIDSuppression

Create an update suppressor based on an 'IllegalStateException' thrown during entity creation by spawning a fake player with a specific name. 
When the rule value is `false`, the rule is disabled.  
When the rule value is `true`, spawning a fake player named 'eIDSuppression' can be used to create an Entity ID Suppressor.  
When the rule value is any other string, spawning a fake player with that specific string as their name can be used to create an Entity ID Suppressor.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## entityIDSuppressionWhitelist

Creation of entities not in this list will not trigger Entity ID Suppression.  
#all: Any entity  
#none: No entities  
Separate each entity with a `,`

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## shulkerBoxInShulkerBox

Allows shulker boxes to be placed inside other shulker boxes.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## comparatorDupeReintroduced `MC>=26.2`

Allow comparators to clone themselves when changing modes; reverted changes from 26.2-snapshot-2.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`, `PORTING`

## drillAnvil

When a falling anvil lands on an unbreakable block with an explosion resistance of 1200 or less, it will destroy the block and continue to fall.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## transparentNightmarishBlock

Make Trial Spawner, Vault, Budding Amethyst, Amethyst Buds, and Amethyst Clusters act like 'ghost' blocks: they can be phased through by non-player entities, and blocks moved by pistons can pass through them. These blocks are immune to explosions and mining, and are protected against destruction by headless piston retraction or other illegal block updates.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## ghostEnderPearlFix `MC>=1.21.2`

Fixed double persistence of ender pearls caused by a thread race condition. [MC-306936](https://bugs.mojang.com/browse/MC-306936)

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `BUGFIX`

## stableTNTExplosion

Controls the TNT explosion ray strength mode used during block destruction calculation.

`false`: Use vanilla random value.  
`minimum`: Force random factor to `0.0`.  
`average`: Force random factor to `0.5`.  
`maximum`: Force random factor to `1.0`.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `minimum`, `average`, `maximum`
- Categories: `IGNY`, `FEATURE`

## betterFlippinCactus

Allows cacti to rotate any block with directional properties. Requires the 'flippinCactus' rule to be enabled.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## blockableAmethyst

Non-source water blocks can prevent small amethyst buds from growing on budding amethyst.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## constantSpeedHopperMinecart

Hopper minecarts will no longer slow down based on their contents, maintaining the same speed as an empty minecart.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## fastAnvilBreaking

When a falling anvil entity is destroyed by a non-full block, it clears and drops all anvil entities and blocks from its Y-level up to the build height limit.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## fireworksExtra

Set the maximum firework level to 8, allowing players to craft rockets of different levels using 1 piece of paper and 1 to 8 pieces of gunpowder.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## safePlayerDeathDrop

Items dropped upon player death will not scatter in all directions.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## fireworksStacking

Allows the acceleration effects of multiple fireworks to stack while flying, enabling players to reach higher flight speeds.  
The rule value represents the maximum number of fireworks that can stack; -1 means no limit

- Type: `int`
- Default value: `1`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## stickyResinBlock `MC>=1.21.4`

Makes Resin Blocks stick to other movable blocks like Slime and Honey Blocks, but they will not stick to Slime or Honey Blocks themselves.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## convenientRegeneratePowderSnow

Pointed dripstone (stalactites) can drip powder snow like water or lava, and the snow dripping from pointed dripstone can be collected by cauldrons.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## linkableEnderChest

Controls whether custom-named ender chests with the same name share a common inventory (channel).  
`false`: Keep vanilla behavior.  
`onlyLink`: Named ender chests with the same custom name share inventory, regardless of which player opens them.  
`true`: Includes `onlyLink` behavior and allows interaction with blocks such as comparators and hoppers.  
Ender chests without a custom name retain vanilla behavior, showing the player's personal ender chest inventory.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `onlyLink`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## invisibleItemFrames

Determines when item frames become invisible based on the rule value.

false: Rule is disabled.  
true: Item frames will become invisible when they contain an item.  
Any other string: Item frames will become invisible if their custom name matches the string.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## bonemealableAmethyst

Using bonemeal on budding amethyst can grow amethyst buds in any direction.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## magmaBlockMelt

Make the magma block behave similarly to ice: generate a lava source block when mined without Silk Touch, or drop the item when mined with Silk Touch.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## disableSculkVeinGrowth

Sculk catalysts will only absorb experience, without generating sculk veins or other blocks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## allowInvalidBeaconEffect `MC>=26.2`

Reintroduce the dual beacon effect exploit caused by the server's lack of packet validation when reapplying beacon effects, reverting the changes from 26.2-pre-1.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## entityIDCollisionReintroduce `MC>=26.2`

Reintroduce entity ID collision caused by creating an entity where the ID constructor only increments the entity counter without checking if an entity with the same ID already exists in the world, reverting the changes from 26.2-pre-1.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## entityIDCollisionFix `MC<26.2`

Fixes entity ID collision caused by creating an entity where the ID constructor only increments the entity counter without checking if an entity with the same ID already exists in the world.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `BUGFIX`, `FEATURE`

## renewableNetherrack

Make nether portals generated in the air have 4 netherrack blocks on each side of the obsidian base, just like in Bedrock Edition, making the base 12 blocks total.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noDuplicateVillagerEnchants

Villagers will not roll previously generated enchanted books, unless the new book has a lower price or a higher enchantment level.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## alwaysAvailableGameMasterBlocks

Allows players to use Game Master blocks (such as debug sticks, command blocks, etc.) regardless of their game mode or permissions.

`false`: Follows vanilla behavior.  
`ops`: Only operators (OPs) can use Game Master blocks in any game mode.  
`true`: Anyone can use Game Master blocks in any game mode.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `FEATURE`

## enderDragonRemoveSkipReintroduce `MC>=26.1`

Reintroduces the behavior where the Ender Dragon entity is only removed at exactly the 200th death tick, reverting the changes made in 26.1-pre-2".

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## visibleSpectators

Makes spectators visible to non-spectator players. Ported from totos carpet tweaks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## easyPlaceNoBlockUpdate

When Litematica Easy Place mode places blocks, the placed blocks do not trigger block updates.  
Install on both client and server for full support of blocks with no properties.  
`false`: Disabled.  
`simple`: Only prevent block updates.  
`true`: Prevent most block self-checks.

- Type: `string`
- Default value: `false`
- Suggested options: `false`, `simple`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## easyPlaceNoBlockUpdateCondition

Controls when `easyPlaceNoBlockUpdate` takes effect.  
`always`: Always active.  
`sneaking`: Only active when sneaking.  
`standing`: Only active when standing.

- Type: `string`
- Default value: `always`
- Suggested options: `always`, `sneaking`, `standing`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## snowSpawnNoBlockUpdate

When snow accumulates, the placed snow layers will not trigger block updates.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`
- 
## quickPlaceWater

When holding ice in your off-hand, placing the ice places water just like a water bucket.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## emptyChatScreenCanCompletePlayerName `MC>=26.1`

Allows completing player names with the completion key even when the chat screen (chat bar) has no content.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `FEATURE`

## scalableLuxCompatible

Prevents ScalableLux (StarLight) from recalculating lighting when loading chunks, and ensures compatibility with Carpet-TIS-Addition's lightUpdates rule.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## lightQueueBlockedCanLoadLightedChunk

Allows loading chunks whose lighting calculation has already been completed without waiting for the light queue to finish processing.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## playersKillDirectlyEnterXp

When a player kills a mob, the experience will be directly given to the player instead of being dropped as orbs.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## spectatorClickPortalTeleport `MC<26.3`

While in spectator mode, clicking on a Nether portal or End portal will teleport the player to the corresponding dimension, ported from Minecraft 26.3-snapshot-4

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## copperGolemDropOnlyNormal `MC>=1.21.9`

When breaking a Copper Golem Statue Block, only the STANDING form item will drop, other forms will not drop their specific items.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## theEndTerrainMissingReintroduced `MC>=26.3`

Reintroduces the large gaps in distant End terrain generation, reverting the changes of 26.3-snapshot-6.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`


## spectatorKeepLeashConnectionReintroduced `MC>=1.21.10`

Reintroduces keeping leash connections between players and entities when switching to spectator mode, reverting the changes of 25w33a.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`

## hugeMushroomDestroyUnbreakableReintroduced `MC>=1.21.5`

Reintroduces huge mushrooms destroying unbreakable blocks when growing, reverting the changes of 25w02a.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`

## kelpNeverNaturalGrows

Kelp will no longer grow naturally, can only be manually bone-mealed.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## respawnBlockNeverExplode

Beds and Respawn Anchors will not explode when used in the wrong dimension.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## airCompost

Allows composting without using any item, just right-click the composter.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## disableTripwireGenerateInstantScheduledTick `MC==26.2`

When a tripwire is deactivated, vanilla schedules an instant tick (0 delay); when enabled, the scheduled tick delay becomes 1 tick.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `BUGFIX`, `FEATURE`

## preventDolphinItemDropAnimationClogging `MC>=26.1`

Prevents the item drop animation played when a dolphin drops items from clogging the item drop process, reverting the change from 26.1-pre-2.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## dispenserEntityRetrieval

When a dispenser uses a bucket to retrieve water, it can also retrieve fish in the water as fish buckets, or retrieve Sulfur Cubes as Sulfur Cube buckets.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## quickPlaceLava

When holding a magma block in your off-hand, placing the magma block places lava just like a lava bucket.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## sequentialArrowHitEntityReintroduced `MC>=1.21.11`

Reintroduces the behavior where an arrow detects and collides with entities along its path one by one, reverting the change from 25w41a.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## disableTntDispense

When the launcher fires TNT, it no longer ignites it into a TNT entity, but instead throws it out directly like a normal item.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noteBlockNoteUnchanged

When right-clicking a note block, it no longer cycles through pitches, but it still causes a block update.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## betterEasyPlaceProtocol

Fills in some block states that cannot be synced by the easy place mode when placing blocks from schematics.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `SURVIVAL`, `FEATURE`
- 
## wifiBeacon

If another beacon is within the effect range of an active beacon, that beacon inherits the parent beacon's effects and broadcasts them over its own range.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## instantPortalTeleport

Entities spawned inside a portal teleport immediately, without waiting for their first tick.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## openDecoratedPotGui `MC>=1.20.4`

Interacting with a decorated pot while holding no item allows operating the items inside the decorated pot.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## instantSpreadLiquid

Makes fluids skip fluid ticks and instantly calculate all flow paths.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## disableChickenEggLaying

Prevents chickens from laying eggs.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## disableChunkBan

Prevents players from being kicked due to excessively large outgoing packets.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## enderPearlsNoEnderMites

Adjust the character limit for commands in command blocks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## commandBlockCharacterLimit

Adjust the character limit for commands in command blocks.

- Type: `int`
- Default value: `32500`
- Categories: `IGNY`, `CLIENT`, `SURVIVAL`, `FEATURE`

## waterCanPushSquid

Water flow can push squids.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## netherPortalsAlwaysOnRoof

Nether portals are always placed at Y = 128 or above when created in the Nether.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## betterPointedDripstoneGrow `MC<26.1`

A pointed dripstone stalactite can grow if it is attached to the underside of a dripstone block that has a waterlogged block directly above it.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## containerBreakMomentumRemoved

Removes random momentum from items dropped when a container is destroyed.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## easyPlaceCanPlaceWaterloggedBlock

Allows the easy place mode to sync the waterlogged state of waterloggable blocks placed from schematics when the betterEasyPlaceProtocol rule is enabled. When used, it consumes an ice item from the offhand.  
`offhand`: consumes an ice item from the offhand when used  
`true`: does not consume any item when used

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `SURVIVAL`, `FEATURE`

## insaneBehaviors

Makes the random velocities of droppers and projectiles (as well as both the position and velocity of blocks broken by pistons) systematically iterate through the most extreme values possible, and then repeatedly iterate through all the halfway points in between, in a sense attempting every point in a 3d/5d "grid" that slowly increases in resolution.
For droppers and projectiles, this setting determines whether the max value corresponds to the old gaussian randomness limits ("extreme"), or the limits of the triangular randomness introduced in 1.19 ("sensible"). Both settings function the same for blocks being broken by pistons.
For the `/insanebehaviors <reset/getstate/setstate>` command, see `/carpet commandInsaneBehaviors`.
Do note that insaneBehaviors works on a global iterator: any triggering event will step through an iteration from all other insaneBehaviors events, too.  
**ported from JoaCarpet**

- Type: `string`
- Default value: `off`
- Suggested options: `extreme`, `sensible`, `off`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## insaneBehaviorsIncrement

Determines the incrementing behavior of the `insaneBehaviors` rule. If set to `normal`, the counter increments normally until all points of the current resolution have been exhausted, then step to the next resolution.
`loopCurrentResolution` will instead restart at the beginning of the current resolution.
`freeze` will stop both the counter and resolution from incrementing.  
**ported from JoaCarpet**

- Type: `string`
- Default value: `normal`
- Suggested options: `normal`, `loopCurrentResolution`, `freeze`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## insaneBehaviorsSkipVisitedPoints

Makes the `insaneBehaviors` rule skip points that coincide with previous resolutions, reducing the overall search space by a fraction that approaches 1/(2^resolution).  
**ported from JoaCarpet**

- Type: `string`
- Default value: `false`
- Suggested options: `true`, `false`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## insaneBehaviorsCartYeetingException

Makes testing cart yeeting possible by disabling one of the two types of item drops (vehicle item and container items), to make the different iterators not interfere with each other.  
**ported from JoaCarpet**

- Type: `string`
- Default value: `none`
- Suggested options: `none`, `disableVehicleItem`, `disableContainerContents`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## commandInsaneBehaviors

The command used for the `insaneBehaviors` rule.
"reset" sets the `resolution` and `counter` back to the default values. "getstate" and "setstate" are used to manually read and write the current iteration state.
Usage:
`/insanebehaviors reset` - resets the resolution and counter;
`/insanebehaviors getstate` - shows the current resolution and counter;
`/insanebehaviors setstate <resolution> <counter>` - sets the resolution and counter.  
**ported from JoaCarpet**

- Type: `string`
- Default value: `ops`
- Suggested options: `true`, `false`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `CREATIVE`, `FEATURE`

## preventWeakLoadingEntityPiling

Clears every wither skull and shulker bullet in weakly loaded chunks once every 20 game ticks.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## itemFlowTracker

Tracks items as they move through containers, item entities and so on; see the `itemFlowTrackerFastMark` or `commandItemFlowTracker` rules.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `COMMAND`, `SURVIVAL`, `FEATURE`

## itemFlowTrackerMaxSessions

Maximum number of live tracking sessions. When the limit is reached the oldest session is retired first. Set to 0 for unlimited.  
Requires the `itemFlowTracker` rule to be enabled.

- Type: `int`
- Default value: `512`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## itemFlowTrackerFastMark

Dropping the item in your main hand while holding a dye in the off-hand marks it with that dye colour.  
Requires the `itemFlowTracker` rule to be enabled.

- Type: `boolean`
- Default value: `true`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## commandItemFlowTracker

The permission level required for the `/itemflowtracker` command.  
Requires the `itemFlowTracker` rule to be enabled.  
Usage:  
`/itemflowtracker mark <colour> [<track_path>]` - marks the item in your main hand;  
`/itemflowtracker mark <colour> <targets> [<track_path>]` - marks the specified dropped items in the world;  
`/itemflowtracker mark hex <rrggbb> [<track_path>]` - marks with a custom colour;  
`/itemflowtracker status` - lists every live tracking session and its remaining budget;  
`/itemflowtracker clear` - stops every tracking session and removes all highlights.  
The optional `<track_path>` is the trail sampling interval in ticks; it defaults to 5, and 0 turns the trail off.

- Type: `string`
- Default value: `ops`
- Suggested options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `COMMAND`, `SURVIVAL`, `FEATURE`

## itemFlowTrackerPersistentTrail

When enabled the trail never disappears until the rule is turned off or `/itemflowtracker clear` is used; otherwise its markers fade after 200 ticks.  
Requires the `itemFlowTracker` rule to be enabled.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## uncraftingTable

Allows placing items into the crafting table's result slot to uncraft them.  
If multiple recipes exist for the same output, press the drop key while hovering over the result slot to cycle through them.  
This rule also applies to the Crafter. To use it, name the Crafter with the number corresponding to the recipe index (e.g., name it "1" for the first recipe).

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `ENTERTAINMENT`, `FEATURE`

## copyBlockState

Pressing Ctrl+Shift+middle-click on the targeted block copies its block state and block entity data onto the held item.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `CREATIVE`, `FEATURE`

## fakePlayerNoCollision

Migrated from the `fakePlayerCanPush` rule.

When enabled, fake players no longer push or get pushed by other players.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## commandFly

Use the /fly command to toggle flight.

- Type: `string`
- Default Value: `false`
- Suggested Options: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- Categories: `IGNY`, `SURVIVAL`, `COMMAND`, `FEATURE`

## survivalFlyNoClip

While flying in survival or adventure mode, pass through blocks and entities like a spectator.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## spectatorCanOperateContainer

While in spectator mode, players can take and place items in containers and their own inventory, and can use the recipe book and container buttons.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## grapplingFishingRods

The thrown bobber ignores gravity and drag, and reeling it in while hooked onto a block or entity pulls the player toward it.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `ENTERTAINMENT`, `FEATURE`

## noZombieReinforcement

Zombies no longer call for reinforcements when hurt.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## deflectableDragonFireball

Dragon fireballs can be deflected by melee attacks and arrows, just like fireballs.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `FEATURE`

## minecartClientRidingStateSyncReintroduced `MC>=26.3`

Reintroduces the client-side riding state sync for minecarts, so the client also actively calls the ride method and returns a success result when the riding conditions are met, reverting a change made in 26.3-snapshot-7.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## allowMultipleMovePacketsPerTick `MC>=26.3`

Reintroduces the ability for clients to send multiple player move packets within the same tick without being kicked from the server, reverting the change made in 26.3-snapshot-10.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## blockInsideNoPlacement

Cannot place blocks when your line of sight is inside a block.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `FEATURE`

## vehicleNoSpearBreak `MC>=1.21.11`

Vehicles cannot be broken by spear weapons.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## decoratedPotNoProjectileBreak

Decorated Pots cannot be broken by arrows, tridents and other projectiles.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## noLavaWaterBlockGenerate

Lava and water will not generate blocks when they meet.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## enableAllRules

Set all rules to enabled: boolean rules are set to true, string and enum rules prefer 'on' or 'true' and otherwise pick a random non-default value.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `ENTERTAINMENT`, `FEATURE`

## tridentMultipleDamageReintroduced

Reintroduces the behavior where the same thrown trident can damage multiple entities repeatedly, reverting the change made in 25w44a.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## windChargeNoBlockStateChange

Wind charges and wind burst no longer change block states, and will not knock down hanging entities such as item frames as a result.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `SURVIVAL`, `FEATURE`

## legacyBounceReintroduced `MC>=26.2`

Reintroduces the pure-reflection bounce momentum for bouncy blocks and restores zeroing the collided axis on horizontal collision, reverting the changes made in 26.2-snapshot-1.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## doubleAirDragReintroduced `MC>=26.2`

Reintroduces double-precision air drag, reverting the changes made in 26.2-snapshot-6.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## allowBrittleIceGenerated `MC>=26.4`

Allows brittle ice to be generated where water meets blue ice.  
`exposed` generates it only in the open air, meaning nothing blocks the sky above that position

- Type: `String`
- Default Value: `true`
- Suggested Options: `false`, `true`, `exposed`
- Categories: `IGNY`, `FEATURE`

## preventKickOnPacketError `MC>=26.4`

Prevents the server from kicking a player after a packet handling exception is thrown and caught.

- Type: `boolean`
- Default Value: `false`
- Suggested Options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## jukeboxPlaylist `MC<26.4`

Plays the next disc from the container above once the current song ends, ported from Minecraft 26.4-snapshot-4.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `PORTING`, `FEATURE`

## honeyBlockSupportsBlocks `MC<26.4`

Fixes honey blocks not supporting blocks that can be placed against slime blocks, ported from Minecraft 26.4-snapshot-4.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CLIENT`, `PORTING`, `BUGFIX`

## replaceBlockNoBlockUpdate `🐛Beta`

Replacing blocks by placing while destroying does not trigger block updates.  
Only available in creative mode.

- Type: `boolean`
- Default value: `false`
- Suggested options: `false`, `true`
- Categories: `IGNY`, `CREATIVE`, `CLIENT`, `FEATURE`
