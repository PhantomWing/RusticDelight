# 1.8.1

### Fixes
- Fixed cotton, bell peppers and coffee popping off dry farmland


# 1.8.0
### Additions
- Added Frozen Pancakes
- Added Iced Coffee, made from Coffee or Roasted Coffee Beans with a Snowball or Ice, drunk twice as fast as other coffees and lasting 3 minutes
- Added Frozen Cheesecake and Slice of Frozen Cheesecake
- Added Frozen Cookie
- Added 3D models for the new items (requires Brewin' and Chewin' coaster)
- Updated tags for better compatibility with vanilla and other mods
  - Added Rustic Delight's foods to the `c:foods` tag
  - Added Rustic Delight's coffees and Syrup to the `c:drinks` tag
  - Added Golden Coffee Beans to the `c:foods/golden` tag
  - Added the `rusticdelight:ice_ingredients` tag
  - Added cheesecake slices to the `c:foods/pie` tag, and cheesecakes and pancake stacks to `c:foods/edible_when_placed`
  - Added cheesecakes to Farmer's Delight's `pies` tags, and Rice Roll Royale and the Bell Pepper Medleys to its `feasts` tags
  - Added coffees to Farmer's Delight's `drinks` tag, and cookies, cheesecake slices, Sweet Salad and Fruit Beignet to its `sweets` tag
  - Added Giant Bell Peppers, cheesecakes, pancake stacks and seed bags to Farmer's Delight's `mineable/knife` tag, and took the seed bags out of its `straw_blocks` tag
  - Added Giant Bell Peppers to the `minecraft:sword_efficient` and `minecraft:enderman_holdable` tags
  - Added Rice Roll Royale and the Bell Pepper Medleys to the `minecraft:mineable/axe` tag
  - Added names for the item tags that had none, shown in recipe viewers

### Changes
- Drinking coffee now counts as rest, so it keeps Phantoms away (turn off with the `coffee_keeps_phantoms_away` config option)
- Giant Bell Peppers now drop Bell Pepper Slices the way Melons drop Melon Slices, with more from Fortune
- Calamari Slices are now eaten faster, like Farmer's Delight's fish slices
- Cutting Calamari no longer gives Bone Meal
- Baked Potato Slices, roasted bell peppers, pancakes and pancake stacks can now be composted
- Coffee Beans now compost as often as Cocoa Beans
- Updated Russian translations (thank you mpustovoi!)
- Updated Japanese translations (thank you HayaKoh!)

### Fixes
- Fixed Giant Bell Peppers not dropping themselves when mined with Silk Touch
- Fixed taking the last pancake from a placed stack not giving back the bowl
- Fixed spectators being able to add pancakes to a placed stack
- Fixed crafting a coffee from another coffee giving back an extra Glass Bottle


# 1.7.1
### Additions
- Added compatibility with Hearth and Harvest: its Syrup Bottle can be used in place of Syrup

### Changes
- Taking a pancake from a placed stack now puts it straight into your inventory
- Updated Japanese translations (thank you HayaKoh!)

### Fixes
- Fixed taking the last pancake from a placed stack giving two pancakes
- Fixed the Fisherman's Cooked Calamari trade having its costs in the wrong order, matching vanilla's cooked fish trades


# 1.7.0
From colorful bell peppers to cozy cups of coffee, Rustic Delight 1.7 is packed with vibrant new bell pepper varieties, comforting recipes, world generation improvements, and plenty of delightful surprises waiting to be discovered.

### Additions
- Added mutated variants of the bell pepper crop
  - **Pale Bell Pepper Seeds**: Yields white, pink and orange bell peppers
  - **Dark Bell Pepper Seeds**: Yields black, blue and purple bell peppers
- Added **Wild Pale Bell Peppers** and **Wild Dark Bell Peppers**, which can be found in jungles (rare)
- Added **Bell Pepper Medley**, a new feast crafted with 1 of each stuffed bell pepper color
- Added **Giant Bell Pepper** block for each color, crafted with Bell Pepper Slice and randomly found in jungles (rare)
  - Configurable with the `bell_pepper_block_patch_chance` config option (set to zero to turn off spawning)
- Added two new types of coffee: **Pumpkin Coffee** and **Cherry Blossom Coffee**
- Added **Fried Fish**: new fried food crafted with any safe fish, Batter and Cooking Oil
- Added **Coffee Cheesecake** and **Slice of Coffee Cheesecake**
- Added **Coffee Pancakes** and **Coffee Pancake**
  - In addition, you can now add additional pancakes onto a default pile of 6, by shift-right-clicking while holding a pancake (to a maximum of 12).
