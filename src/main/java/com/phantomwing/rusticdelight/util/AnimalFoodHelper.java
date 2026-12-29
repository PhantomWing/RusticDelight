package com.phantomwing.rusticdelight.util;

import com.phantomwing.rusticdelight.item.ModItems;
import net.fabricmc.fabric.api.recipe.v1.ingredient.DefaultCustomIngredients;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.Collections;

public class AnimalFoodHelper {
    // Joins the animal's own ingredient rather than copying its items: tags are still empty at startup, so a copy of
    // one another mod made from a tag (Tide's cat food) kept nothing, and cats took Calamari alone.
    private static Ingredient withFood(Ingredient food, ItemLike... items) {
        return DefaultCustomIngredients.any(food, Ingredient.of(items));
    }

    private static void registerChickenFood(ItemLike... items) {
        Chicken.FOOD_ITEMS = withFood(Chicken.FOOD_ITEMS, items);
    }

    private static void registerPigFood(ItemLike... items) {
        Pig.FOOD_ITEMS = withFood(Pig.FOOD_ITEMS, items);
    }

    private static void registerParrotFood(Item... items) {
        Collections.addAll(Parrot.TAME_FOOD, items);
    }

    private static void registerCatFood(Item... items) {
        Cat.TEMPT_INGREDIENT = withFood(Cat.TEMPT_INGREDIENT, items);
        Ocelot.TEMPT_INGREDIENT = withFood(Ocelot.TEMPT_INGREDIENT, items);
    }


    public static void registerAnimalFood() {
        registerChickenFood(ModItems.COTTON_SEEDS, ModItems.BELL_PEPPER_SEEDS);
        registerPigFood(ModItems.BELL_PEPPER_GREEN, ModItems.BELL_PEPPER_YELLOW, ModItems.BELL_PEPPER_RED);
        registerCatFood(ModItems.CALAMARI);
        registerParrotFood(ModItems.COTTON_SEEDS, ModItems.BELL_PEPPER_SEEDS);
    }
}
