package com.phantomwing.rusticdelight.datagen;

import com.phantomwing.rusticdelight.item.ModItems;
import com.phantomwing.rusticdelight.tags.CommonTags;
import com.phantomwing.rusticdelight.tags.CompatibilityTags;
import com.phantomwing.rusticdelight.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.tag.ConventionalTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagProvider.ItemTagProvider {
    private static final Item[] CHEESECAKES = {
            ModItems.SYRUP_CHEESECAKE, ModItems.CHERRY_BLOSSOM_CHEESECAKE, ModItems.COFFEE_CHEESECAKE, ModItems.FROZEN_CHEESECAKE
    };
    private static final Item[] CHEESECAKE_SLICES = {
            ModItems.SYRUP_CHEESECAKE_SLICE, ModItems.CHERRY_BLOSSOM_CHEESECAKE_SLICE, ModItems.COFFEE_CHEESECAKE_SLICE,
            ModItems.FROZEN_CHEESECAKE_SLICE
    };

    public ModItemTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        addMinecraftTags();
        addCommonTags();
        addCompatibilityTags();
        addModTags();
    }

    private void addModTags() {
        // Mirrors the block tag of the same name.
        getOrCreateTagBuilder(ModTags.Items.PANCAKES).add(
                ModItems.PANCAKES,
                ModItems.HONEY_PANCAKES,
                ModItems.CHOCOLATE_PANCAKES,
                ModItems.CHERRY_BLOSSOM_PANCAKES,
                ModItems.VEGETABLE_PANCAKES,
                ModItems.PUMPKIN_PANCAKES,
                ModItems.COFFEE_PANCAKES,
                ModItems.FROZEN_PANCAKES
        );

        // Cooking oil
        getOrCreateTagBuilder(ModTags.Items.COOKING_OIL_INGREDIENTS)
                .add(ModItems.COTTON_SEEDS, Items.PUMPKIN_SEEDS)
                .addOptionalTag(CommonTags.SEEDS_CANOLA.location())
                .addOptionalTag(CommonTags.SEEDS_SUNFLOWER.location());
        addOptionalElement(ModTags.Items.COOKING_OIL_INGREDIENTS, compatItem(CompatibilityTags.FRYCOOKS_DELIGHT, "canola_seeds"));

        getOrCreateTagBuilder(ModTags.Items.COOKING_OIL)
                .add(ModItems.COOKING_OIL);
        addOptionalElement(ModTags.Items.COOKING_OIL, compatItem(CompatibilityTags.FRYCOOKS_DELIGHT, "canola_oil"));

        // Cherry blossom foods
        getOrCreateTagBuilder(ModTags.Items.CHERRY_BLOSSOM_INGREDIENTS).add(
                Items.PINK_PETALS,
                Items.CHERRY_LEAVES,
                Items.CHERRY_SAPLING
        );

        // Calamari
        getOrCreateTagBuilder(ModTags.Items.CALAMARI_ROLL_INGREDIENTS)
                .add(ModItems.CALAMARI_SLICE);
        addOptionalElement(ModTags.Items.CALAMARI_ROLL_INGREDIENTS, compatItem(CompatibilityTags.MINERS_DELIGHT, "tentacles"));

        // Coffee
        getOrCreateTagBuilder(ModTags.Items.COFFEE_INGREDIENTS)
                .add(ModItems.ROASTED_COFFEE_BEANS);
        addOptionalElement(ModTags.Items.COFFEE_INGREDIENTS, compatItem(CompatibilityTags.FARMERS_RESPITE, "coffee_beans"));

        getOrCreateTagBuilder(ModTags.Items.ICE_INGREDIENTS)
                .add(Items.SNOWBALL, Items.ICE, Items.PACKED_ICE, Items.BLUE_ICE);

        getOrCreateTagBuilder(ModTags.Items.COFFEE_FOOD_INGREDIENTS)
                .add(ModItems.COFFEE, ModItems.DARK_COFFEE);
        addOptionalElement(ModTags.Items.COFFEE_FOOD_INGREDIENTS, compatItem(CompatibilityTags.FARMERS_RESPITE, "coffee"));
        // Syrup
        getOrCreateTagBuilder(ModTags.Items.SYRUP_INGREDIENTS).add(
                Items.APPLE
        ).addOptionalTag(ConventionalItemTags.BEETROOT_CROPS.location());

        getOrCreateTagBuilder(ModTags.Items.SYRUP).add(
                ModItems.SYRUP
        );
        // Hearth and Harvest's syrup bottle works anywhere our syrup does.
        addOptionalElement(ModTags.Items.SYRUP, compatItem(CompatibilityTags.HEARTH_AND_HARVEST, "syrup_bottle"));

        getOrCreateTagBuilder(ModTags.Items.SWEET_LIQUIDS).add(
                Items.HONEY_BOTTLE
        ).addTag(ModTags.Items.SYRUP);

        // Eggs
        getOrCreateTagBuilder(ModTags.Items.RAW_AND_COOKED_EGGS)
            .addOptionalTag(CommonTags.EGGS.location())
            .addOptionalTag(CommonTags.FOODS_COOKED_EGG.location());

        // Spring rolls
        getOrCreateTagBuilder(ModTags.Items.SPRING_ROLL_INGREDIENTS)
            .addOptionalTag(CommonTags.FOODS_SAFE_RAW_FISH.location())
            .addOptionalTag(CommonTags.FOODS_RAW_PORK.location())
            .addOptionalTag(CommonTags.FOODS_RAW_CHICKEN.location())
            .addOptionalTag(CommonTags.FOODS_RAW_BEEF.location())
            .addOptionalTag(CommonTags.FOODS_RAW_MUTTON.location())
            .addTag(CommonTags.FOODS_CARROT)
            .addTag(CommonTags.FOODS_POTATO)
            .addTag(CommonTags.FOODS_BEETROOT)
            .addTag(CommonTags.FOODS_BELL_PEPPER)
            .addOptionalTag(CommonTags.EGGS.location())
            .addOptionalTag(CommonTags.MUSHROOMS.location());

        // Stuffed bell peppers
        getOrCreateTagBuilder(ModTags.Items.STUFFED_BELL_PEPPER_INGREDIENTS)
            .addOptionalTag(CommonTags.FOODS_SAFE_RAW_FISH.location())
            .addOptionalTag(CommonTags.FOODS_RAW_PORK.location())
            .addOptionalTag(CommonTags.FOODS_RAW_CHICKEN.location())
            .addOptionalTag(CommonTags.FOODS_RAW_BEEF.location())
            .addOptionalTag(CommonTags.FOODS_RAW_MUTTON.location())
            .addTag(CommonTags.FOODS_CARROT)
            .addTag(CommonTags.FOODS_POTATO)
            .addTag(CommonTags.FOODS_BEETROOT)
            .addOptionalTag(CommonTags.FOODS_TOMATO.location())
            .addOptionalTag(CommonTags.FOODS_CABBAGE.location())
            .addOptionalTag(CommonTags.FOODS_ONION.location())
            .addOptionalTag(CommonTags.EGGS.location())
            .addOptionalTag(CommonTags.MUSHROOMS.location())
            .addOptionalTag(CompatibilityTags.BREWIN_AND_CHEWIN_CHEESE_WEDGE.location());

        // Fried rice
        getOrCreateTagBuilder(ModTags.Items.FRIED_RICE_INGREDIENTS)
            .addOptionalTag(CommonTags.EGGS.location())
            .addTag(ModTags.Items.COOKING_OIL);

        // Mushroom rice
        getOrCreateTagBuilder(ModTags.Items.MUSHROOM_RICE_INGREDIENTS)
            .addTag(CommonTags.FOODS_CARROT)
            .addTag(CommonTags.FOODS_POTATO);
    }

    private void addMinecraftTags() {
        // Villagers
        getOrCreateTagBuilder(ItemTags.VILLAGER_PLANTABLE_SEEDS).add(
            ModItems.COTTON_SEEDS,
            ModItems.BELL_PEPPER_SEEDS,
            ModItems.PALE_BELL_PEPPER_SEEDS,
            ModItems.DARK_BELL_PEPPER_SEEDS,
            ModItems.COFFEE_BEANS
        );
        getOrCreateTagBuilder(ItemTags.VILLAGER_PICKS_UP).add(
                ModItems.BELL_PEPPER_GREEN,
                ModItems.BELL_PEPPER_YELLOW,
                ModItems.BELL_PEPPER_RED,
                ModItems.BELL_PEPPER_ORANGE,
                ModItems.BELL_PEPPER_WHITE,
                ModItems.BELL_PEPPER_PINK,
                ModItems.BELL_PEPPER_BLUE,
                ModItems.BELL_PEPPER_PURPLE,
                ModItems.BELL_PEPPER_BLACK,
                ModItems.COTTON_BOLL,
                ModItems.BELL_PEPPER_SEEDS,
                ModItems.PALE_BELL_PEPPER_SEEDS,
                ModItems.DARK_BELL_PEPPER_SEEDS,
                ModItems.COTTON_SEEDS,
                ModItems.COFFEE_BEANS
        );

        this.getOrCreateTagBuilder(ItemTags.SMALL_FLOWERS).add(
            ModItems.WILD_COTTON,
            ModItems.WILD_BELL_PEPPERS,
            ModItems.WILD_PALE_BELL_PEPPERS,
            ModItems.WILD_DARK_BELL_PEPPERS,
            ModItems.WILD_COFFEE
        );

        // Animal food
        getOrCreateTagBuilder(ItemTags.CHICKEN_FOOD).add(
            ModItems.COTTON_SEEDS,
            ModItems.BELL_PEPPER_SEEDS,
            ModItems.PALE_BELL_PEPPER_SEEDS,
            ModItems.DARK_BELL_PEPPER_SEEDS
        );
        getOrCreateTagBuilder(ItemTags.PARROT_FOOD).add(
            ModItems.COTTON_SEEDS,
            ModItems.BELL_PEPPER_SEEDS,
            ModItems.PALE_BELL_PEPPER_SEEDS,
            ModItems.DARK_BELL_PEPPER_SEEDS
        );
        getOrCreateTagBuilder(ItemTags.CAT_FOOD).add(
            ModItems.CALAMARI
        );
        getOrCreateTagBuilder(ItemTags.OCELOT_FOOD).add(
            ModItems.CALAMARI
        );
        getOrCreateTagBuilder(ItemTags.PIG_FOOD).addTag(
            CommonTags.CROPS_BELL_PEPPER
        );

        // Fish
        getOrCreateTagBuilder(ItemTags.FISHES).add(
            ModItems.CALAMARI,
            ModItems.COOKED_CALAMARI
        );

        // Piglins
        getOrCreateTagBuilder(ItemTags.PIGLIN_LOVED).add(
            ModItems.GOLDEN_COFFEE_BEANS
        );
    }

    private void addCommonTags() {
        addStorageBlockTags();
        addSeedTags();
        addCropTags();
        addFoodTags();
    }

    private void addCompatibilityTags() {
        // Create
        getOrCreateTagBuilder(CompatibilityTags.CREATE_UPRIGHT_ON_BELT).add(
            ModItems.COOKING_OIL,
            ModItems.SYRUP,
            ModItems.COFFEE,
            ModItems.MILK_COFFEE,
            ModItems.CHOCOLATE_COFFEE,
            ModItems.HONEY_COFFEE,
            ModItems.SYRUP_COFFEE,
            ModItems.DARK_COFFEE,
            ModItems.PUMPKIN_COFFEE,
            ModItems.CHERRY_BLOSSOM_COFFEE,
            ModItems.ICED_COFFEE,
            ModItems.CHERRY_BLOSSOM_CHEESECAKE,
            ModItems.SYRUP_CHEESECAKE,
            ModItems.COFFEE_CHEESECAKE,
            ModItems.FROZEN_CHEESECAKE
        );

        // Farmer's Delight
        getOrCreateTagBuilder(vectorwing.farmersdelight.common.tag.ModTags.CABBAGE_ROLL_INGREDIENTS)
            .add(ModItems.POTATO_SLICES)
            .addTag(CommonTags.FOODS_BELL_PEPPER);
        getOrCreateTagBuilder(vectorwing.farmersdelight.common.tag.ModTags.WILD_CROPS_ITEM)
            .add(ModItems.WILD_COTTON)
            .add(ModItems.WILD_BELL_PEPPERS)
            .add(ModItems.WILD_PALE_BELL_PEPPERS)
            .add(ModItems.WILD_DARK_BELL_PEPPERS)
            .add(ModItems.WILD_COFFEE);
        getOrCreateTagBuilder(vectorwing.farmersdelight.common.tag.ModTags.FEASTS).add(
                ModItems.RICE_ROLL_ROYALE,
                ModItems.BELL_PEPPER_MEDLEY,
                ModItems.PALE_BELL_PEPPER_MEDLEY,
                ModItems.DARK_BELL_PEPPER_MEDLEY
        );
        getOrCreateTagBuilder(vectorwing.farmersdelight.common.tag.ModTags.DRINKS).add(
                ModItems.COFFEE,
                ModItems.DARK_COFFEE,
                ModItems.MILK_COFFEE,
                ModItems.CHOCOLATE_COFFEE,
                ModItems.HONEY_COFFEE,
                ModItems.SYRUP_COFFEE,
                ModItems.PUMPKIN_COFFEE,
                ModItems.CHERRY_BLOSSOM_COFFEE,
                ModItems.ICED_COFFEE
        );

        // Serene Seasons
        getOrCreateTagBuilder(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS).add(
            ModItems.COTTON_SEEDS
        );
        getOrCreateTagBuilder(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS).add(
            ModItems.COTTON_SEEDS,
            ModItems.BELL_PEPPER_SEEDS,
            ModItems.PALE_BELL_PEPPER_SEEDS,
            ModItems.DARK_BELL_PEPPER_SEEDS,
            ModItems.COFFEE_BEANS
        );
        getOrCreateTagBuilder(CompatibilityTags.SERENE_SEASONS_AUTUMN_CROPS).add(
                ModItems.BELL_PEPPER_SEEDS,
            ModItems.PALE_BELL_PEPPER_SEEDS,
            ModItems.DARK_BELL_PEPPER_SEEDS,
                ModItems.COFFEE_BEANS
        );

        // Miner's Delight
        getOrCreateTagBuilder(CompatibilityTags.MINERS_DELIGHT_TENTACLES).add(
                ModItems.CALAMARI,
                ModItems.CALAMARI_SLICE,
                ModItems.COOKED_CALAMARI,
                ModItems.COOKED_CALAMARI_SLICE
        );

        // Frycook's Delight
        getOrCreateTagBuilder(CompatibilityTags.FISH_SLICES).add(
                ModItems.CALAMARI_SLICE
        );
        getOrCreateTagBuilder(CompatibilityTags.HAS_FISH_SLICE).add(
                ModItems.CALAMARI
        );

        // Brewin' and Chewin
        getOrCreateTagBuilder(CompatibilityTags.BREWIN_AND_CHEWIN_PIZZA_TOPPING).addTag(CommonTags.FOODS_BELL_PEPPER);
    }

    private void addStorageBlockTags() {
        // Storage blocks
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_COTTON_SEEDS).add(
                ModItems.COTTON_SEEDS_BAG
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_COTTON).add(
                ModItems.COTTON_BOLL_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_SEEDS).add(
                ModItems.BELL_PEPPER_SEEDS_BAG
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_GREEN).add(
                ModItems.BELL_PEPPER_GREEN_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_YELLOW).add(
                ModItems.BELL_PEPPER_YELLOW_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_RED).add(
                ModItems.BELL_PEPPER_RED_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_PALE_BELL_PEPPER_SEEDS).add(
                ModItems.PALE_BELL_PEPPER_SEEDS_BAG
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_DARK_BELL_PEPPER_SEEDS).add(
                ModItems.DARK_BELL_PEPPER_SEEDS_BAG
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_ORANGE).add(
                ModItems.BELL_PEPPER_ORANGE_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_WHITE).add(
                ModItems.BELL_PEPPER_WHITE_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_PINK).add(
                ModItems.BELL_PEPPER_PINK_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_BLUE).add(
                ModItems.BELL_PEPPER_BLUE_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_PURPLE).add(
                ModItems.BELL_PEPPER_PURPLE_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_BLACK).add(
                ModItems.BELL_PEPPER_BLACK_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_CALAMARI).add(
                ModItems.CALAMARI_CRATE
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_COFFEE_BEANS).add(
                ModItems.COFFEE_BEANS_BAG
        );
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_ROASTED_COFFEE_BEANS).add(
                ModItems.ROASTED_COFFEE_BEANS_BAG
        );

        // Duplicate tags
        getOrCreateTagBuilder(CommonTags.STORAGE_BLOCKS_ITEM_COFFEE).add(
                ModItems.COFFEE_BEANS_BAG
        );

        // Main storage block tag
        getOrCreateTagBuilder(ConventionalItemTags.STORAGE_BLOCKS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_COTTON_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_COTTON)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_GREEN)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_YELLOW)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_RED)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_PALE_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_DARK_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_ORANGE)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_WHITE)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_PINK)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_BLUE)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_PURPLE)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_BELL_PEPPER_BLACK)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_CALAMARI)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_COFFEE_BEANS)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_COFFEE)
                .addTag(CommonTags.STORAGE_BLOCKS_ITEM_ROASTED_COFFEE_BEANS);
    }

    private void addSeedTags() {
        getOrCreateTagBuilder(CommonTags.SEEDS_COTTON).add(
                ModItems.COTTON_SEEDS
        );
        getOrCreateTagBuilder(CommonTags.SEEDS_BELL_PEPPER).add(
                ModItems.BELL_PEPPER_SEEDS,
                ModItems.PALE_BELL_PEPPER_SEEDS,
                ModItems.DARK_BELL_PEPPER_SEEDS
        );
        getOrCreateTagBuilder(CommonTags.SEEDS_COFFEE_BEANS).add(
                ModItems.COFFEE_BEANS
        );
        getOrCreateTagBuilder(CommonTags.SEEDS_COFFEE).add(
                ModItems.COFFEE_BEANS
        );

        // Main seeds tag
        getOrCreateTagBuilder(ConventionalTags.SEEDS)
                .addTag(CommonTags.SEEDS_COTTON)
                .addTag(CommonTags.SEEDS_BELL_PEPPER)
                .addTag(CommonTags.SEEDS_COFFEE_BEANS)
                .addTag(CommonTags.SEEDS_COFFEE);
    }

    private void addCropTags() {
        // Crops
        getOrCreateTagBuilder(CommonTags.CROPS_COTTON).add(
                ModItems.COTTON_BOLL
        );
        getOrCreateTagBuilder(CommonTags.CROPS_BELL_PEPPER).add(
                ModItems.BELL_PEPPER_GREEN,
                ModItems.BELL_PEPPER_YELLOW,
                ModItems.BELL_PEPPER_RED,
                ModItems.BELL_PEPPER_ORANGE,
                ModItems.BELL_PEPPER_WHITE,
                ModItems.BELL_PEPPER_PINK,
                ModItems.BELL_PEPPER_BLUE,
                ModItems.BELL_PEPPER_PURPLE,
                ModItems.BELL_PEPPER_BLACK
        );

        // Coffee
        getOrCreateTagBuilder(CommonTags.CROPS_COFFEE_BEANS).add(
                ModItems.COFFEE_BEANS
        );
        getOrCreateTagBuilder(CommonTags.CROPS_COFFEE).add(
                ModItems.COFFEE_BEANS
        );

        // Potato
        getOrCreateTagBuilder(CommonTags.CROPS_POTATO).add(
                Items.POTATO,
                ModItems.POTATO_SLICES
        );

        // Main crops tag
        getOrCreateTagBuilder(ConventionalItemTags.CROPS)
                .addTag(CommonTags.CROPS_COTTON)
                .addTag(CommonTags.CROPS_BELL_PEPPER)
                .addTag(CommonTags.CROPS_COFFEE_BEANS)
                .addTag(CommonTags.CROPS_COFFEE);
    }

    private void addFoodTags() {
        // Fruits
        getOrCreateTagBuilder(ModTags.Items.FRUITS_AND_BERRIES)
            .addOptionalTag(ConventionalItemTags.FRUIT_FOODS.location())
            .addOptionalTag(ConventionalItemTags.BERRY_FOODS.location());

        // Veggies
        getOrCreateTagBuilder(CommonTags.FOODS_BELL_PEPPER).addTag(
                CommonTags.CROPS_BELL_PEPPER
        ).add(
                ModItems.BELL_PEPPER_SLICE_GREEN,
                ModItems.BELL_PEPPER_SLICE_YELLOW,
                ModItems.BELL_PEPPER_SLICE_RED,
                ModItems.BELL_PEPPER_SLICE_ORANGE,
                ModItems.BELL_PEPPER_SLICE_WHITE,
                ModItems.BELL_PEPPER_SLICE_PINK,
                ModItems.BELL_PEPPER_SLICE_BLUE,
                ModItems.BELL_PEPPER_SLICE_PURPLE,
                ModItems.BELL_PEPPER_SLICE_BLACK
        );

        getOrCreateTagBuilder(CommonTags.FOODS_POTATO).addTag(
            CommonTags.CROPS_POTATO
        );

        getOrCreateTagBuilder(CommonTags.FOODS_CARROT).add(
            Items.CARROT
        );

        getOrCreateTagBuilder(CommonTags.FOODS_BEETROOT).add(
            Items.BEETROOT
        );

        getOrCreateTagBuilder(ConventionalItemTags.VEGETABLE_FOODS)
            .add(ModItems.POTATO_SLICES)
            .addTag(CommonTags.FOODS_BELL_PEPPER);

        // Fish
        getOrCreateTagBuilder(CommonTags.FOODS_RAW_CALAMARI)
                .add(
                        ModItems.CALAMARI,
                        ModItems.CALAMARI_SLICE
                );
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.CULTURAL_DELIGHTS, "squid"));
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.CULTURAL_DELIGHTS, "glow_squid"));
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.CULTURAL_DELIGHTS, "raw_calamari"));
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.MINERS_DELIGHT, "squid"));
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.MINERS_DELIGHT, "glow_squid"));
        addOptionalElement(CommonTags.FOODS_RAW_CALAMARI, compatItem(CompatibilityTags.MINERS_DELIGHT, "tentacles"));
        getOrCreateTagBuilder(CommonTags.FOODS_RAW_SQUID).add(
                ModItems.CALAMARI,
                ModItems.CALAMARI_SLICE
        );

        getOrCreateTagBuilder(CommonTags.FOODS_COOKED_CALAMARI).add(
                ModItems.COOKED_CALAMARI,
                ModItems.COOKED_CALAMARI_SLICE
        );
        getOrCreateTagBuilder(CommonTags.FOODS_COOKED_SQUID).add(
                ModItems.COOKED_CALAMARI,
                ModItems.COOKED_CALAMARI_SLICE
        );

        getOrCreateTagBuilder(ConventionalItemTags.RAW_FISH_FOODS).addTag(
                CommonTags.FOODS_RAW_CALAMARI
        );
        getOrCreateTagBuilder(ConventionalItemTags.COOKED_FISH_FOODS).addTag(
                CommonTags.FOODS_COOKED_CALAMARI
        );

        // Soups
        getOrCreateTagBuilder(ConventionalItemTags.SOUP_FOODS)
                .add(ModItems.BELL_PEPPER_SOUP, ModItems.CALAMARI_SOUP);

        // Cookies
        getOrCreateTagBuilder(ConventionalItemTags.COOKIE_FOODS).add(
                ModItems.CHERRY_BLOSSOM_COOKIE,
                ModItems.COFFEE_COOKIE,
                ModItems.SYRUP_COOKIE,
                ModItems.FROZEN_COOKIE
        );

        getOrCreateTagBuilder(ConventionalItemTags.GOLDEN_FOODS).add(
                ModItems.GOLDEN_COFFEE_BEANS
        );

        // As Farmer's Delight lists its pie slices, and its pies and feasts as eaten where they're placed.
        getOrCreateTagBuilder(ConventionalItemTags.PIE_FOODS).add(CHEESECAKE_SLICES);
        getOrCreateTagBuilder(ConventionalItemTags.EDIBLE_WHEN_PLACED_FOODS)
                .add(CHEESECAKES)
                // Farmer's Delight lists its feasts there one by one, not by their tag.
                .add(ModItems.RICE_ROLL_ROYALE, ModItems.BELL_PEPPER_MEDLEY, ModItems.PALE_BELL_PEPPER_MEDLEY, ModItems.DARK_BELL_PEPPER_MEDLEY)
                .addTag(ModTags.Items.PANCAKES);

        // Every other food goes straight into c:foods, which Fabric API fills with the subtags above.
        // Batter and Cooking Oil are ingredients rather than food, edible or not.
        getOrCreateTagBuilder(ConventionalItemTags.FOODS).add(
                ModItems.ROASTED_COFFEE_BEANS,
                ModItems.BAKED_POTATO_SLICES,
                ModItems.ROASTED_BELL_PEPPER_GREEN,
                ModItems.ROASTED_BELL_PEPPER_YELLOW,
                ModItems.ROASTED_BELL_PEPPER_RED,
                ModItems.ROASTED_BELL_PEPPER_ORANGE,
                ModItems.ROASTED_BELL_PEPPER_WHITE,
                ModItems.ROASTED_BELL_PEPPER_PINK,
                ModItems.ROASTED_BELL_PEPPER_BLUE,
                ModItems.ROASTED_BELL_PEPPER_PURPLE,
                ModItems.ROASTED_BELL_PEPPER_BLACK,
                ModItems.ROASTED_BELL_PEPPER_SLICE_GREEN,
                ModItems.ROASTED_BELL_PEPPER_SLICE_YELLOW,
                ModItems.ROASTED_BELL_PEPPER_SLICE_RED,
                ModItems.ROASTED_BELL_PEPPER_SLICE_ORANGE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_WHITE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_PINK,
                ModItems.ROASTED_BELL_PEPPER_SLICE_BLUE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_PURPLE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_BLACK,
                ModItems.BELL_PEPPER_ROLL_GREEN,
                ModItems.BELL_PEPPER_ROLL_YELLOW,
                ModItems.BELL_PEPPER_ROLL_RED,
                ModItems.BELL_PEPPER_ROLL_ORANGE,
                ModItems.BELL_PEPPER_ROLL_WHITE,
                ModItems.BELL_PEPPER_ROLL_PINK,
                ModItems.BELL_PEPPER_ROLL_BLUE,
                ModItems.BELL_PEPPER_ROLL_PURPLE,
                ModItems.BELL_PEPPER_ROLL_BLACK,
                ModItems.STUFFED_BELL_PEPPER_GREEN,
                ModItems.STUFFED_BELL_PEPPER_YELLOW,
                ModItems.STUFFED_BELL_PEPPER_RED,
                ModItems.STUFFED_BELL_PEPPER_ORANGE,
                ModItems.STUFFED_BELL_PEPPER_WHITE,
                ModItems.STUFFED_BELL_PEPPER_PINK,
                ModItems.STUFFED_BELL_PEPPER_BLUE,
                ModItems.STUFFED_BELL_PEPPER_PURPLE,
                ModItems.STUFFED_BELL_PEPPER_BLACK,
                ModItems.BELL_PEPPER_PASTA,
                ModItems.CALAMARI_ROLL,
                ModItems.CHERRY_BLOSSOM_ROLL,
                ModItems.SPRING_ROLLS,
                ModItems.POTATO_SALAD,
                ModItems.SWEET_SALAD,
                ModItems.COFFEE_BRAISED_BEEF,
                ModItems.FRIED_CALAMARI,
                ModItems.FRIED_CHICKEN,
                ModItems.FRIED_DOUGH,
                ModItems.FRIED_DUMPLINGS,
                ModItems.FRIED_FISH,
                ModItems.FRIED_MUSHROOMS,
                ModItems.FRUIT_BEIGNET,
                ModItems.SYRUP_SANDWICH,
                ModItems.PANCAKE,
                ModItems.HONEY_PANCAKE,
                ModItems.CHOCOLATE_PANCAKE,
                ModItems.CHERRY_BLOSSOM_PANCAKE,
                ModItems.VEGETABLE_PANCAKE,
                ModItems.PUMPKIN_PANCAKE,
                ModItems.COFFEE_PANCAKE,
                ModItems.FROZEN_PANCAKE
        );

        getOrCreateTagBuilder(ConventionalItemTags.DRINKS).add(
                ModItems.SYRUP,
                ModItems.COFFEE,
                ModItems.DARK_COFFEE,
                ModItems.MILK_COFFEE,
                ModItems.CHOCOLATE_COFFEE,
                ModItems.HONEY_COFFEE,
                ModItems.SYRUP_COFFEE,
                ModItems.PUMPKIN_COFFEE,
                ModItems.CHERRY_BLOSSOM_COFFEE,
                ModItems.ICED_COFFEE
        );
    }

    private ResourceLocation compatItem(String namespace, String itemName) {
        return ResourceLocation.fromNamespaceAndPath(namespace, itemName);
    }

    private void addOptionalElement(TagKey<Item> tagKey, ResourceLocation id) {
        getOrCreateTagBuilder(tagKey).addOptional(id);
    }

}