- Added **Calamari Soup**
- Added **Calamari Crate**, a storage block for Calamari
- Rustic Delight's crops now randomly spawn in village farms (turn off with the `generate_village_farm_crops` config option) 
- Rustic Delight's items now randomly generate as loot in chests (turn off with the `generate_random_loot` config option)
- Added advancements to guide new players through the features of Rustic Delight (gated by the various feature toggles)
- Added new feature toggles to the config (so you can disable features, making related items unobtainable)
  - `enable_bell_peppers`
  - `enable_cherry_blossom_foods`
  - `enable_coffee`
  - `enable_cotton`
  - `enable_fried_foods`
  - `enable_pancakes`
  - `enable_potato_slices`
  - `enable_syrup_foods`
- Added 3D models for many of the new items added in this update (requires Brewin' and Chewin' coaster)
- Added Ukrainian translations (thank you hikarosato!)

### Changes
- You no longer need a knife to get a single pancake: Pancakes are now taken from the block by right-clicking, instead of being eaten directly.
- Breaking a pancake block now drops the remaining pancakes as individual pancake items
- Updated Rice Roll Royale texture & models to match Farmer's Delight latest Rice Roll Medley changes
- Rebalanced coffee recipes & effects
- Rebalanced cheesecake recipes
- Improved Cherry Blossom Pancakes model
- Improved various textures, such as Cotton Boll, Wild Bell Peppers, Coffee Beans
- Added particles when eating/taking pancakes from the placed block
- Villagers can now consume Rustic Delight crops, making them compatible for automated villager farms


# 1.6.1
### Additions
- Added compatibility with Thirst Was Taken

### Fixes
- Fix bell peppers dropping only 1 slice when cut, instead of 2


# 1.6.0
### Changes
- Updated for Farmer's Delight 1.3.1 (now required, along with NeoForge 21.1.219+)
- Bell Pepper Soup now grants Nourishment instead of Comfort, matching Farmer's Delight 1.3 (Comfort was retired)
- Pancake blocks, cheesecakes, and Rice Roll Royale now show the italicized "Placeable" tooltip, matching Farmer's Delight feasts and pies
- Cherry Blossom Cheesecake and Syrup Cheesecake slices show a Speed effect tooltip

### Fixes
- Fixed broken Milk Coffee, Chocolate Coffee, Honey Coffee, and Syrup Coffee tooltips
- Fixed Fried Rice, Baked Cod Stew, Beef Stew, Mushroom Rice, and Vegetable Soup recipe overrides not applying correctly
- Fixed broken models for pies, Bell Pepper and Coffee crops
- Fixed missing Milk tag for recipes: Milk-based recipes now use the `c:drinks/milk` tag instead of `c:foods/milk`


# 1.5.4
### Additions
- Added Chilean Spanish translations (thank you vlaster666!)

### Fixes
- Fixed Botany Pots compatibility


# 1.5.3
### Additions
- Updated Korean translations (thank you TAILS!)


# 1.5.2
### Additions
- Added Spanish (Argentina) translations (thank you ex0planet!)
- Added Korean translations (thank you TAILS!)


# 1.5.1
### Additions
- Added Kazakh translations (thank you ninsent!)

### Changes
- Add biome tags to control spawning of Wild Bell Peppers, Wild Cotton and Wild Coffee
  - Wild Cotton now also spawns in biomes tagged with #c:is_forest (in addition to #minecraft:is_forest)
  - Wild Bell Peppers & Wild Coffee now also spawn in biomes tagged with #c:is_jungle (in addition to #minecraft:is_jungle)
- Add missing translation keys for item tags, potted plants & crops

### Fixes
- Fix crop models for Bell Peppers and Coffee floating above the ground
  - They now use Farmer's Delight's `crop_cross` model
- Fix incorrect Russian translations (thank you mpustovoi!)


# 1.5.0
### Additions
- Added slices for Bell Peppers
  - Red Bell Pepper Slice
  - Green Bell Pepper Slice
  - Yellow Bell Pepper Slice
- Added slices for Roasted Bell Peppers
  - Roasted Red Bell Pepper Slice
  - Roasted Green Bell Pepper Slice
  - Roasted Yellow Bell Pepper Slice
