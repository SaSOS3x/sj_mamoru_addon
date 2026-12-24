# sj_mamoru_addon (бывший sjw_fixes) — различия и план

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon (ветка `mamoru`; `mai` — оригинал/база).
Текущий исходный jar: `sjw_fixes-0.20.0.jar` (SHA-256 `234af0201d316e861ff1177a75e5d33ad82adbdfb623509fe5ba92da70c7d303`).

## Текущее состояние (Round 8, 2026-12-24)

- В Round 7 был пропатчен только один класс `sjw_fixes`:
  `StealthCritCooldownManagerMixin` (backstab awareness + body yaw). Патч и отчёт —
  `tools/work/addon-patches/`, `OLD_round7_backstab_*.md` рядом.
- В Round 8 поставлена задача **R8-4/R8-5**: перенести фиксы, относящиеся только к Sengoku
  Jidai, в `sengoku-jidai-neoforge` (ветка `mamoru`), относящиеся только к LimbDamage — в
  `limbdamage` (ветка `mamoru`), а `sjw_fixes` переименовать в `sj_mamoru_addon` и оставить
  в нём только кросс-модовый/собственный контент. Карта переноса — `CLASSIFICATION.md`.
- **Пока перенос не завершён**, в игре остаётся пропатченный `sjw_fixes-0.20.0-patched.jar`
  (на TLauncher/dist/server-native) как временный носитель backstab body-yaw/awareness.
  После выполнения R8-4/R8-5 он будет заменён на `sj_mamoru_addon`.

## Отличия Round 7 (временные, подлежат переносу)

1. **Backstab только по цели вне боя.** `sjw$inCombat`: `getTarget() != null ||
   getLastHurtByMob() != null || getKillCredit() != null` → stealth-крит запрещён, если цель
   в бою (в т.ч. с союзником) или уже получала урон. Это исправление Sengoku Jidai —
   должно уйти в `sengoku-jidai-neoforge`.
2. **Направление по телу (`yBodyRot`) вместо `getYHeadRot()`** — исправление Sengoku Jidai
   (корова/животное с повёрнутой головой больше не получает backstab) — должно уйти в
   `sengoku-jidai-neoforge` (`StealthCritCooldownManager`/`MeleeWeaponHitMixin`).
3. В `sengoku-jidai-neoforge` уже добавлен `StealthCritCooldownManager.isInCombatOrAware` и
   его использование в `MeleeWeaponHitMixin`/`KunaiEntity`; body-yaw проверка пока только в
   пропатченном `sjw_fixes`.

## Что остаётся в sj_mamoru_addon

См. `CLASSIFICATION.md`: `posture` сетевой мост к `sjw_client`, `DhThinWood` (Distant Horizons),
возможно часть worldgen-кэшей и боевого ребаланса (проверить по задачам R8-4/R8-5).
