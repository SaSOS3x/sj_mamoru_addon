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