- Added compatibility with Brewin' and Chewin'
  - Added Coaster models for most of Rustic Delight's items, allowing you to place them in your world!
  - Added Coaster models for the following Farmer's Delight items:
    - Wheat Dough
    - Dumplings
    - Cabbage Rolls
  - Use bell peppers as a crafting ingredient for Pizza
  - Use Cheese as a crafting ingredient for Stuffed Bell Pepper
- Added new tags: `spring_roll_ingredients` and `stuffed_bell_pepper_ingredients`

### Changes
- Bell Pepper can now be used to cook: Spring Rolls, Cabbage Rolls
- Overridden some Farmer's Delight recipes to allow Potato Slices: Baked Cod Stew, Beef Stew, Vegetable Soup, Mushroom Rice
- Added Potato Slices to the `crops/potato` tag, for better compatibility with other mods
- Simplified Bell Pepper Pasta recipe to allow any combination of bell peppers
- Bell Pepper Roll now requires a Bell Pepper Slice, instead of a whole Bell Pepper
- Bell Pepper now restores 2 hunger points instead of 1
- Improved various textures

### Fixes
- Fixed cutting recipe for Baked Potato (yielded Potato Slices instead of Baked Potato Slices)
- Improved Russian translations (thank you JedaiGames!)


# 1.4.2
### Additions
- Added Russian translations (thank you MaxKuz67)

# 1.4.1
### Additions
- Added cutting board recipe for Syrup Cheesecake

### Changes
- Syrup Cookie, Roasted Coffee Beans are now compostable
- Updated Chinese translations (thank you Junnaturefox!)

### Fixes
- Syrup now requires a Glass Bottle as a container, instead of a Bowl
- Rice Roll Royale now drops a bowl when empty (instead of a copy of itself, resulting in infinite sushi)

# 1.4.0
### Additions
- Overhauled the pancake feature:
  - Added ability to take a single pancake from a pancakes block, with a knife
  - Added Cooking Pot recipes for all pancakes
  - Added new pancake variants: Pancakes (the classic variant), Pumpkin Pancakes
  - Added Pancake, Honey Pancake, Chocolate Pancake, Vegetable Pancake, Cherry Blossom Pancake, Pumpkin Pancake
  - Rebalanced pancake recipes and gained effects
  - Updated all pancake models
- Added a new cooking ingredient: Syrup! Required for some new items:
  - Pancakes and Pumpkin Pancakes require Syrup to craft
  - Syrup Cheesecake
  - Syrup Cookie
  - Sweet Salad
- Added more Coffee-related foods:
  - Syrup Coffee
  - Coffee Cookie
- Added new Feast: Rice Roll Royale (requires one of each Rustic Delight rice roll item)
  - Added Green Bell Pepper Roll, Yellow Bell Pepper Roll, Red Bell Pepper Roll
- Added more fried foods
  - Fried Dough
  - Fried Dumplings

### Changes
- Wild Cotton now spawns more often, by default
- Cotton Boll can now be used as fuel
- Cooking Oil can now also be obtained with Pumpkin Seeds (in addition to Sunflower and Canola Seeds, if the proper mods are installed)
- Bell Pepper Soup is now crafted with 3 bell peppers instead of 4
- Updated item & block tags for better compatibility with other mods
- Rebalanced coffee effects
- Improved textures for most blocks and items 

# 1.3.2
### Fixes
- Implement conditional loading for Botany Pots and Farmer's Respite recipes, to prevent parsing errors

# 1.3.1
### Additions
- Added Bag of Roasted Coffee Beans
- Added German translations
- Added Japanese translations (thank you EndilCrafter!)
- Added Taiwanese Mandarin translations (thank you Lobster0228!)
- Added Cherry Blossom Cookie to the `c/foods/cookie` tag

### Changes
- Golden Coffee Beans can now also be crafted with Roasted Coffee Beans
- Roasted Coffee Beans can now be crafted into Brown Dye
- Made the following items compostable
  - Cherry Blossom Cookie
  - Cherry Blossom Cheesecake
  - Slice of Cherry Blossom Cheesecake
- Updated textures for Coffee Beans, Roasted Coffee Beans, Bag of Coffee Beans


