# 规则

**提示：可以使用`Ctrl+F`快速查找自己想要的规则**

## 监守者永不钻地 (wardenNeverDig)

监守者没有听到声音将不会使它钻地。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 潜影贝攻击玩家没有漂浮效果 (playerLevitationFreeShulkerBullet)

当玩家被潜影贝的子弹击中时不会拥有漂浮效果。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 守卫者攻击玩家没有挖掘疲劳 (playerMiningFatigueFreeGuardian)

当玩家在被守卫者或者远古守卫者锁定的时候不会拥有挖掘疲劳效果。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 显示规则变更历史 (showRuleChangeHistory)

在规则的值变更的时候，会记录并且在规则详情中显示操作者、操作时间、原始值和用户输入的值。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 湿海绵吸收岩浆 (wetSpongeCanAbsorbLava)

使湿海绵碰到岩浆可以吸收岩浆（会变为海绵）。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 丢弃玩家末影箱物品指令权限 (commandPlayerEnderChestDrop)

控制玩家丢弃末影箱物品的权限等级  
用法: /player <玩家名> drop all - 丢弃背包+末影箱物品(如有权限)，  
语法:  
/player <玩家名> drop inventory 仅丢弃背包物品;  
/player <玩家名> drop enderchest - 仅丢弃末影箱物品，无权限时: 'all' 仅丢弃背包物品，否则: 'all' 同时丢弃背包和末影箱物品，真人玩家: 只有OP可以丢弃其末影箱物品，假玩家: 遵循上述权限设置。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 玩家在监守者附近不会被给予黑暗效果 (noWardenDarkness)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 悬空冰破坏产生水 (floatingIceWater)

当冰下没有方块时，不使用精准采集破坏冰也能生成水。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 僵尸猪灵不会自然生成在下界传送门 (noZombifiedPiglinNetherPortalSpawn)

当主世界的下界传送门方块接收到随机刻时，僵尸猪灵将不会自然生成在主世界的下界传送门中。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入投掷物复制 (projectileDuplicationReintroduced) `MC>=1.21.2`

重新引入1.21.2以下的投掷物残留刻复制行为（可视作恢复药水、鸡蛋、雪球等复制行为）。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `PORTING`

## 重新引入骷髅捡剑 (skeletonsPickupSwordsReintroduced) `MC>=1.21.4`

重新引入1.21.4以下的骷髅捡剑行为。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `PORTING`

## 重新引入矿车传送动量继承 (teleportInheritMinecartsMotionReintroduced) `MC>=1.21.2`

重新引入Minecraft 1.21-1.21.1版本中矿车携带乘客跨纬度会在传送tick给予乘客矿车的动量到Minecraft 1.21.2以上版本。  
`Infinity` (`Double类型的最大值`) 动量 (`Motion属性`) 的矿车实体在Minecraft `1.21.11`及以上版本失效，需在Minecraft `1.21.11`及以上版本启用`allowInvalidMotion`规则

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `PORTING`

## TNT矿车空伤害来源修复 (tntMinecartEmptyDamageSourceFix) `MC<1.21.9`

