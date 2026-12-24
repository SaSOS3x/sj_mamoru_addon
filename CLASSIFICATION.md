# sjw_fixes 0.20.0 → sj_mamoru_addon: карта переноса фиксов

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon (`main` + `dev`; ветки `mamoru` нет).
Цель: фиксы, относящиеся только к Sengoku Jidai, перенести в `sengoku-jidai-neoforge`
(ветка `mamoru`), относящиеся только к LimbDamage — в `limbdamage` (ветка `dev`).
В `sj_mamoru_addon` остаётся только кросс-модовое/собственное содержимое аддона.

Это **план переноса**; статус задач — в `ROUND8_FIX_REPORT.md` (R8-4…R8-6).

## 1. Миксины, целящие прямо в классы Sengoku Jidai (→ sengoku-jidai-neoforge)

| Миксин sjw_fixes | Цель | Что делает / куда |
|---|---|---|
| `BloodSprayManagerMixin` | `com.shioh.sengoku.system.BloodSprayManager` | фикс кровяных частиц → sengoku |
| `ClanSamuraiEliteMixin` | `TakedaSamuraiEntity`, `SatomiSamuraiEntity`, `KobayakawaSamuraiEntity` | 10% клановых самураев — элита → sengoku |
| `PostureComponentMixin` | `PostureComponent` | posture не тикает дважды за тик → sengoku |
| `PostureHandlerAccessor` | `PostureHandler` | доступ к guard-break полям → sengoku |
| `PostureOverridesMixin` | `PostureOverrides` | правки posture → sengoku |
| `RamieCropBlockMixin` | `RamieCropBlock` | NeoForge `CropBlock.getGrowthSpeed` crash → sengoku |
| `SengokuPatrolSpawnerMixin` | 6 `*PatrolSpawner` | фикс спавна патрулей → sengoku |
| `SengokuSpawnSearchMixin` | 5 `*Spawner` | фикс поиска места спавна → sengoku |
| `SengokuTickSpawnMixin` | 5 spawner/event | фикс тик-спавна → sengoku |
| `ShinobiAmbushGoalMixin` | `ShinobiAmbushGoal` | фикс AI → sengoku |
| `ShinobiLordCombatGoalMixin` | `ShinobiLordCombatGoal` | фикс AI → sengoku |
| `SkeletonShieldBlockGoalMixin` | `SkeletonShieldBlockGoal` | фикс AI → sengoku |
| `StealthCritCooldownManagerMixin` | `StealthCritCooldownManager` | backstab: body yaw + цель вне боя. Часть уже в оригинале (`isInCombatOrAware`), body yaw перенести в sengoku → sengoku |
| `WarmWaterSystemMixin` | `WarmWaterSystem` | фикс системы тёплой воды → sengoku |
| `WeaponBlockGoalAccessor` | `WeaponBlockGoal` | доступ к posture-полям → sengoku |
| `WeaponBlockGoalMixin` | `WeaponBlockGoal` | фикс парирования/стойки → sengoku |
| `CropBlockInvoker` | `CropBlock` (vanilla) | вспомогательный для Ramie → sengoku |

## 2. Ванильные миксины, обслуживающие те же боевые фичи (→ sengoku-jidai-neoforge)

| Миксин | Цель | Куда |
|---|---|---|
| `PlayerAttackMixin` | `Player` | обёртка attack для guard-break crit → sengoku |
| `LivingEntityBlockingMixin` | `LivingEntity` | `isBlocking()` уважает анимацию блока Sengoku → sengoku |
| `LivingEntityReentrantHurtMixin` | `LivingEntity` | повторный hurt в guard-break → sengoku |
| `LivingEntityEquipmentInvoker` | `LivingEntity` | доступ к экипировке для visual armor → sengoku |
| `MobBrokenPoiseStillMixin` | `Mob` | сломанная стойка → sengoku |
| `TantoBreakEffectsMixin` | `LivingEntity` | эффекты поломки танто → sengoku |

## 3. Кросс-модовое / аддон-контент (остаётся в sj_mamoru_addon)

| Компонент | Почему остаётся |
|---|---|
| `posture/PostureNet`, `PosturePayload`, `PostureSyncable`, `PlayerPostureWatch` + `SjwFixes.sendMobPosture` | сетевой мост posture → `sjw_client` HUD (кросс-модовое) |
| `DhThinWood`, `DhThinWoodMixin` | правило LOD для Distant Horizons (опциональный аддон, не Sengoku) |
| `VillagerTypePrefill`, `SpawnChunkGuard` | общие серверные оптимизации/guard, не привязаны к одному моду (проверить при переносе) |
| `VisualArmor`/`DifficultyScaling`/`TargetRank`/`StealthMultipliers`/`TantoFinisher`/`GuardBreakCrit`/`WeaponPosture` | боевой ребаланс/аддон-контент; **проверить**: чистые фиксы Sengoku перенести, чистый ребаланс оставить в аддоне |
| `NoiseBiomeCache`, `BeardColumnCache`, `BeardifierCells`, `AdjustableBeardRegistryMixin`, `BeardifierCellMixin`, `InBiomeConditionMixin` | worldgen-кэши/оптимизации; **проверить**: если нужны только для worldgen Sengoku — перенести в sengoku, иначе оставить в аддоне |
| `data/sjw_fixes/function/boss_hp*`, `data/minecraft/tags/function/{load,tick}.json` | скейлинг HP боссов Sengoku — перенести в sengoku |
| `data/sjw_fixes/tags/entity_type/{bosses,elites}.json` | **нужны LimbDamage** (`MobLimbHealing` читает `sjw_fixes:bosses/elites`) → перенести теги в `limbdamage` и переключить чтение на `limbdamage:bosses/elites` (или поддержать оба) |

## 4. Что уже сделано в Round 7/8/9 для backstab

- `sengoku`: `StealthCritCooldownManager.isInCombatOrAware`, `MeleeWeaponHitMixin`, `KunaiEntity` — глобальная проверка «цель в бою».
- `sjw_fixes` (патченный jar): `sjw$onlyFromBehind` — `sjw$inCombat` + `sjw$isBehind` по `yBodyRot`.
- **Round 9 (R8-4):** body-yaw/`inCombat`/poise перенесены в `sengoku` (`StealthCritCooldownManager.isBehindTarget` + `tryConsume`, `MeleeWeaponHitMixin`, `KunaiEntity`; коммит `ff4bdabb`). `sjw_fixes`-миксин для backstab больше не нужен; удалить его при сборке `sj_mamoru_addon`.
- **Round 9 (R8-4):** LimbDamage получил собственные теги `limbdamage:bosses|elites` и больше не читает `sjw_fixes:*` (limbdamage `dev`, `e6466a0`).

## 5. Теги/зависимости, которые надо поправить при переименовании

- `sjw_fixes` читается LimbDamage (`sjw_fixes:bosses|elites`) → после переноса тегов в `limbdamage` код LimbDamage не должен зависеть от `sjw_fixes`.
- `sjw_fixes` `boss_hp*` вызывает `sengoku`-сущности; перенести функции/тик-теги в `sengoku`.
- `sjw_client` может ожидать modid `sjw_fixes` (проверить зависимости/сеть posture); при переименовании в `sj_mamoru_addon` обновить `neoforge.mods.toml` и, при необходимости, `sjw_client` (или оставить compatibility-алиас).
- `neoforge.mods.toml`sjw_fixes имеет зависимости `sengoku`, `lithostitched`, `bettercombat`; у нового аддона оставить только реально нужные.