# 1.3.0
### Additions
- Added new Coffee feature. Obtain Coffee Beans by finding Wild Coffee in the jungle or trading with villagers.
  New items include:
  - Wild Coffee, a plant found in the jungle that drops Coffee Beans
  - Coffee Beans, used to grow coffee crops
  - Roasted Coffee Beans, used to brew coffee
  - Golden Coffee Beans, used to brew a Potion of Haste
  - Bag of Coffee Beans
  - Coffee-Braised Beef
- Added drinkable Coffee items. Drink them to gain Speed and Haste for a short while. 
  Some coffee variants have additional effects! New items include:
  - Coffee
  - Milk Coffee
  - Chocolate Coffee
  - Honey Coffee
  - Dark Coffee
- Added Haste potions, including long and strong variants. Brew them with Golden Coffee Beans.
  - Potion of Haste
  - Splash Potion of Haste
  - Lingering Potion of Haste
  - Arrow of Haste
- Added new configuration options
  - Wild Coffee chance, used to configure Wild Coffee spawning. Set to zero to disable the Coffee feature entirely (including trades).
  - Enable villager trades
  - Enable wandering trader trades
  - Enable potions (currently enables brewing a Potion of Haste)
- Added alternative recipes for some Farmer's Delight items
  - Fried Egg can now be obtained by putting an Egg and Cooking Oil in a Cooking Pot
  - Fried Rice can now also be cooked by using Cooking Oil instead of an Egg

### Changes
- Improved tooltips to include status effects
- Wild Cotton and Wild Bell Peppers can now be obtained using Shears
- Batter and Bell Pepper Soup now use the eating sound when consumed, to be more consistent with other soup-like items
- Tweaked Raw Calamari food values
- Cherry Blossom Cheesecake can now be cut into slices using the Cutting Board

### Fixes
- Fixed pancake blocks not dropping a bowl when the last serving was eaten
- Fixed compatibility with Serene Seasons


# 1.2.1
### Changes
- Recipes using Cooking Oil now use the `cooking_oil` tag instead of the item

### Fixes
- Fixed server crashing when loading Rustic Delight (sorry!)


# 1.2.0

### Additions
- Added Cherry Blossom food items
  - Cherry Blossom Pancakes
  - Cherry Blossom Cheesecake
  - Slice of Cherry Blossom Cheesecake
  - Cherry Blossom Cookie
  - Cherry Blossom Roll
- Added more mod integration for Villagers
  - Villagers can now plant Cotton and Bell Peppers
  - Added Red Bell Pepper trade to Farmer villager (level 1)
  - Added Bell Pepper Seeds trade to Wandering Trader
- Added mod configuration options
  - Added configuration option `squids_drop_calamari` to disable squids droppping Calamari and remove calamari villager trades
  - Added configuration option `wild_cotton_chance` to configure chance of Cotton generating in the world. 
    Set this to zero if you want to remove obtaining Cotton entirely (including villager trades).
  - Added configuration option `wild_bell_peppers_chance` to configure chance of Bell Peppers generating in the world.
   Set this to zero if you want to remove obtaining Bell Peppers entirely (including villager trades).
- Added new tags
  - Added `cherry_blossom_ingredients` tag for Cherry Blossom-based food items
  - Added `cooking_oil` tag for better compatability with other mods adding oil
  - Added `calamari_roll_ingredients` tag for better compatability with other mods adding calamari
- Added language support for Simplified Chinese (Thank you Junnaturefox for providing the translations!)
- Added language support for Vietnamese (Thank you GodOfLac for providing the translations!)

### Changes
- Added `bell_pepper_seeds_bag` to the `farmersdelight:straw_blocks` tag
- Changed maximum stack size for pancakes and plated dishes from 64 to 16
- Rebalanced Wandering Trader trades
- Rebalanced wild crop spawn rates
- Pancake blocks now output an analog signal depending on the amount of pancakes left

### Fixes
- Fixed pancake blocks being allowed to be placed anywhere: They can now only be placed on solid blocks.

# 1.1.0

### Additions
- Added a new Bell Pepper crop, with associated blocks and items
- Added edible Pancake blocks
- Added numerous food recipes

### Changes
- Rebalanced Potato Slices
- Improved item tags


# 1.0.0

### Additions
- Added Wild Cotton, Cotton Boll, Cotton Seeds, Cotton Boll Crate, Bag of Cotton Seeds
- Added Potato Slices, Baked Potato Slices
- Added Calamari, Cooked Calamari, Calamari Slice, Cooked Calamari Slice, Calamari Roll
- Added Cooking Oil