package com.phantomwing.rusticdelight.util;

import com.phantomwing.rusticdelight.item.ModItems;
import net.minecraft.block.ComposterBlock;
import net.minecraft.item.ItemConvertible;

public class ComposterHelper {
    private static void registerCompostableItems (float chance, ItemConvertible ...items) {
        for (ItemConvertible item : items) {
            ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(item, chance);
        }
    }

    public static void registerCompostableItems() {
        // 30% chance
        registerCompostableItems(0.3f,
                ModItems.COTTON_SEEDS,
                ModItems.BELL_PEPPER_SEEDS,
                ModItems.PALE_BELL_PEPPER_SEEDS,
                ModItems.DARK_BELL_PEPPER_SEEDS
        );

        // 50% chance
        registerCompostableItems(0.5f,
                ModItems.COTTON_BOLL,
                ModItems.POTATO_SLICES,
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

        // 65% chance
        registerCompostableItems(0.65f,
                ModItems.BELL_PEPPER_GREEN,
                ModItems.BELL_PEPPER_YELLOW,
                ModItems.BELL_PEPPER_RED,
                ModItems.BELL_PEPPER_ORANGE,
                ModItems.BELL_PEPPER_WHITE,
                ModItems.BELL_PEPPER_PINK,
                ModItems.BELL_PEPPER_BLUE,
                ModItems.BELL_PEPPER_PURPLE,
                ModItems.BELL_PEPPER_BLACK,
                ModItems.BELL_PEPPER_GREEN_BLOCK,
                ModItems.BELL_PEPPER_YELLOW_BLOCK,
                ModItems.BELL_PEPPER_RED_BLOCK,
                ModItems.BELL_PEPPER_ORANGE_BLOCK,
                ModItems.BELL_PEPPER_WHITE_BLOCK,
                ModItems.BELL_PEPPER_PINK_BLOCK,
                ModItems.BELL_PEPPER_BLUE_BLOCK,
                ModItems.BELL_PEPPER_PURPLE_BLOCK,
                ModItems.BELL_PEPPER_BLACK_BLOCK,
                // Vanilla's Cocoa Beans
                ModItems.COFFEE_BEANS,
                ModItems.ROASTED_COFFEE_BEANS,
                // A step above the raw slices, as vanilla's Baked Potato is above the Potato
                ModItems.BAKED_POTATO_SLICES,
                ModItems.ROASTED_BELL_PEPPER_SLICE_GREEN,
                ModItems.ROASTED_BELL_PEPPER_SLICE_YELLOW,
                ModItems.ROASTED_BELL_PEPPER_SLICE_RED,
                ModItems.ROASTED_BELL_PEPPER_SLICE_ORANGE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_WHITE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_PINK,
                ModItems.ROASTED_BELL_PEPPER_SLICE_BLUE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_PURPLE,
                ModItems.ROASTED_BELL_PEPPER_SLICE_BLACK,
                ModItems.WILD_COFFEE,
                ModItems.WILD_COTTON,
                ModItems.WILD_BELL_PEPPERS,
                ModItems.WILD_PALE_BELL_PEPPERS,
                ModItems.WILD_DARK_BELL_PEPPERS
        );

        // 85% chance
        registerCompostableItems(0.85f,
                // As vanilla's Baked Potato and Bread
                ModItems.ROASTED_BELL_PEPPER_GREEN,
                ModItems.ROASTED_BELL_PEPPER_YELLOW,
                ModItems.ROASTED_BELL_PEPPER_RED,
                ModItems.ROASTED_BELL_PEPPER_ORANGE,
                ModItems.ROASTED_BELL_PEPPER_WHITE,
                ModItems.ROASTED_BELL_PEPPER_PINK,
                ModItems.ROASTED_BELL_PEPPER_BLUE,
                ModItems.ROASTED_BELL_PEPPER_PURPLE,
                ModItems.ROASTED_BELL_PEPPER_BLACK,
                ModItems.PANCAKE,
                ModItems.HONEY_PANCAKE,
                ModItems.CHOCOLATE_PANCAKE,
                ModItems.CHERRY_BLOSSOM_PANCAKE,
                ModItems.VEGETABLE_PANCAKE,
                ModItems.PUMPKIN_PANCAKE,
                ModItems.COFFEE_PANCAKE,
                ModItems.FROZEN_PANCAKE,
                ModItems.FROZEN_COOKIE,
                ModItems.FROZEN_CHEESECAKE_SLICE,
                ModItems.CHERRY_BLOSSOM_COOKIE,
                ModItems.CHERRY_BLOSSOM_CHEESECAKE_SLICE,
                ModItems.COFFEE_COOKIE,
                ModItems.SYRUP_COOKIE,
                ModItems.SYRUP_CHEESECAKE_SLICE,
                ModItems.COFFEE_CHEESECAKE_SLICE
        );

        // 100% chance
        registerCompostableItems(1.0f,
                // As vanilla's Cake
                ModItems.PANCAKES,
                ModItems.HONEY_PANCAKES,
                ModItems.CHOCOLATE_PANCAKES,
                ModItems.CHERRY_BLOSSOM_PANCAKES,
                ModItems.VEGETABLE_PANCAKES,
                ModItems.PUMPKIN_PANCAKES,
                ModItems.COFFEE_PANCAKES,
                ModItems.FROZEN_PANCAKES,
                ModItems.FROZEN_CHEESECAKE,
                ModItems.CHERRY_BLOSSOM_CHEESECAKE,
                ModItems.SYRUP_CHEESECAKE,
                ModItems.COFFEE_CHEESECAKE
        );
    }
}
