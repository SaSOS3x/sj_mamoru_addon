# sj_mamoru_addon (бывший sjw_fixes) — патч-ноут

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon — `main` (default) + `dev`
(разработка); ветки `mamoru` здесь нет.

## Round 9 (R8-4, частично)

- Backstab body-yaw/inCombat перенесены в `sengoku-jidai-neoforge` (`ff4bdabb`, ветка
  `mamoru`); `sjw_fixes`-миксин `StealthCritCooldownManagerMixin` больше не нужен — удалить
  при переименовании/сборке аддона.
- LimbDamage теги `bosses|elites` теперь свои (`limbdamage:bosses|elites`), зависимость от
  sjw_fixes снята (limbdamage `dev`, `e6466a0`).

## Round 7 (временный патч; теперь перенесён в оригинал)

`sjw_fixes-0.20.0-patched.jar` (SHA-256 `8122a1e77f182c03bec6ac9067af9027a43a8e09e074021739839432e0c9ea86`):
единственный изменённый класс — `io.github.ialexvoss.sjwfixes.mixin.StealthCritCooldownManagerMixin`:

- добавлена проверка `sjw$inCombat(Mob)` (target / lastHurtByMob / killCredit) — backstab
  запрещён для цели в бою;
- `sjw$isBehind` считает направление по `yBodyRot` (fallback `getYRot()`) вместо `getYHeadRot()`.

Патч/дифф/исходник: `tools/work/addon-patches/{diff,source}/...`; бэкап оригинала —
`tools/work/user-mod-backups-2026-12-24/sjw_fixes-0.20.0.jar`.

## Round 8/9 — план

1. **R8-4 (осталось):** перенести остальные single-mod фиксы по `CLASSIFICATION.md`
   (posture, guard-break crit, spawner-фиксы, Ramie, боевые фичи и т.д.) в
   `sengoku-jidai-neoforge` (ветка `mamoru`).
2. **R8-5:** переименовать проект/мод `sjw_fixes` → `sj_mamoru_addon`; в `dev`-ветке
   оставить только кросс-модовый/собственный контент, обновить `neoforge.mods.toml`,
   `mixins.json`, пакет/ресурсы/теги/язык; собрать jar и проверить загрузку/тестовым сервером.
3. `sjw_fixes`-миксин `StealthCritCooldownManagerMixin` удалить (его логика уже в оригинале).
