# sj_mamoru_addon (бывший sjw_fixes) — патч-ноут

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon. Ветка `mamoru` — отличия от оригинала;
`mai` — база/оригинал (не перезаписывается).

## Round 7 (временный патч, подлежит переносу в sengoku-jidai-neoforge)

`sjw_fixes-0.20.0-patched.jar` (SHA-256 `8122a1e77f182c03bec6ac9067af9027a43a8e09e074021739839432e0c9ea86`):
единственный изменённый класс — `io.github.ialexvoss.sjwfixes.mixin.StealthCritCooldownManagerMixin`:

- добавлена проверка `sjw$inCombat(Mob)` (target / lastHurtByMob / killCredit) — backstab
  запрещён для цели в бою;
- `sjw$isBehind` считает направление по `yBodyRot` (fallback `getYRot()`) вместо `getYHeadRot()`.

Патч/дифф/исходник: `tools/work/addon-patches/{diff,source}/...`; бэкап оригинала —
`tools/work/user-mod-backups-2026-12-24/sjw_fixes-0.20.0.jar`.

## Round 8 — план

1. **R8-4**: перенести backstab awareness/body-yaw в `sengoku-jidai-neoforge` (ветка `mamoru`),
   затем убрать `StealthCritCooldownManagerMixin` из аддона. Перенести остальные single-mod
   фиксы по `CLASSIFICATION.md`.
2. **R8-5**: переименовать проект/мод `sjw_fixes` → `sj_mamoru_addon`; в `mamoru`-ветке
   оставить только кросс-модовый/собственный контент, обновить `neoforge.mods.toml`,
   `mixins.json`, пакет/ресурсы/теги/язык; собрать jar и проверить загрузку.
3. Теги `sjw_fixes:bosses|elites`, которые читает LimbDamage, перенести в `limbdamage`
   (R8-4) — иначе после удаления sjw_fixes LimbDamage потеряет тиры лечения.

Статус и результаты — в `ROUND8_FIX_REPORT.md` (раздел задач R8-4/R8-5).
