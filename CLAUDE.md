@~/Documents/Projects/Minecraft/MinecraftDeveloperPortal/.claude/profiles/fabric-loom.md

# Rustic Delight - `fabric/26.4`

**This file describes the `fabric/26.4` line**: Minecraft 26.4 and 26.4.1, Fabric. Migrated from `fabric/26.3` on 2026-12-10.
Built with Fabric Loom.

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

- Java 25, no mappings and no Parchment (Mojang names are the runtime names). Fabric Loom 1.19.7 on Gradle 9.8.2: Loom 1.17
  and 1.18 can't set 26.4 up ("NumberFormatException: For input string: \"3-mojang\"", from its LWJGL 3.4.3-mojang),
  and 1.19 needs Gradle 9.8.
- One jar for 26.4 and 26.4.1 (a hotfix of 2026-12-17). It builds on 26.4.1 with Fabric API 0.170.1, Farmer's Delight Refabricated
  3.6.32 and Cloth Config 26.4.173, and asks only for what it was first built and checked with on 26.4: Fabric API 0.169.2,
  3.6.31 and 26.4.162 (the `*_min_version` properties). Built on either, every class and data file came out the same (2026-12-30).
- Fabric Loader 0.20.1, which Fabric API 0.169 for 26.4 asks for. JEI 32.5.0.18 runs in dev runs; AppleSkin stays out, though it has
  a build for both since (3.0.10+mc26.4).
- Block sounds are a key into 26.4's `block_sound_set` registry (`.sound(BlockSoundSets.WOOD)`), and a pancake taken off
  or put back plays `SoundEvents.WOOL`'s break and place sounds, a `BlockSoundCollection` of optional holders.
- `ConfigBooleanCondition`, Fabric's resource condition, tests with a `HolderGetter.Provider` from Fabric API 0.169.
- `rusticdelight:ice_ingredients` differs from the other lines on purpose (2026-12-30, the developer's choice): 26.4's Ice Ball,
  Ice Crystal and Brittle Ice are in it beside Ice, Packed Ice and Blue Ice, and the Snowball is out. The other lines, which
  don't have those three, keep the Snowball. Two scenarios and the changelog's Iced Coffee line follow it.
- Mod Menu's icon is the square `assets/rusticdelight/icon.png` (#76), not the 121x50 `logo.png`, which Mod Menu refuses.
- Datagen: `runDatagen`. Output: `src/main/generated/resources`, never hand-edited. Pinned to this mod with `modId = mod_id`.
- No game tests yet, four scenarios (`scenarios`). Writing the first one for whatever is ported next is the highest-value test available (`verification.md`).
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
- GitHub Actions: `build.yml`.
- Hand-authored access widener: `src/main/resources/rusticdelight.accesswidener`. A first suspect when a port fails to load.
