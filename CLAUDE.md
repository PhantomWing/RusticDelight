@~/Documents/Projects/Minecraft/MinecraftDeveloperPortal/.claude/profiles/fabric-loom.md

# Rustic Delight - `fabric/1.21.7`

**This file describes the `fabric/1.21.7` line**: Minecraft 1.21.7, on the 1.21.8 rung (the jar covers 1.21.7 and 1.21.8), Fabric.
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

- Compiles against 1.21.7, which the 1.21.8 rung also covers, so `fabric/1.21.8` is the same rung. Which of the two stays a line is undecided.
- Java 21, Mojang mappings with Parchment.
- Datagen: `runDatagen`. Output: `src/main/generated/resources`, never hand-edited. Pinned to this mod with `modId`.
- No game tests yet, six scenarios (`scenarios`). Writing the first one for whatever is ported next is the highest-value test available (`verification.md`).
- At 1.8.0 since 2026-12-29, straight from 1.5, ported down from `fabric/1.21.11`. What differs from it is Farmer's Delight
  Refabricated 3.3.3, from before its 3.6 renames:
  - Milk is `c:foods/milk` (`CommonTags.FOODS_MILK`): its Milk Bottle isn't in `c:drinks/milk`, so a recipe taking that refuses it.
  - The shared models are `pie`, `pie_slice1` and `crop_cross`, not `template_…`; the tooltips `farmersdelight.tooltip.<item>`.
  - It has no `platter` texture, `PlaceableItem`, or `pies`, `sweets` and block `feasts` tags. The platter is this mod's own copy.
  - The soups give Comfort, as its own do.
  - A recipe replacing one of its own is saved with `build(output)`, which puts it under `cooking/`. `save(output)` makes a second
    recipe beside it: Fried Rice had two that way.
  - No Fabric API for this version sends a mod's own kind of recipe to clients, so a recipe viewer may not list the
    `coffee_crafting` ones.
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
