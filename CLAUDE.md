@~/Documents/Projects/Minecraft/MinecraftDeveloperPortal/.claude/profiles/legacy-forge.md

# Rustic Delight - `version/1.20`

**This file describes the `version/1.20` line**: Minecraft 1.20.1, Forge.
Built with ForgeGradle (legacy, maintenance only).

It belongs to whichever folder has this branch checked out - the main `RusticDelight` folder or a worktree
under `RusticDelight/.worktrees/`. A session started in a worktree also loads the main folder's CLAUDE.md,
which describes another line; for this folder, this file is the one that applies. Confirm with
`git branch --show-current`. `MinecraftDeveloperPortal/data/mods.json` lists every line of the mod.

A rustic add-on for Farmer's Delight: coffee, cotton, bell peppers, pancakes, calamari and more.
Mod ID `rusticdelight`.

Split build: the Fabric lines are `fabric/*` (Loom); the NeoForge and Forge lines are `version/*`
(ModDevGradle, ForgeGradle), single-loader despite the prefix.

On the Fabric lines, Farmer's Delight Refabricated comes from the Modrinth maven as `<mc>-<fdr>`,
published against the base MC version (`dependency-sources.md`). REI and JEI availability lags the ladder; run
`/mc-check-deps` before assuming one exists for a rung.

## This line

- **Forge-only line (ForgeGradle) despite the `version/` prefix.**
- Java 17, Mojang mappings with Parchment.
- Datagen: `runData`. Output: `src/generated/resources`, never hand-edited.
- Game tests in `src/test` (`runGameTestServer`), laid out as Chopper's Delight's 1.20.1 line: `GameTests` lists them, `TestCompat` holds the calls that differ by version. The first checks that content a player turned off is in no creative tab, which JEI and EMI list from.
- The Iced Coffee icon (2026-12-29, the developer's choice): their own drawing with only its shades changed, browns from a photo
  of an iced americano: clear red-brown at the top, their near-black at the bottom, no tan or cream (that read as milk). Its
  coaster has the same shades, row for row.
- The placed Frozen Pancakes and Frozen Cheesecake (2026-12-28, the developer's choices): recolours, their patterns and shapes
  as before. Pancakes fully blue, `#3a8ac8` to `#a4dafb`, no baked edges; the cheesecake's glaze in the same blue with a few
  shine pixels; frosting and cream a clean white with faint sky-blue shadows, never beige ("very dirty"); nothing on top. The
  pancake's and the cheesecake slice's coasters are in the same colours; the item icons and the cookie's coaster have
  their own. A change to one isn't carried over to the others unasked. The pancakes' frosting has a second,
  smaller layer centred on the first (2026-12-29), as the cheesecake's cream does.
- Published with `publishMods` from `build.gradle`, with the `-PpublishDryRun` flag. Uploads are tagged from `supported_minecraft_versions`.
- Hand-authored access transformer: `src/main/resources/META-INF/accesstransformer.cfg`. A first suspect when a port fails to load.
