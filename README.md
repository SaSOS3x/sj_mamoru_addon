# SJ Mamoru Addon

An addon for **Sengoku Jidai** on **Minecraft 1.21.1 / NeoForge 21.1.x** that adds its own
content, rebalances vanilla/Sengoku behaviour and carries cross-mod compatibility patches. It is
the successor of **SJW Fixes** (`sjw_fixes` 0.20.0).

Russian version: [README.ru.md](README.ru.md).

## Scope

- Own content and behaviour changes that are not a fix of a single mod.
- Cross-mod glue: posture network sync for `sjw_client`, Distant Horizons LOD rules, optional
  world-generation caches and combat rebalance.
- Fixes that belong to **one** mod are normally developed in that mod instead:
  Sengoku Jidai fixes in `sengoku-jidai-neoforge` (`mamoru`), limb-specific fixes in
  `limbdamage` (`dev`), skill/martial-arts content in `sjw_skills` (`dev`).

The codebase is being reorganised from `sjw_fixes` 0.20.0 into this addon; the current state and
migration plan are described in `DIFFERENCES.md` / `PATCH_NOTES.md` / `CLASSIFICATION.md`.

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
- Optional: Lithostitched, Better Combat, Distant Horizons, `sjw_client`

## Planned / migrated features

From the SJW Fixes 0.20.0 feature set: world generation, spawning and chunk-loading fixes;
Sengoku weapon blocking under NeoForge; posture synchronisation for `sjw_client`; stealth /
guard-break combat rebalance (stealth hit multipliers, tanto finisher/break effects, guard-break
window and crits); boss/elite health and posture scaling; visual armour; Ramie crop crash fix;
Distant Horizons tree-trunk LOD rule. Items that are pure Sengoku Jidai or LimbDamage fixes are
moved to those repositories.

## Notes

- **Backstab/awareness fixes stay in this addon** (`dev`, `StealthCritCooldownManagerMixin`:
  body yaw + target must be out of combat + poise check). They are addon logic, not a
  Sengoku Jidai core fix; `sengoku-jidai-neoforge` does not contain them.
- Boss/elite tags used by LimbDamage now live in `limbdamage` (`dev`).
- Made by Mamoru. See `DIFFERENCES.md` and `PATCH_NOTES.md` for the current diff from the
  original `sjw_fixes` 0.20.0.
