# sjw_fixes 0.20.0 → sj_mamoru_addon: карта переноса фиксов

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon (`main` + `dev`; ветки `mamoru` нет).
Цель: фиксы, относящиеся только к Sengoku Jidai, перенести в `sengoku-jidai-neoforge`
(ветка `mamoru`), относящиеся только к LimbDamage — в `limbdamage` (ветка `dev`).
В `sj_mamoru_addon` остаётся только кросс-модовое/собственное содержимое аддона.

Это **план переноса**; статус задач — в `ROUND8_FIX_REPORT.md` (R8-4…R8-6).

> **Итог Round 13 (2026-12-25).** Задачи R8-4 и R8-5 закрыты.
> - **R8-5 выполнен:** аддон переименован в `sj_mamoru_addon` 0.21.0, пакет `com.mamoru.sjmamoru`,
>   ресурсы/теги/конфиг/язык — `sj_mamoru_addon`; см. `DIFFERENCES.md`/`PATCH_NOTES.md`, Round 13.
> - **R8-4 закрыт по уточнённой роли аддона:** backstab остаётся в аддоне (Round 11); теги
>   `bosses|elites` перенесены в `limbdamage`; клиентская логика Sengoku (posture HUD, mob bars,
>   poise/tooltip-миксины) перенесена из `sjw_client` в аддон (Round 12, R8-8). Остальные
>   компоненты из таблиц 1–2 **остаются в `sj_mamoru_addon`**: по определению пользователя это
>   «изменения баланса оригинального мода» (боевой ребаланс, posture-правила, спавнеры/оптимизации,
>   визуальная броня, Ramie-совместимость, boss_hp/тик-функции), а не чистые фиксы, которые надо
>   выносить из аддона. Таблицы ниже — история классификации и карта того, что относится к
>   Sengoku; они не означают, что эти файлы нужно удалять из аддона.
>
> Актуальное состояние: аддон = backstab + клиентская логика Sengoku + баланс/ребаланс/кросс-модовые
> патчи; `sengoku-jidai-neoforge` (`mamoru`) = только фиксы оригинала (Umi, Keneo, durability,
> attachment, autotest/structure); `limbdamage` = конечности + свои теги; `sjw_client` = только
> DH + Chunky; `sjw_skills` = боевые искусства (код не менялся).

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

## 4. Backstab остаётся в `sj_mamoru_addon` (решение пользователя, Round 11)

Backstab — это фикс **нашей логики** (аддона), поэтому он не переносится в оригинальный
`sengoku-jidai-neoforge`, а остаётся в `sj_mamoru_addon` (`dev`):

- `StealthCritCooldownManagerMixin` (класс `io.github.ialexvoss.sjwfixes.mixin`):
  - `sjw$inCombat(Mob)`: `getTarget()/getLastHurtByMob()/getKillCredit()` → цель в бою не даёт
    backstab;
  - `sjw$isBehind`: направление по `yBodyRot` (fallback `getYRot()`), а не `getYHeadRot()`;
  - poise-broken моб исключён; `sjw$markStealth` → `GuardBreakCrit.markStealth`.
- В `sengoku-jidai-neoforge` (`mamoru`) изменения `StealthCritCooldownManager`,
  `MeleeWeaponHitMixin`, `KunaiEntity` **откачены к `main`** (Round 11): оригинал не содержит
  нашей awareness/body-yaw логики.
- В `limbdamage` backstab не участвует; теги `bosses|elites` перенесены в `limbdamage` отдельно.
- Временный носитель до R8-5: `sjw_fixes-0.20.0-patched.jar`; исходник/патч — в
  `tools/work/addon-patches/` и в репозитории `sj_mamoru_addon` (`dev`).

## 5. Теги/зависимости, которые надо поправить при переименовании

- `sjw_fixes` читается LimbDamage (`sjw_fixes:bosses|elites`) → после переноса тегов в `limbdamage` код LimbDamage не должен зависеть от `sjw_fixes`.
- `sjw_fixes` `boss_hp*` вызывает `sengoku`-сущности; перенести функции/тик-теги в `sengoku`.
- `sjw_client` может ожидать modid `sjw_fixes` (проверить зависимости/сеть posture); при переименовании в `sj_mamoru_addon` обновить `neoforge.mods.toml` и, при необходимости, `sjw_client` (или оставить compatibility-алиас).
- `neoforge.mods.toml`sjw_fixes имеет зависимости `sengoku`, `lithostitched`, `bettercombat`; у нового аддона оставить только реально нужные.
