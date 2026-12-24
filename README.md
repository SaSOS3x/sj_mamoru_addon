# SJ Mamoru Addon

An addon for **Sengoku Jidai** on **Minecraft 1.21.1 / NeoForge 21.1.x** that adds its own
content, rebalances vanilla/Sengoku behaviour and carries cross-mod compatibility patches. It is
the successor of **SJW Fixes** (`sjw_fixes` 0.20.0).

Russian version: [README.ru.md](README.ru.md).

## Scope

- Own content and behaviour changes that are not a fix of a single mod.
- **Client parts related to Sengoku Jidai**: Sekiro-style posture bar above the hotbar, mob
  posture bars with the 破 / 止 marks, hiding of Sengoku's own poise meter, posture and tanto
  tooltips (moved here from `sjw_client` 0.8.1 in Round 12).
- Cross-mod glue: Distant Horizons LOD rules, optional world-generation caches and combat
  rebalance.
- Fixes that belong to **one** mod are normally developed in that mod instead:
  Sengoku Jidai fixes in `sengoku-jidai-neoforge` (`mamoru`), limb-specific fixes in
  `limbdamage` (`dev`), skill/martial-arts content in `sjw_skills` (`dev`).

The codebase is being reorganised from `sjw_fixes` 0.20.0 into this addon; the current state and
migration plan are described in `DIFFERENCES.md` / `PATCH_NOTES.md` / `CLASSIFICATION.md`.

## Client parts of Sengoku Jidai (Round 12, moved from `sjw_client`)

`sjw_client` 0.9.0+ contains only Distant Horizons and Chunky. Everything client-side that
belongs to Sengoku Jidai lives in this addon (on the physical client only):

- `client/posture/*` — `PostureBridge`, `PostureClientState`, `PostureHud`, `PostureStyle`,
  `MobPostureRenderer`, `SengokuPose`; the HUD layer is `sj_mamoru_addon:posture_bar` and the texture
  is `assets/sj_mamoru_addon/textures/gui/posture_bar.png`;
- `client/combat/PostureDamageTooltip`, `client/combat/TantoTooltip`;
- mixins `SengokuPoiseMeterMixin` (hides Sengoku's own poise meter) and
  `SengokuPostureTooltipMixin` (real posture damage in the item tooltip), listed under `client`
  in `sj_mamoru_addon.mixins.json`;
- config `config/sj_mamoru_addon-client.toml`: `postureBars` and `mobPostureBars` (both default true);
- lang keys `sj_mamoru_addon.tooltip.tanto.*`.

`ClientSetup` is invoked from `SjwFixes` only when `FMLEnvironment.dist.isClient()`; the server
side of the posture network stays in `SjwFixes` (`PostureNet`, `PlayerPostureWatch`) as before.

## Branches

| Branch | Purpose |
|---|---|
| `main` | Baseline/release snapshot. |
| `dev` | Active development. |

There is no `mamoru` branch in this repository.

## Requirements

- Minecraft 1.21.1, NeoForge 21.1+
- Java 21
- **Sengoku Jidai** 2.1.5 (required for the features that patch/balance it)
- Optional: Lithostitched, Better Combat, Distant Horizons

## Planned / migrated features

From the SJW Fixes 0.20.0 feature set: world generation, spawning and chunk-loading fixes;
Sengoku weapon blocking under NeoForge; posture synchronisation and client posture HUD; stealth /
guard-break combat rebalance (stealth hit multipliers, tanto finisher/break effects, guard-break
window and crits); boss/elite health and posture scaling; visual armour; Ramie crop crash fix;
Distant Horizons tree-trunk LOD rule. Items that are pure Sengoku Jidai or LimbDamage fixes are
moved to those repositories.

## Notes

- **Backstab/awareness fixes stay in this addon** (`dev`, `StealthCritCooldownManagerMixin`:
  body yaw + target must be out of combat + poise check). They are addon logic, not a
  Sengoku Jidai core fix; `sengoku-jidai-neoforge` does not contain them.
- **Client posture logic stays here too** (`client/*`, two Sengoku client mixins); `sjw_client`
  0.9.0+ is only Distant Horizons + Chunky. `sjw_client` 0.8.1's posture classes/keys/texture
  are not used any more.
- Boss/elite tags used by LimbDamage now live in `limbdamage` (`dev`).
- **Renamed in Round 13 (R8-5):** runtime modid is now `sj_mamoru_addon`, version **0.21.0**,
  Java package `com.mamoru.sjmamoru` (main class `SjwFixes`), mixins config
  `sj_mamoru_addon.mixins.json`, assets `assets/sj_mamoru_addon/*`, config
  `config/sj_mamoru_addon-client.toml`, HUD layer `sj_mamoru_addon:posture_bar`, lang keys
  `sj_mamoru_addon.tooltip.tanto.*`. Built jar: `dist/sj_mamoru_addon-0.21.0.jar` (SHA-256
  `af280f8e42482e1354700b8b656d4e8acee72c0d62b424d1b650a9940e8ec6a4`), with backstab patch and
  the moved client classes. Source of the changes: `src/main/java/com/mamoru/sjmamoru/`
  (`SjwFixes.java`, `client/*`, three mixins) and `src/main/resources/`.
- Made by Mamoru. See `DIFFERENCES.md` and `PATCH_NOTES.md` for the current diff from the
  original `sjw_fixes` 0.20.0.