修复TNT矿车引爆时传入的伤害来源为null，导致TNT矿车无法继承伤害来源的属性（可视作重新引入TNT矿车掠夺）。 [MC-279548](https://bugs.mojang.com/browse/MC-279548)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 假玩家乘船不纠正偏航角修复 (fakePlayerBoatYawFix) `MC<1.21.11`

假玩家在骑乘船时不会纠正偏航角。 [#2100](https://github.com/gnembon/fabric-carpet/issues/2100)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `BUGFIX`

## 移除假玩家时移除载具 (killFakePlayerRemoveVehicle)

移除假玩家时移除其乘坐的载具。  
canBoatTrade：当载具上有村民或者流浪商人时移除载具，其他实体不移除。

- 类型: `boolean`
- 默认值: `true`
- 参考选项: `false`, `canBoatTrade`, `true`
- 分类: `IGNY`, `FEATURE`

## 蜡烛可放在不完整方块上 (candlePlaceOnIncompleteBlock)

蜡烛可直接放在上表面不完整方块上。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 音符盒音高指令权限 (commandfixnotepitch)

音符盒音高指令权限。

- 类型: `string`
- 默认值: `ops`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## Fixnotepitch指令产生方块更新 (fixnotepitchUpdateBlock)

控制`commandFixnotepitch`规则是否产生方块更新。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## 快乐恶魂无碰撞 (happyGhastNoClip) `MC>1.21.6`

快乐恶魂有玩家骑乘时无视方块碰撞。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## 没有凋零效果 (noWitherEffect)

凋零、凋零骷髅、凋零玫瑰不能给予玩家凋零效果。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 定位栏无假玩家 (locatorBarNoFakePlayer) `MC>=1.21.6`

定位栏不显示假玩家。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 假玩家登录登出无聊天信息 (fakePlayerLoginLogoutNoChatInfo)

假玩家登录登出不在聊天栏显示登录登出的提示。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 玩家动作指令 (commandPlayerOperate)

使用/PlayerOperate命令来控制玩家动作。

- 类型: `string`
- 默认值: `ops`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 清除光照队列指令 (commandClearLightQueue)

使用/clearlightqueue命令来清除光照队列。

- 类型: `string`
- 默认值: `ops`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 假玩家无挖掘冷却 (fakePlayerNoBreakingCoolDown)

假玩家长按破坏无挖掘冷却。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 创造破坏含水方块无水 (creativeDestroyWaterloggedBlockNoWater)

创造玩家破坏含水方块时不会产生水。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 试炼刷怪笼刷怪冷却 (trialSpawnerCoolDown) `MC>=1.20.5`

自定义试炼刷怪笼生成奖励之后的刷怪冷却。

- 类型: `int`
- 默认值: `36000`
- 分类: `IGNY`, `FEATURE`
- 
## 玩家操作限制器 (playerOperationLimiter)

为真实玩家和假玩家启用每游戏刻（tick）的操作频率限制功能。此开关控制以下四项限制规则是否生效。

移植自[Plusls Carpet Addition](https://github.com/Nyan-Work/plusls-carpet-addition)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 真玩家每游戏刻可破坏方块数量 (realPlayerBreakLimitPerTick)

真实玩家每游戏刻最多可破坏的方块数量。设为 0 表示不限制。需开启 `playerOperationLimiter` 规则。

- 类型: `int`
- 默认值: `0`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 真玩家每游戏刻可放置方块数量 (realPlayerPlaceLimitPerTick)

真实玩家每游戏刻最多可放置的方块数量。设为 0 表示不限制。需开启 `playerOperationLimiter` 规则。

- 类型: `int`
- 默认值: `0`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 假玩家每游戏刻可破坏方块数量 (fakePlayerBreakLimitPerTick)

假玩家每游戏刻最多可破坏的方块数量。设为 0 表示不限制。需开启 `playerOperationLimiter` 规则。

- 类型: `int`
- 默认值: `0`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 假玩家每游戏刻可放置方块数量 (fakePlayerPlaceLimitPerTick)

假玩家每游戏刻最多可放置的方块数量。设为 0 表示不限制。需开启 `playerOperationLimiter` 规则。

- 类型: `int`
- 默认值: `0`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 生成下界传送门 (generateNetherPortal)

在主世界和下界维度，对准黑曜石方块和下界传送门方块使用打火石和火焰弹，可以在右键的方块面上放置一个垂直于右键方块的下界传送门方块。  
潜行点击时使用原版逻辑。  
若右键黑曜石方块的上或下方块面，那么生成的下界传送门方块面向玩家。  
若右键下界传送门方块，则只能在它的4个边放置下界传送门方块。  
若玩家为创造模式，那么末地维度可用该规则。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 放置堆肥桶堆肥 (placeComposterCompost)

放置堆肥桶时堆肥到规则设置的值，范围为0-8，按着潜行键时触发。

- 类型: `int`
- 默认值: `0`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 末影龙死亡上升限制 (enderDragonDeathRiseLimit)

限制末影龙死亡后上升到的最大y坐标，设置为-1145表示不限制。

- 类型: `int`
- 默认值: `-1145`
- 分类: `IGNY`, `FEATURE`

## 末影龙死亡掉落经验 (enderDragonDeathDropExp)

末影龙死亡掉落的经验值，设置为-1表示遵循原版逻辑。  
首次击杀龙掉落的经验为12000（填写规则值12000）。  
重复击杀击杀龙掉落的经验为500（填写规则值500）。

- 类型: `int`
- 默认值: `-1`
- 分类: `IGNY`, `FEATURE`

## 瞬时生成末影龙 (instantSpawnEnderDragon)

放置末影水晶重生末影龙时跳过重生动画，直接召唤末影龙。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 最大末地传送门大小 (maxEndPortalSize)

设置末地传送门的最大大小（3以上），设置为-1表示遵循原版逻辑。

- 类型: `int`
- 默认值: `-1`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 允许长方形末地传送门 (allowRectangularEndPortal)

允许生成长方形的末地传送门（传送门边最小为3），maxEndPortalSize不为-1时有效。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 瞬时宝库生成战利品 (instantVaultSpawnLoot) `MC>=1.20.5`

宝库生成战利品时跳过动画，直接生成所有战利品。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 试炼刷怪笼战利品倍率 (trialSpawnerLootMultiplier) `MC>=1.20.5`

试炼刷怪笼的战利品倍率。

- 类型: `int`
- 默认值: `1`
- 分类: `IGNY`, `FEATURE`

## 试炼刷怪笼掉落钥匙概率 (trialSpawnerDropKeyProbability) `MC>=1.20.5`

试炼刷怪笼的战利品掉落试炼钥匙的概率，设置为-1表示遵循原版逻辑。

- 类型: `int`
- 默认值: `-1`
- 分类: `IGNY`, `FEATURE`

## 瞬时试炼刷怪笼生成战利品 (instantTrialSpawnerSpawnLoot) `MC>=1.20.5`

试炼刷怪笼生成奖励时跳过动画，直接生成所有战利品。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 简易声音抑制器 (simpleSoundSuppression) `MC>=1.20.5`

通过将校频幽匿感测体命名为指定名称来制作基于“IllegalArgumentException”的更新抑制器。  
规则值为false时，规则不生效。  
规则值为true时，命名为“声音抑制器”或“soundSuppression”的校频幽匿感测体可以用来制作声音抑制器。  
规则值为其它字符串时，命名为该字符串的校频幽匿感测体可以用来制作声音抑制器。

- 类型: `string`
- 默认值: `false`
- 分类: `IGNY`, `FEATURE`

## 安全声音抑制器 (safeSoundSuppression) `MC>=1.20`

当声音抑制器没有红石信号输入时，没有任何效果。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 两次更改规则值设置默认 (twoChangedRuleValueSetDefault)

当使用/carpet指令更改规则值时，与更改前的值相同就设为默认。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `COMMAND`, `FEATURE`

## 实体优化列表 (optimizedEntityList) 

优化堆叠的生物实体，每个实体以`,`（英文逗号）分割，设为`#none`则不启用。  
它关闭了生物实体大部分移动和挤压的计算，使其性能更好。

- 类型: `string`
- 默认值: `#none`
- 参考选项: `#none`, `minecraft:warden`, `minecraft:piglin`, `minecraft:warden,minecraft:piglin`
- 分类: `IGNY`, `OPTIMIZATION`, `FEATURE`

## 实体优化限制 (optimizedEntityLimit) 

当堆叠的实体个数达到规则设置的值时启用优化，`optimizedEntityList`规则需包含这个实体。

- 类型: `int`
- 默认值: `100`
- 分类: `IGNY`, `OPTIMIZATION`, `FEATURE`

## optimizedTNT错误作用域修复 (optimizedTNTErrorScopeFix)

修复`optimizedTNT`规则启用时，错误优化风弹等实体爆炸的问题。 [#1928](https://github.com/gnembon/fabric-carpet/issues/1928)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`

## 自定义玩家拾取物品指令权限 (commandCustomPlayerPickupItem)

使用/customPlayerPickupItem来自定义玩家能拾取的物品。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`
  
## 自定义物品最大堆叠数量指令权限 (commandCustomItemMaxStackSize) `MC>=1.20.5`

使用/customItemMaxStackSize来自定义物品的最大堆叠数量。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `CREATIVE`, `FEATURE`

## 玩家饥饿值不减少 (playerHungryValueNoDecrease)

玩家饥饿值不会减少。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 玩家饥饿值低可疾跑 (playerLowHungryValueCanSprint)

当玩家饥饿值低于7点时，可以疾跑。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## 瞬时青蛙捕食 (instantFrogEat)

使青蛙能够每游戏刻扫描并瞬间捕食周围的可食用的实体。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 允许非法动量 (allowInvalidMotion) `MC>=1.21.11`

允许实体的动量 (`Motion属性`) 可以为`Infinity` (`Double类型的最大值`), 回退了Minecraft `25w45a`的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 喂食加速幼年村民生长 (accelerateBabyVillagerGrowth)

玩家手持面包、胡萝卜、马铃薯、小麦、小麦种子、甜菜根、甜菜种子、火把花种子和瓶子草荚果对幼年村民使用，以加速幼年村民的生长.  
一次可以减少约剩余成长时间的10%，每次喂食最少减少剩余成长时间100tick，当剩余成长时间达到200tick时喂食将不再减少.  
每次喂食会产生粒子。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 无火闪电束 (lightningBoltNoFire)

闪电束不会生成火方块与点燃实体。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 发射器交易 (dispenserTrade)

发射器可以与村民进行交易。  
将发射器命名为希望交易的村民目标交易选项(`数字1-10`)，然后放置发射器面向村民。  
发射器任意槽位或多个槽位满足交易货币需求即可交易。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 发射器交易失败不喷出物品 (dispenserTrade)

发射器交易失败时(交易选项缺货等)，不喷出货币，而是使发射器喷出失败。

- 类型: `boolean`
- 默认值: `true`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 可再生方解石 (renewableCalcite)

使用滴水石锥接受随机刻转化石英块为方解石。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 纯净潜影盒发射 (pureShulkerBoxDispense)

发射器放置染色或者命名过的潜影盒会使其变回普通的未命名的潜影盒，同时保留其内容物。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 结构方块无方块更新 (structureBlockNoBlockUpdate)

使用结构方块加载结构时，结构中放置的方块不会产生方块更新。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 生成上限无视区块重叠 (spawnMaxCountIgnoresChunkOverlap)

将玩家之间的重叠的可生成区块计入生成上限，即按在线玩家数计算生成上限。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 优先飞行使用物品 (prioritizeFlyingUseItem)

鞘翅飞行或激流冲锋时，优先使用物品而非与方块交互。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 优化生成 (optimizedSpawning)

优化刷怪性能，当维度任意生成类型达到上限时停止该类型的生成计算。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `OPTIMIZATION`

## 染色青蛙 (dyedFrog)

使用染料喂食蝌蚪，当蝌蚪成年后根据喂食的对应染料变为对应种类的青蛙，喂食粘液球使用原版逻辑。  
绿色染料 -> 寒带青蛙  
橙色染料 -> 温带青蛙  
淡灰色染料 -> 热带青蛙

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 更好的忠诚三叉戟 (betterLoyaltyTrident)

附魔忠诚的三叉戟会在超过玩家的模拟距离和超过世界最低最高建筑高度时触发忠诚。  
玩家超过世界最低最高建筑高度时，三叉戟超过世界最低最高建筑高度不会触发忠诚。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 删除共享原理图权限 (removeSyncmaticaPermission)

在[Syncmatica](https://github.com/sakura-ryoko/syncmatica)中删除原理图时，需要当前规则值设置的权限。

- 类型: `boolean`
- 默认值: `true`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`

## 禁用看门狗 (disableWatchDog)

禁用Minecraft看门狗，防止服务器因卡顿而停止运行。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`

## 灰化土扩散 (podzolSpread)

灰化土会像草方块与菌丝体一样向四周的泥土扩散。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 无主TNT抢夺三 (noOwnerTntLootingIII)

当TNT爆炸时，如果点燃的TNT实体的owner为空，那么因为爆炸死亡的实体则应用抢夺附魔等级3的效果。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 全局阳光探测器 (globalDaylightDetector)

阳光探测器不受维度限制，如果没有天空光照，阳光探测器会以主世界的时间计算亮度。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 音符盒自检 (noteBlockSelfCheck)

音符盒在放置时，会像活塞一样检查一次自己的方块状态。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 创造破坏附着方块无掉落物品 (noCreativeDestroyAttachmentDrops)

创造玩家破坏方块时，附着在上面的方块不会因为破坏而掉落物品。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 显示规则来源 (showRuleSource)

在规则详情中显示注册当前规则的Mod的名称。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`

## 末地可创建下界传送门 (theEndCanCreateNetherPortal)

允许在末地创建下界传送门。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 可再生末地折跃门 (renewableEndGatewayPortal)

使用龙蛋在同一高度上围住空气，并在中间点火，可生成一个末地折跃门。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 末地折跃门无冷却 (endGatewayPortalNoCooldown)

取消末地折跃门有实体进入后或是间隔2400gt触发的40gt冷却。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 流体源可挖掘 (liquidSourceCanDestroy)

允许选中流体源并且破坏。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 更好地加速游戏刻 (betterSprintGameTick)

当不满足条件的时候，tick sprint(warp)会暂停，tick rate变为20。  
`true`: 条件：服务器不存在真人玩家时。  
`playerJoin`: 条件：服务器加入新的真人玩家时，直到他退出服务器。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `playerJoin`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入绊线钩复制 (tripwireHookDupeReintroduced) `MC>=26.1`

重新引入绊线钩被破坏时，不检查方块状态而触发的绊线钩复制，回退了26.1-pre-2的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `PORTING`

## 显示类Mixin列表 (showClassMixinList)

在崩溃报告的堆栈跟踪中显示堆栈中所有被注入的类的Mixin类。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`

## 猪灵中立行为 (piglinNeutralBehavior)

在玩家不攻击猪灵时，猪灵不会攻击玩家。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 假玩家内存泄露修复 (fakePlayerMemoryLeakFix) `MC<1.21.11`

修复假玩家内存泄露问题，防止假玩家在服务器运行时发包并添加队列导致内存泄露。 [#2169](https://github.com/gnembon/fabric-carpet/issues/2169)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`

## 流体永不传播 (liquidNeverSpread)

使流体不会向四周和下方传播。  
liquid_source: 只有流体源不会传播。  
true: 流体源和流体都不会传播。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `liquid_source`
- 分类: `IGNY`, `FEATURE`

## 超级效果等级 (superEffectLevel)

让使用/effect指令给予的效果的最高等级为2147483647。  
设为默认后重新加载存档后生效。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 简易实体ID抑制器 (simpleEntityIDSuppression)

通过召唤一个指定名称的假玩家来制作基于创建实体时抛出“IllegalStateException”的更新抑制器。  
规则值为false时，规则不生效。  
规则值为true时，召唤名为“eIDSuppression”的假玩家可以用来制作实体ID抑制器。  
规则值为其它字符串时，召唤名为为该字符串的假玩家可以用来制作实体ID抑制器。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 实体ID抑制器白名单 (entityIDSuppressionWhitelist)

不在列表内的实体创建不会触发实体ID抑制。  
#all: 任意实体  
#none: 没有实体  
每个实体以`,`（英文逗号）分割

- 类型: `string`
- 默认值: `#all`
- 参考选项: `#all`, `#none`, `minecraft:item`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 潜影盒中潜影盒 (shulkerBoxInShulkerBox)

使潜影盒中能塞入潜影盒。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入比较器复制 (comparatorDupeReintroduced) `MC>=26.2`

让比较器可以在改变模式的时候复制自身，回退了26.2-snapshot-2的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`, `PORTING`

## 钻头铁砧 (drillAnvil)

当下落的铁砧掉落在无法挖掘破坏且爆炸抗性 <= 1200的方块上时，会将其清除并继续下落。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 透明梦魇方块 (transparentNightmarishBlock)

让试炼刷怪笼、宝库、紫水晶母岩和紫水晶芽及簇像幽灵方块一样，能被非玩家实体穿过，且活塞等方式移动方块时能穿过紫水晶母岩，无法被炸毁和挖掘，无头活塞收回也无法将其破坏。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 幽灵末影珍珠修复 (ghostEnderPearlFix) `MC>=1.21.2`

修复了线程竟态导致的末影珍珠双重持久化。 [MC-306936](https://bugs.mojang.com/browse/MC-306936)

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`

## 稳定的TNT爆炸 (stableTNTExplosion)

控制TNT爆炸在计算可破坏方块时使用的射线强度模式。

`false`: 使用原版随机值。  
`minimum`: 强制随机因子为 `0.0`。  
`average`: 强制随机因子为 `0.5`。  
`maximum`: 强制随机因子为 `1.0`。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `minimum`, `average`, `maximum`
- 分类: `IGNY`, `FEATURE`

## 更好的仙人掌扳手 (betterFlippinCactus)

使仙人掌可以扳动任何带有方向的方块，需开启flippinCactus规则。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 可阻挡的紫水晶 (blockableAmethyst)

紫水晶母岩生长出小型紫水晶芽时非水源的水方块可以阻挡其生成。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 恒速的漏斗矿车 (constantSpeedHopperMinecart)

漏斗矿车不会因为其内容物而减速，始终为无内容物时的速度。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 快速铁砧破坏 (fastAnvilBreaking)

当铁砧落沙实体被非完整方块摧毁时，会把从它自身的y坐标到最高建造高度的铁砧落沙实体及铁砧方块清除并掉落。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 烟花拓展 (fireworksExtra)

让烟花的最高等级变为8级，可通过1张纸和1-8个火药合成不同等级的烟花。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 安全的玩家死亡掉落 (safePlayerDeathDrop)

当玩家死亡时掉落的物品不会向四处飞溅。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 烟花堆叠 (fireworksStacking)

使飞行时可以叠加多个烟花的加速效果，使玩家拥有更快的飞行速度。  
规则值为起作用的烟花数量上限，当等于-1时则无限制。

- 类型: `int`
- 默认值: `1`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 粘性树脂块 (stickyResinBlock) `MC>=1.21.4`

使树脂块像黏液块和蜂蜜块一样可粘连其他可推动方块，不与黏液块或蜂蜜块互相粘连。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 便捷地再生细雪 (convenientRegeneratePowderSnow)

滴水石锥(钟乳石)可像滴落水或熔岩一样滴落细雪，并且滴水石锥(钟乳石)滴落的雪可被炼药锅收集。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 可链接的末影箱 (linkableEnderChest)

控制拥有相同自定义名称的末影箱是否共用一个存储空间(频道)。  
`false`: 保持原版行为。  
`onlyLink`: 拥有相同自定义名称的末影箱会共用一个存储空间，不再区分打开它的玩家是谁。  
`true`: 包含 `onlyLink` 行为，并允许比较器和漏斗等方块交互。  
不带自定义名称的末影箱保持原版逻辑，玩家打开末影箱可以操作自己的末影箱物品。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `onlyLink`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 隐形物品展示框 (invisibleItemFrames)

当物品展示框为指定名称时，物品展示框内含物品时将会隐形。  
false: 规则不生效。  
true: 物品展示框内含物品时将会隐形。  
规则值为其它字符串时，物品展示框的自定义名称为该字符串时可以隐形。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 可催熟的紫水晶 (bonemealableAmethyst)

使用骨粉交互紫水晶母岩可以使任意方向的紫水晶生长。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 岩浆块融化 (magmaBlockMelt)

使岩浆块的行为与冰块类似，挖掘时根据工具是否附魔精准采集来生成岩浆源或掉落方块。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 实体切换维度内存泄露修复 (entityDimensionChangeMemoryLeakFix)

修复实体因切换维度而删除自身时不会清除残留的记忆而导致内存泄露的问题。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`, `FEATURE`

## 禁止幽匿脉络生长 (disableSculkVeinGrowth)

幽匿催发体只会吸收经验，不会生成幽匿脉络等方块。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 允许非法信标效果 (allowInvalidBeaconEffect) `MC>=26.2`

重新引入应用信标效果时服务端不对客户端发送数据包进行验证导致的可设置双重信标效果，回退了26.2-pre-1的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 重新引入实体ID碰撞 (entityIDCollisionReintroduce) `MC>=26.2`

重新引入创建实体时构建ID仅对实体计数器自增而未检查世界中是否存在相同ID的实体导致的实体ID碰撞，回退了26.2-pre-1的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 实体ID碰撞修复 (entityIDCollisionFix) `MC<26.2`

修复了创建实体时构建ID仅对实体计数器自增而未检查世界中是否存在相同ID的实体导致的实体ID碰撞。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`, `FEATURE`

## 可再生下界岩 (renewableNetherrack)

使在空中生成的下界传送门像基岩版一样，在黑曜石底座两边各会有4个下界岩，使得底座共有12个方块。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 村民附魔不重复 (noDuplicateVillagerEnchants)

村民刷新交易时不会出现曾经刷新出过的附魔书，但是允许出现比曾经刷新出过的附魔书价格更低或是等级更高的附魔书。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 始终可用管理员方块 (alwaysAvailableGameMasterBlocks)

无论任何人任何游戏模式都可以使用管理员方块(调试棒，命令方块等)。

`false`: 遵循原版逻辑。  
`ops`: 只有管理员可以在任何游戏模式使用管理员方块。  
`true`: 任何人任何游戏模式都可以使用管理员方块。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `FEATURE`

## 重新引入末影龙删除跳过 (enderDragonRemoveSkipReintroduce) `MC>=26.1`

重新引入末影龙实体仅在死亡时间第200游戏刻时删除，回退了26.1-pre-2的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 旁观者可视化 (visibleSpectators)

使非旁观者模式玩家能够看到旁观者模式玩家。该规则移植自totos carpet tweaks。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 轻松放置无方块更新 (easyPlaceNoBlockUpdate)

当投影的轻松放置模式放置方块时，放置的方块不会触发方块更新。  
建议在服务端和客户端同时安装本模组以支持无属性方块的识别。  
`false`：禁用。  
`simple`：仅不产生方块更新。  
`true`：阻止大部分方块自检。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `simple`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 轻松放置无方块更新触发条件 (easyPlaceNoBlockUpdateCondition)

控制 `easyPlaceNoBlockUpdate` 的生效时机。  
`always`：总是生效。  
`sneaking`：仅在蹲下时生效。  
`standing`：仅在站立时生效。

- 类型: `string`
- 默认值: `always`
- 参考选项: `always`, `sneaking`, `standing`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 雪片生成无方块更新 (snowSpawnNoBlockUpdate)

下雪时生成的雪片不会触发方块更新。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 快捷放置水 (quickPlaceWater)

副手持冰时放置冰像水桶一样放置水。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 空聊天屏幕可补全玩家名称 (emptyChatScreenCanCompletePlayerName) `MC>=26.1`

在聊天屏幕(聊天栏)没有内容的情况下可以按下补全键补全玩家名称。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CLIENT`, `FEATURE`

## ScalableLux兼容 (scalableLuxCompatible)

使ScalableLux(StarLight)在加载区块时不会重新计算光照并兼容Carpet-TIS-Addition的lightUpdates规则。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 光照队列堵塞可加载光照计算完成区块 (lightQueueBlockedCanLoadLightedChunk)

使加载光照计算已经完成的区块时不再等待光照队列计算完成。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 玩家击杀直接获得经验 (playersKillDirectlyEnterXp)

当玩家击杀生物时将不会掉落经验而是直接给予玩家。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 旁观者点击传送门传送 (spectatorClickPortalTeleport) `MC<26.3`

玩家处于旁观者模式下点击下界传送门或末地传送门将会被传送到对应的维度，移植自Minecraft 26.3-snapshot-4

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 铜傀儡仅掉落正常形态 (copperGolemDropOnlyNormal) `MC>=1.21.9`

破坏铜傀儡像方块时只掉落正常形态(STANDING)，不会出现其他形态的掉落物。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入末地缺失地形 (theEndTerrainMissingReintroduced) `MC>=26.3`

重新引入在远距离末地地形生成大面积空缺的现象，回退了26.3-snapshot-6的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`

## 重新引入旁观者保留拴绳连接 (spectatorKeepLeashConnectionReintroduced) `MC>=1.21.10`

重新引入切换到旁观者模式时保留玩家与实体之间的拴绳连接，回退了25w33a的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`

## 重新引入巨型蘑菇破坏不可破坏方块 (hugeMushroomDestroyUnbreakableReintroduced) `MC>=1.21.5`

重新引入巨型蘑菇生长时破坏不可破坏方块，回退了25w02a的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `PORTING`, `FEATURE`

## 海带永不自然生长 (kelpNeverNaturalGrows)

海带不再自然生长，只能手动催熟。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重生方块永不爆炸 (respawnBlockNeverExplode)

床和重生锚在错误维度使用时不会爆炸。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 空气堆肥 (airCompost)

允许不使用物品右键堆肥桶进行堆肥。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 禁用绊线无延迟计划刻 (disableTripwireGenerateInstantScheduledTick) `MC==26.2`

绊线断电时会生成一个延迟为0的即时计划刻，开启后计划刻延迟改为1tick。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `BUGFIX`, `FEATURE`

## 阻止海豚丢弃物品动画堵塞 (preventDolphinItemDropAnimationClogging) `MC>=26.1`

阻止海豚丢弃物品时播放动画导致堵塞丢弃物品进程，回退了26.1-pre-2的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 发射器回收实体 (dispenserEntityRetrieval)

发射器使用桶回收水时可一并回收水中的鱼类变为鱼桶，或者是回收硫方怪变为硫方怪桶。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 快捷放置熔岩 (quickPlaceLava)

副手持岩浆块时放置岩浆块像熔岩桶一样放置熔岩。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入箭矢逐一检测并碰撞实体 (sequentialArrowHitEntityReintroduced) `MC>=1.21.11`

重新引入箭矢会逐一检测并碰撞沿途实体的行为，回退了25w41a的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 关闭TNT投掷 (disableTntDispense)

发射器发射TNT时不再将其点燃成TNT实体，而是像普通物品一样直接扔出。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 音符盒音高不变 (noteBlockNoteUnchanged)

右键点击音符盒时不再循环切换音高，但仍会产生方块更新。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 更好的轻松放置协议 (betterEasyPlaceProtocol)

补全一些投影的轻松放置模式放置方块无法同步的方块状态。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CLIENT`, `SURVIVAL`, `FEATURE`

## 信标无线中继 (wifiBeacon)

在一个已激活的信标效果范围内，如果有另一个信标，该信标会继承父信标的效果并向自己的范围广播。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 瞬时传送门传送 (instantPortalTeleport)

生成在传送门内的实体立即传送，不再等待实体首个tick执行再传送。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 打开饰纹陶罐界面 (openDecoratedPotGui) `MC>=1.20.4`

手中无物品时交互饰纹陶罐可操作饰纹陶罐中的物品。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 瞬时传播流体 (instantSpreadLiquid)

使流体不再添加流体刻，而是瞬时计算所有路径。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 禁止鸡下蛋 (disableChickenEggLaying)

使鸡不再下蛋。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 禁用区块封禁 (disableChunkBan)

防止因为发送的单个数据包过大导致玩家被踢出服务器。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 末影珍珠无末影螨 (enderPearlsNoEnderMites)

掷出的末影珍珠无论如何都不会生成末影螨。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 命令方块字符限制 (commandBlockCharacterLimit)

可调整命令方块中指令的字符数上限。

- 类型: `int`
- 默认值: `32500`
- 分类: `IGNY`, `CLIENT`, `CREATIVE`, `FEATURE`

## 水流可推动鱿鱼 (waterCanPushSquid)

水流可以使鱿鱼位移。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 下界传送门永远置于上层 (netherPortalsAlwaysOnRoof)

当在下界生成下界传送门时，最低生成高度处于Y轴坐标128格处。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 更好的滴水石锥生长 (betterPointedDripstoneGrow) `MC<26.1`

当滴水石锥附着于下表面的滴水石块上方为含水方块时，下方的滴水石锥可以生长。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 容器破坏随机动量移除 (containerBreakNoRandomMomentum)

破坏容器扔出物品时的随机动量将被移除。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 轻松放置可放置含水方块 (easyPlaceCanPlaceWaterloggedBlock)

当`betterEasyPlaceProtocol`规则开启时，轻松放置可以同步投影中含水方块的含水状态，使用时需要消耗副手上的冰物品。  
`offhand`: 使用时会消耗副手上的冰物品  
`true`: 使用时不会消耗物品

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CLIENT`, `SURVIVAL`, `FEATURE`

## 疯狂行为 (insaneBehaviors)

让投掷器和弹射物（以及被活塞破坏方块的掉落位置与速度）的随机速度按系统化的方式遍历所有可能的最极端值，然后反复遍历介于其间的所有中点，某种意义上相当于尝试一个分辨率缓慢增加的3维/5维"网格"中的每一个点。
对于投掷器和弹射物，此设置决定最大值对应旧的gaussian随机限制（"extreme"），还是1.19引入的三角分布随机限制（"sensible"）。两种设置在活塞破坏方块时功能相同。
`/insanebehaviors <reset/getstate/setstate>` 命令参见 `/carpet commandInsaneBehaviors`。
注意：insaneBehaviors 使用一个全局迭代器：任何触发事件都会使所有其他 insaneBehaviors 事件也步进一次迭代。  
**移植自 JoaCarpet**

- 类型: `string`
- 默认值: `off`
- 参考选项: `extreme`, `sensible`, `off`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 疯狂行为增量 (insaneBehaviorsIncrement)

决定 `insaneBehaviors` 规则的递增行为。若为 `normal`，计数器正常递增，直到当前分辨率的所有点耗尽，再进入下一个分辨率。
`loopCurrentResolution` 将在当前分辨率重新开始。
`freeze` 将同时停止计数器和分辨率的递增。  
**移植自 JoaCarpet**

- 类型: `string`
- 默认值: `normal`
- 参考选项: `normal`, `loopCurrentResolution`, `freeze`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 疯狂行为跳过已访问点 (insaneBehaviorsSkipVisitedPoints)

使 `insaneBehaviors` 规则跳过与之前分辨率重合的点，从而将总搜索空间减少一个趋近于 1/(2^resolution) 的比例。  
**移植自 JoaCarpet**

- 类型: `string`
- 默认值: `false`
- 参考选项: `true`, `false`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 疯狂行为矿车投掷例外 (insaneBehaviorsCartYeetingException)

通过禁用两种掉落物之一（载具本体物品和容器内物品），使矿车投掷测试成为可能，避免不同迭代器互相干扰。  
**移植自 JoaCarpet**

- 类型: `string`
- 默认值: `none`
- 参考选项: `none`, `disableVehicleItem`, `disableContainerContents`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 疯狂行为指令 (commandInsaneBehaviors)

用于 `insaneBehaviors` 规则的指令。
"reset" 将 `resolution` 和 `counter` 重置为默认值。"getstate" 与 "setstate" 用于手动读取和写入当前迭代状态。
用法:
`/insanebehaviors reset` - 重置分辨率和计数器;
`/insanebehaviors getstate` - 显示当前的分辨率和计数器;
`/insanebehaviors setstate <resolution> <counter>` - 设置分辨率和计数器。  
**移植自 JoaCarpet**

- 类型: `string`
- 默认值: `ops`
- 参考选项: `true`, `false`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `CREATIVE`, `FEATURE`

## 防止弱加载实体堆积 (preventWeakLoadingEntityPiling)

每20游戏刻清除一次所有处于弱加载区块中的凋灵之首和潜影弹。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 物品流向追踪 (itemFlowTracker)

追踪物品在容器、物品实体等之间的流动，详见 `itemFlowTrackerFastMark` 或 `commandItemFlowTracker` 规则。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `COMMAND`, `SURVIVAL`, `FEATURE`

## 物品流向追踪最大会话数 (itemFlowTrackerMaxSessions)

同时存在的追踪会话上限。达到上限时会优先回收最旧的会话，设为 0 表示不限制。  
需先开启 `itemFlowTracker`。

- 类型: `int`
- 默认值: `512`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 物品流向追踪快速标记 (itemFlowTrackerFastMark)

副手持有染料时丢弃主手物品会自动被标记为该染料颜色。  
需先开启 `itemFlowTracker`。

- 类型: `boolean`
- 默认值: `true`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 物品流向追踪指令 (commandItemFlowTracker)

使用 `/itemflowtracker` 指令所需的权限等级。  
需先开启 `itemFlowTracker`。  
用法:  
`/itemflowtracker mark <颜色> [<跟踪间隔>]` - 标记主手中的物品；  
`/itemflowtracker mark <颜色> <目标物品实体> [<跟踪间隔>]` - 标记世界中的指定的掉落物；  
`/itemflowtracker mark hex <rrggbb> [<跟踪间隔>]` - 使用自定义颜色；  
`/itemflowtracker status` - 列出所有追踪会话及其剩余额度；  
`/itemflowtracker clear` - 结束所有追踪会话并清除全部高亮。  
可选的 `<跟踪间隔>` 是轨迹采样间隔（tick），缺省为 5，填 0 关闭轨迹。  

- 类型: `string`
- 默认值: `ops`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `COMMAND`, `SURVIVAL`, `FEATURE`

## 物品流向追踪轨迹常驻 (itemFlowTrackerPersistentTrail)

开启后轨迹永不消失，直到关闭规则或执行 `/itemflowtracker clear`；关闭时轨迹会在 200 tick 后消失。  
需先开启 `itemFlowTracker`。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 拆解台 (uncraftingTable)

允许将物品放入工作台的结果槽并将其分解。  
同一产物有多个配方时，对着结果槽按丢弃键可轮换到下一个配方。  
该规则同样适用于合成器。将合成器命名为配方索引对应的数字即可使用（例如对应第一个配方时命名为1）。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `ENTERTAINMENT`, `FEATURE`

## 复制方块状态 (copyBlockState)

对着目标方块按Ctrl+Shift+中键时，把目标方块的方块状态与方块实体数据一并复制到手上的物品。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CLIENT`, `CREATIVE`, `FEATURE`

## 假玩家无碰撞 (fakePlayerNoCollision)

由`假玩家可以被推动 (fakePlayerCanPush)规则`迁移而来。

开启后假玩家与其他玩家之间不会互相推动。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## 飞行指令权限 (commandFly)

使用/fly命令切换飞行状态。

- 类型: `string`
- 默认值: `false`
- 参考选项: `false`, `true`, `ops`, `0`, `1`, `2`, `3`, `4`
- 分类: `IGNY`, `SURVIVAL`, `COMMAND`, `FEATURE`

## 生存飞行无碰撞 (survivalFlyNoClip)

生存或冒险模式下处于飞行状态时穿透方块与实体，效果类似旁观者。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `CLIENT`, `FEATURE`

## 旁观者可操作容器 (spectatorCanOperateContainer)

旁观者模式下可以正常拿取和放置容器内的物品、操作自己的背包，也能使用配方书和容器按钮。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 抓钩钓鱼竿 (grapplingFishingRods)

抛出的浮漂不再受重力与阻尼影响，钩住方块或实体后收竿会把玩家朝目标方向拉动。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `ENTERTAINMENT`, `FEATURE`

## 僵尸不再呼叫增援 (noZombieReinforcement)

僵尸受击时不再呼叫增援。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 末影龙火球可被击飞 (deflectableDragonFireball)

末影龙火球可以像火焰弹一样被近战武器或箭击飞。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY` `CLIENT`, `FEATURE`

## 重新引入矿车客户端骑乘状态同步 (minecartClientRidingStateSyncReintroduced) `MC>=26.3`

重新引入矿车在客户端侧的骑乘状态同步逻辑，使客户端在满足骑乘条件时也主动调用骑乘方法并返回成功结果，回退了26.3-snapshot-7的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 允许同一游戏刻接收多个移动数据包 (allowMultipleMovePacketsPerTick) `MC>=26.3`

重新引入客户端可在同一游戏刻内发送多个玩家移动数据包而不被踢出服务器，回退了26.3-snapshot-10的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 方块内部禁止放置 (blockInsideNoPlacement)

视线位于方块内部时无法放置方块。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `FEATURE`

## 载具免疫长矛破坏 (vehicleNoSpearBreak) `MC>=1.21.11`

载具无法被长矛破坏。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 饰纹陶罐免疫弹射物破坏 (decoratedPotNoProjectileBreak)

饰纹陶罐无法被箭、三叉戟等弹射物击碎。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 熔岩与水不生成方块 (noLavaWaterBlockGenerate)

岩浆与水接触时不会生成方块。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 开启所有规则 (enableAllRules)

将所有规则设为开启，布尔规则设为true，字符串和枚举规则优先选择on或true，否则随机选择非默认值。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `ENTERTAINMENT`, `FEATURE`

## 重新引入三叉戟多次伤害实体 (tridentMultipleDamageReintroduced)

重新引入同一把投掷的三叉戟可重复对多个实体造成伤害的行为，回退了25w44a的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 风弹不改变方块状态 (windChargeNoBlockStateChange)

风弹和风爆附魔不再改变方块状态，也不会因此打落展示框之类的悬挂实体。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `SURVIVAL`, `FEATURE`

## 重新引入低版本弹射 (legacyBounceReintroduced) `MC>=26.2`

把可弹跳方块的弹射动量还原为低版本的纯反射公式，并恢复水平碰撞时清零被撞方向速度的行为，回退了26.2-snapshot-1的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 重新引入双精度空气阻力 (doubleAirDragReintroduced) `MC>=26.2`

把空气阻力从float还原为double精度，回退了26.2-snapshot-6的更改。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 允许生成脆冰 (allowBrittleIceGenerated) `MC>=26.4`

水与蓝冰接触时允许生成脆冰。  
`exposed`：只在露天条件下生成，即该位置上方没有被方块遮挡

- 类型: `String`
- 默认值: `true`
- 参考选项: `false`, `true`, `exposed`
- 分类: `IGNY`, `FEATURE`

## 网络数据包错误不踢出玩家 (preventKickOnPacketError) `MC>=26.4`

服务器在网络数据包处理中抛出并捕获异常后，不再将玩家踢出服务器。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 唱片机播放列表 (jukeboxPlaylist) `MC<26.4`

唱片机上方存在容器时，当前唱片播放结束后自动播放容器中的下一张唱片，移植自Minecraft 26.4-snapshot-4。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `PORTING`, `FEATURE`

## 蜂蜜块可支撑方块 (honeyBlockSupportsBlocks) `MC<26.4`

修复蜂蜜块无法像粘液块一样支撑方块的问题，移植自Minecraft 26.4-snapshot-4。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CLIENT`, `PORTING`, `BUGFIX`

## 替换方块无方块更新 (replaceBlockNoBlockUpdate) `🐛Beta`

通过基于破坏方块的同时放置方块实现的替换方块可不触发方块更新。  
仅在创造模式可用。

- 类型: `boolean`
- 默认值: `false`
- 参考选项: `false`, `true`
- 分类: `IGNY`, `CREATIVE`, `CLIENT`, `FEATURE`
