# sj_mamoru_addon (бывший sjw_fixes) — различия и состояние

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon — `main` (baseline/default) + `dev`
(разработка); ветки `mamoru` здесь нет.
Текущий исходный jar: `sjw_fixes-0.20.0.jar` (SHA-256 `234af0201d316e861ff1177a75e5d33ad82adbdfb623509fe5ba92da70c7d303`).

## Backstab остаётся здесь (решение пользователя, Round 11)

Backstab — это фикс **нашей логики** (аддона), поэтому он **не переносится** в оригинальный
`sengoku-jidai-neoforge`, а остаётся в `sj_mamoru_addon` (`dev`):

- `StealthCritCooldownManagerMixin` (`io.github.ialexvoss.sjwfixes.mixin`):
  - `sjw$inCombat(Mob)`: `getTarget() != null || getLastHurtByMob() != null ||
    getKillCredit() != null` → цель в бою (в т.ч. с союзником) не даёт backstab;
  - `sjw$isBehind`: направление по `yBodyRot` (fallback `getYRot()`), а не `getYHeadRot()`;
  - poise-broken моб исключён; `sjw$markStealth` → `GuardBreakCrit.markStealth`.
- В `sengoku-jidai-neoforge` изменения `StealthCritCooldownManager`, `MeleeWeaponHitMixin`,
  `KunaiEntity` **откачены к `main`** (Round 11): оригинал не содержит нашей
  awareness/body-yaw логики.
- Патченный jar (`sjw_fixes-0.20.0-patched.jar`, SHA-256
  `8122a1e77f182c03bec6ac9067af9027a43a8e09e074021739839432e0c9ea86`) — текущий временный
  носитель backstab-фикса; исходник и патч добавлены в `dev`:
  - `src/main/java/io/github/ialexvoss/sjwfixes/mixin/StealthCritCooldownManagerMixin.java`
  - `patches/sjw_fixes-0.20.0-backstab.patch`
  - `dist/sjw_fixes-0.20.0-patched.jar`

## Остальные отличия от sjw_fixes 0.20.0

- `MobLimbHealing`/теги `bosses|elites`: **перенесены в `limbdamage`** (`dev`, `e6466a0`):
  LimbDamage теперь читает `limbdamage:bosses|elites` и не зависит от sjw_fixes.
- Backstab-логика уже в этом аддоне (не в sengoku) — см. выше.
- Остальные фиксы `sjw_fixes` 0.20.0 (posture, guard-break, spawner, Ramie, WarmWater,
  worldgen-кэши, DH LOD, боевой ребаланс) пока в аддоне; план переноса single-mod фиксов —
  `CLASSIFICATION.md`, задача R8-4 (осталось).
- Переименование `sjw_fixes` → `sj_mamoru_addon` (modid/пакет/ресурсы) — задача R8-5,
  пока не выполнено: в игре/сборке используется modid `sjw_fixes` и пропатченный jar.

## Что остаётся в аддоне (целевая картина)

`sj_mamoru_addon` — ванильный/общий слой: собственный контент, ребаланс ванильного поведения,
кросс-модовые связки (posture network для `sjw_client`, DH LOD), **backstab/stealth-логика**.
Фиксы, относящиеся только к Sengoku Jidai, — в `sengoku-jidai-neoforge` (`mamoru`); только к
LimbDamage — в `limbdamage` (`dev`); навыки/боевые искусства — в `sjw_skills` (`dev`).

## Round 12 (2026-12-25): клиентская логика Sengoku Jidai из sjw_client (R8-8)

- Из `sjw_client` 0.8.1 в аддон перенесены клиентские части, относящиеся к Sengoku Jidai:
  `posture/*` (PostureBridge, PostureClientState, PostureHud, PostureStyle, MobPostureRenderer,
  SengokuPose), `combat/{PostureDamageTooltip,TantoTooltip}`, миксины `SengokuPoiseMeterMixin`
  и `SengokuPostureTooltipMixin`, конфиг `postureBars`/`mobPostureBars`, текстура
  `posture_bar.png`, lang-ключи тултипов и регистрация HUD/событий.
- В аддоне: пакеты `io.github.ialexvoss.sjwfixes.client.*`, `ClientSetup` (вызывается из
  `SjwFixes` при `FMLEnvironment.dist.isClient()`), миксины добавлены в `sjw_fixes.mixins.json`
  (секция `client`), `assets/sjw_fixes/*`, `config/sjw_fixes-client.toml`. Серверная часть
  posture (`PostureNet`, `PlayerPostureWatch`) осталась в `SjwFixes` без изменений.
- `sjw_client` 0.9.0 теперь содержит только Distant Horizons + Chunky (`modes/*`, `pregen/*`,
  `DhCurvedQuadMergeMixin`, `MinecraftRenderMixin`, ключи `detailMode`/`naturalHorizon`).
  Подробности — в `DIFFERENCES.md` репозитория `sjw_client` (`dev`).
- Jar аддона: `dist/sjw_fixes-0.20.0-patched.jar`, SHA-256
  `a2276b392a6941b6a6fb7164b423191e7308d46d6ea80f12c1239783783afaa8` (backstab + клиентские
  классы; runtime modid пока `sjw_fixes`).
- Проверка клиента: `prod-client-268-autotest-r12` — 17/17 PASS; в логе
  `Sengoku's Posture Damage tooltip...`, `Sengoku Jidai's own poise meter hidden, the posture
  bar draws instead`, созданы `sjw_fixes-client.toml` и `sjw_client-client.toml`.

## Round 13 (2026-12-25): R8-5 — переименование в sj_mamoru_addon (0.21.0)

- modid: `sjw_fixes` → **`sj_mamoru_addon`**; версия `0.21.0`; displayName `SJ Mamoru Addon`;
  Java-пакет `io.github.ialexvoss.sjwfixes` → **`com.mamoru.sjmamoru`** (классы перенесены и
  переименованы; main-класс `SjwFixes` сохранил имя).
- ресурсы/конфиг/теги/язык:
  - `sjw_fixes.mixins.json` → `sj_mamoru_addon.mixins.json` (package `com.mamoru.sjmamoru.mixin`);
  - `assets/sjw_fixes/*` → `assets/sj_mamoru_addon/*`; `sjw_fixes.tooltip.*` → `sj_mamoru_addon.tooltip.*`;
  - `data/sjw_fixes/*` → `data/sj_mamoru_addon/*`; function tags `minecraft:load/tick` → `sj_mamoru_addon:...`;
  - HUD-слой `sjw_fixes:posture_bar` → `sj_mamoru_addon:posture_bar`;
  - конфиг `config/sjw_fixes-client.toml` → `config/sj_mamoru_addon-client.toml`.
- Все строковые константы `sjw_fixes` в скомпилированных классах и данных заменены (в т.ч.
  `TargetRank.BOSSES/ELITES` → `sj_mamoru_addon:bosses|elites`); `limbdamage` уже читает свои теги,
  `sjw_client` 0.9.0 от аддона не зависит.
- Jar: `dist/sj_mamoru_addon-0.21.0.jar`, SHA-256
  `af280f8e42482e1354700b8b656d4e8acee72c0d62b424d1b650a9940e8ec6a4` (122 874 байт);
  старый `sjw_fixes-0.20.0-patched.jar` удалён из dist и TLauncher (бэкап в `_work`/`user-mod-backups`).
- Проверка: autotest Round 13 на `sj_mamoru_addon-0.21.0.jar` — см. отчёт Round 13.
