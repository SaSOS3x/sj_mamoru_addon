# sj_mamoru_addon (бывший sjw_fixes) — патч-ноут

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon — `main` (baseline/default) + `dev`
(разработка); ветки `mamoru` здесь нет.

## Round 11 (2026-12-24): backstab остаётся в аддоне

- Backstab (body yaw + цель вне боя + poise) **остаётся в `sj_mamoru_addon`**; из
  `sengoku-jidai-neoforge` (`mamoru`) он откачен к оригиналу (`main`).
- В `dev` добавлены:
  - `src/main/java/io/github/ialexvoss/sjwfixes/mixin/StealthCritCooldownManagerMixin.java`
    (пропатченный класс);
  - `patches/sjw_fixes-0.20.0-backstab.patch`;
  - `dist/sjw_fixes-0.20.0-patched.jar` (SHA-256
    `8122a1e77f182c03bec6ac9067af9027a43a8e09e074021739839432e0c9ea86`);
  - README (English + Russian) исправлен: backstab остаётся здесь.
- `dist/sjw_fixes-0.20.0-patched.jar` — временный носитель до переименования modid в
  `sj_mamoru_addon` (R8-5).
- LimbDamage-теги `bosses|elites` уже перенесены в `limbdamage` (`dev`, `e6466a0`).

## Round 7 (исторический патч backstab — теперь закреплён в аддоне)

`sjw_fixes-0.20.0-patched.jar`: единственный изменённый класс —
`StealthCritCooldownManagerMixin`:
- `sjw$inCombat(Mob)` (target / lastHurtByMob / killCredit) — backstab запрещён для цели в бою;
- `sjw$isBehind` — направление по `yBodyRot` (fallback `getYRot()`) вместо `getYHeadRot()`.

Патч/дифф/исходник: `tools/work/addon-patches/{diff,source}/...` и `dev`-ветка репозитория;
бэкап оригинала — `tools/work/user-mod-backups-2026-12-24/sjw_fixes-0.20.0.jar`.

## Осталось

- **R8-4 (осталось):** перенести remaining single-mod фиксы по `CLASSIFICATION.md` в
  `sengoku-jidai-neoforge` (`mamoru`) / `limbdamage` (`dev`).
- **R8-5:** переименовать `sjw_fixes` → `sj_mamoru_addon` (modid/пакет/ресурсы), собрать новый
  jar, проверить на клиенте/сервере.
- **R8-6:** `sjw_skills` — код не менялся.

## Round 12 (2026-12-25): клиентская логика Sengoku из sjw_client

- Перенесены в аддон: `client/posture/*` (6 классов), `client/combat/{PostureDamageTooltip,
  TantoTooltip}`, миксины `SengokuPoiseMeterMixin`, `SengokuPostureTooltipMixin`, конфиг
  `postureBars`/`mobPostureBars`, текстура и lang-ключи `sjw_fixes.tooltip.tanto.*`.
- `SjwFixes` теперь принимает `ModContainer` и при `dist.isClient()` вызывает
  `client.ClientSetup.register(container)`; серверная часть не изменилась.
- `sjw_fixes.mixins.json`: добавлена секция `client` с двумя миксинами.
- `sjw_client` 0.9.0 = только DH + Chunky; старый `sjw_client-0.8.1.jar` удалить.
- Jar: `dist/sjw_fixes-0.20.0-patched.jar`, SHA-256
  `a2276b392a6941b6a6fb7164b423191e7308d46d6ea80f12c1239783783afaa8`.
- Тест клиента: autotest Round 12 17/17 PASS на раздельных jar; posture-миксины и tooltip
  подтверждены в `latest.log`.

## Round 13 (2026-12-25): R8-5 — rename sjw_fixes → sj_mamoru_addon

- modid/версия/пакет: `sj_mamoru_addon` 0.21.0, `com.mamoru.sjmamoru`, `SjwFixes`; конфиг
  `sj_mamoru_addon.mixins.json`, `assets/sj_mamoru_addon/*`, `data/sj_mamoru_addon/*`,
  `config/sj_mamoru_addon-client.toml`, `sj_mamoru_addon.tooltip.*`, `sj_mamoru_addon:posture_bar`.
- В скомпилированных классах заменены все UTF8-константы `sjw_fixes` → `sj_mamoru_addon` и
  `io/github/ialexvoss/sjwfixes` → `com/mamoru/sjmamoru`; пути классов переименованы; данные и
  mcfunction-функции переименованы; `TargetRank` теги теперь `sj_mamoru_addon:bosses|elites`.
- Jar: `dist/sj_mamoru_addon-0.21.0.jar`, SHA-256
  `af280f8e42482e1354700b8b656d4e8acee72c0d62b424d1b650a9940e8ec6a4` (122 874 байт).
- Backstab остаётся (`StealthCritCooldownManagerMixin`), клиентская логика Sengoku из sjw_client
  остаётся в аддоне (`client/*`, 2 миксина).
- Старый `sjw_fixes-0.20.0-patched.jar` выведен из сборки; в существующих мирах/конфигах
  останется только предупреждение об отсутствии старого modid (контента, привязанного к
  registry, у аддона нет), новые настройки — в `sj_mamoru_addon-client.toml`.
