# SJ Mamoru Addon

Аддон для **Sengoku Jidai** на **Minecraft 1.21.1 / NeoForge 21.1.x**: собственный контент,
ребаланс ванильного/Sengoku-поведения и кросс-модовая совместимость. Наследник **SJW Fixes**
(`sjw_fixes` 0.20.0).

English version: [README.md](README.md).

## Назначение

- Собственный контент и изменения поведения, не являющиеся фиксом одного конкретного мода.
- **Клиентские части, относящиеся к Sengoku Jidai**: шкала стойкости в стиле Sekiro над
  хотбаром, шкалы стойкости мобов с метками 破 / 止, скрытие собственной шкалы poise Sengoku,
  тултипы стойкости и танто (перенесены сюда из `sjw_client` 0.8.1 в Round 12).
- Кросс-модовые связки: правила LOD для Distant Horizons, опциональные worldgen-кэши и боевой
  ребаланс.
- Фиксы, относящиеся к **одному** моду, обычно пишутся в этот мод: фиксы Sengoku Jidai — в
  `sengoku-jidai-neoforge` (`mamoru`), фиксы конечностей — в `limbdamage` (`dev`), навыки и
  боевые искусства — в `sjw_skills` (`dev`).

Кодовая база переорганизуется из `sjw_fixes` 0.20.0 в этот аддон; текущее состояние и план
переноса — в `DIFFERENCES.md` / `PATCH_NOTES.md` / `CLASSIFICATION.md`.

## Клиентские части Sengoku Jidai (Round 12, из `sjw_client`)

`sjw_client` 0.9.0+ содержит только Distant Horizons и Chunky. Всё клиентское, что относится к
Sengoku Jidai, живёт в этом аддоне (только на физическом клиенте):

- `client/posture/*` — `PostureBridge`, `PostureClientState`, `PostureHud`, `PostureStyle`,
  `MobPostureRenderer`, `SengokuPose`; слой HUD — `sj_mamoru_addon:posture_bar`, текстура —
  `assets/sj_mamoru_addon/textures/gui/posture_bar.png`;
- `client/combat/PostureDamageTooltip`, `client/combat/TantoTooltip`;
- миксины `SengokuPoiseMeterMixin` (скрывает собственную шкалу poise Sengoku) и
  `SengokuPostureTooltipMixin` (реальный урон стойке в тултипе предмета) — в секции `client`
  файла `sj_mamoru_addon.mixins.json`;
- конфиг `config/sj_mamoru_addon-client.toml`: `postureBars` и `mobPostureBars` (по умолчанию true);
- lang-ключи `sj_mamoru_addon.tooltip.tanto.*`.

`ClientSetup` вызывается из `SjwFixes` только при `FMLEnvironment.dist.isClient()`; серверная
часть сети posture остаётся в `SjwFixes` (`PostureNet`, `PlayerPostureWatch`), как и раньше.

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
- Опционально: Lithostitched, Better Combat, Distant Horizons

## Планируемые/переносимые фичи

Из SJW Fixes 0.20.0: фиксы worldgen, спавна и загрузки чанков; блокировка оружием Sengoku под
NeoForge; синхронизация posture и клиентский HUD стойкости; боевой ребаланс stealth/guard-break
(множители stealth-удара, добивание/поломка танто, окно и криты guard-break); скейлинг здоровья
и стойки боссов/элит; визуальная броня; фикс краша Ramie; правило LOD стволов деревьев для
Distant Horizons. Чистые фиксы Sengoku Jidai и LimbDamage переносятся в соответствующие
репозитории.

## Примечания

- **Backstab/осведомлённость остаются в этом аддоне** (`dev`, `StealthCritCooldownManagerMixin`:
  body yaw + цель вне боя + проверка poise). Это логика аддона, а не фикс ядра Sengoku Jidai;
  в `sengoku-jidai-neoforge` её нет.
- **Клиентская логика стойкости тоже здесь** (`client/*`, два клиентских миксина Sengoku);
  `sjw_client` 0.9.0+ — только Distant Horizons + Chunky. Классы/ключи/текстура posture из
  `sjw_client` 0.8.1 больше не используются.
- Теги боссов/элит, нужные LimbDamage, теперь в `limbdamage` (`dev`).
- **Переименовано в Round 13 (R8-5):** runtime modid теперь `sj_mamoru_addon`, версия **0.21.0**,
  Java-пакет `com.mamoru.sjmamoru` (главный класс `SjwFixes`), конфиг миксинов
  `sj_mamoru_addon.mixins.json`, ресурсы `assets/sj_mamoru_addon/*`, конфиг
  `config/sj_mamoru_addon-client.toml`, слой HUD `sj_mamoru_addon:posture_bar`, lang-ключи
  `sj_mamoru_addon.tooltip.tanto.*`. Собранный jar: `dist/sj_mamoru_addon-0.21.0.jar` (SHA-256
  `af280f8e42482e1354700b8b656d4e8acee72c0d62b424d1b650a9940e8ec6a4`), с backstab-патчем и
  перенесёнными клиентскими классами. Исходники изменений — `src/main/java/com/mamoru/sjmamoru/`
  (`SjwFixes.java`, `client/*`, три миксина) и `src/main/resources/`.
- Автор: Mamoru. Текущие отличия от `sjw_fixes` 0.20.0 — в `DIFFERENCES.md`/`PATCH_NOTES.md`.
