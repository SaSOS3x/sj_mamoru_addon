# SJ Mamoru Addon

Аддон для **Sengoku Jidai** на **Minecraft 1.21.1 / NeoForge 21.1.x**: собственный контент,
ребаланс ванильного/Sengoku-поведения и кросс-модовая совместимость. Наследник **SJW Fixes**
(`sjw_fixes` 0.20.0).

English version: [README.md](README.md).

## Назначение

- Собственный контент и изменения поведения, не являющиеся фиксом одного конкретного мода.
- Кросс-модовые связки: сетевая синхронизация posture для `sjw_client`, правила LOD для Distant
  Horizons, опциональные worldgen-кэши и боевой ребаланс.
- Фиксы, относящиеся к **одному** моду, обычно пишутся в этот мод: фиксы Sengoku Jidai — в
  `sengoku-jidai-neoforge` (`mamoru`), фиксы конечностей — в `limbdamage` (`dev`), навыки и
  боевые искусства — в `sjw_skills` (`dev`).

Кодовая база переорганизуется из `sjw_fixes` 0.20.0 в этот аддон; текущее состояние и план
переноса — в `DIFFERENCES.md` / `PATCH_NOTES.md` / `CLASSIFICATION.md`.

## Ветки

| Ветка | Назначение |
|---|---|
| `main` | Baseline/релизный снимок. |
| `dev` | Активная разработка. |

Ветки `mamoru` в этом репозитории нет.

## Требования

- Minecraft 1.21.1, NeoForge 21.1+
- Java 21
- **Sengoku Jidai** 2.1.5 (обязателен для фич, патчащих/балансирующих его)
- Опционально: Lithostitched, Better Combat, Distant Horizons, `sjw_client`

## Планируемые/переносимые фичи

Из SJW Fixes 0.20.0: фиксы worldgen, спавна и загрузки чанков; блокировка оружием Sengoku под
NeoForge; синхронизация posture для `sjw_client`; боевой ребаланс stealth/guard-break
(множители stealth-удара, добивание/поломка танто, окно и криты guard-break); скейлинг здоровья
и стойки боссов/элит; визуальная броня; фикс краша Ramie; правило LOD стволов деревьев для
Distant Horizons. Чистые фиксы Sengoku Jidai и LimbDamage переносятся в соответствующие
репозитории.

## Примечания

- **Backstab/осведомлённость остаются в этом аддоне** (`dev`, `StealthCritCooldownManagerMixin`:
  body yaw + цель вне боя + проверка poise). Это логика аддона, а не фикс ядра Sengoku Jidai;
  в `sengoku-jidai-neoforge` её нет.
- Теги боссов/элит, нужные LimbDamage, теперь в `limbdamage` (`dev`).
- Автор: Mamoru. Текущие отличия от `sjw_fixes` 0.20.0 — в `DIFFERENCES.md`/`PATCH_NOTES.md`.
