# sj_mamoru_addon (бывший sjw_fixes) — различия и план

Репозиторий: https://github.com/SaSOS3x/sj_mamoru_addon — `main` (default) + `dev`
(разработка); ветки `mamoru` здесь нет.
Текущий исходный jar: `sjw_fixes-0.20.0.jar` (SHA-256 `234af0201d316e861ff1177a75e5d33ad82adbdfb623509fe5ba92da70c7d303`).

## Текущее состояние (Round 9, 2026-12-24)

- В Round 7 был пропатчен только один класс `sjw_fixes`:
  `StealthCritCooldownManagerMixin` (backstab awareness + body yaw). Патч и отчёт —
  `tools/work/addon-patches/`, `OLD_round7_backstab_*.md` рядом.
- **Round 9 (R8-4, частично):**
  - backstab awareness + body yaw перенесены в `sengoku-jidai-neoforge`
    (`StealthCritCooldownManager.tryConsume`/`isBehindTarget`, `MeleeWeaponHitMixin`,
    `KunaiEntity`; коммит `ff4bdabb` в ветке `mamoru`). Теперь stealth-крит работает без
    sjw_fixes; `sjw_fixes`-миксин `StealthCritCooldownManagerMixin` больше не нужен и должен
    быть удалён при переименовании/сборке `sj_mamoru_addon` (R8-5).
  - LimbDamage больше не зависит от тегов `sjw_fixes:bosses|elites`: теги перенесены в
    `limbdamage` (ветка `dev`, коммит `e6466a0`), `MobLimbHealing` читает `limbdamage:*`.
- **Пока R8-5 не выполнена**, в игре остаётся пропатченный `sjw_fixes-0.20.0-patched.jar`
  (на TLauncher/dist/server-native); его backstab-миксин дублирует уже перенесённые в оригинал
  правила и будет убран при сборке `sj_mamoru_addon`.
- В Round 8 поставлена задача **R8-4/R8-5**: перенести остальные фиксы, относящиеся только к
  Sengoku Jidai, в `sengoku-jidai-neoforge` (ветка `mamoru`), относящиеся только к LimbDamage —
  в `limbdamage` (ветка `dev`), а `sjw_fixes` переименовать в `sj_mamoru_addon` и оставить
  в нём только кросс-модовый/собственный контент. Карта переноса — `CLASSIFICATION.md`.

## Отличия Round 7 (перенесены в оригинал в Round 9)

1. **Backstab только по цели вне боя.** `sjw$inCombat`: `getTarget() != null ||
   getLastHurtByMob() != null || getKillCredit() != null` → stealth-крит запрещён, если цель
   в бою (в т.ч. с союзником) или уже получала урон. **Перенесено в
   `sengoku-jidai-neoforge` (Round 9).**
2. **Направление по телу (`yBodyRot`) вместо `getYHeadRot()`** — **перенесено в
   `sengoku-jidai-neoforge` (Round 9, `StealthCritCooldownManager.isBehindTarget/tryConsume`).**
3. В `sengoku-jidai-neoforge` теперь есть и `isInCombatOrAware`, и `isBehindTarget`, и проверка
   poise в `tryConsume`; `sjw_fixes` для backstab больше не требуется.

## Что остаётся в sj_mamoru_addon

См. `CLASSIFICATION.md`: `posture` сетевой мост к `sjw_client`, `DhThinWood` (Distant Horizons),
возможно часть worldgen-кэшей и боевого ребаланса (проверить по задачам R8-4/R8-5).
