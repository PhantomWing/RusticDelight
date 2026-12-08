package com.phantomwing.rusticdelight.util;

import com.phantomwing.rusticdelight.item.ModItems;
import net.fabricmc.fabric.api.recipe.v1.ingredient.DefaultCustomIngredients;
import net.minecraft.entity.passive.*;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.Ingredient;

import java.util.Collections;

public class AnimalFoodHelper {
    // Joins the animal's own ingredient rather than copying its items: tags are still empty at startup, so a copy of
    // one another mod made from a tag (Tide's cat food) kept nothing, and cats took Calamari alone.
    private static Ingredient withFood(Ingredient food, ItemConvertible... items) {
        return DefaultCustomIngredients.any(food, Ingredient.ofItems(items));
    }

    private static void registerChickenFood(ItemConvertible... items) {
        ChickenEntity.BREEDING_INGREDIENT = withFood(ChickenEntity.BREEDING_INGREDIENT, items);
    }

    private static void registerPigFood(ItemConvertible... items) {
        PigEntity.BREEDING_INGREDIENT = withFood(PigEntity.BREEDING_INGREDIENT, items);
    }

    private static void registerParrotFood(Item... items) {
        Collections.addAll(ParrotEntity.TAMING_INGREDIENTS, items);
    }

    private static void registerCatFood(Item... items) {
        CatEntity.TAMING_INGREDIENT = withFood(CatEntity.TAMING_INGREDIENT, items);
        OcelotEntity.TAMING_INGREDIENT = withFood(OcelotEntity.TAMING_INGREDIENT, items);
    }


    public static void registerAnimalFood() {
        registerChickenFood(ModItems.COTTON_SEEDS, ModItems.BELL_PEPPER_SEEDS);
        registerPigFood(ModItems.BELL_PEPPER_GREEN, ModItems.BELL_PEPPER_YELLOW, ModItems.BELL_PEPPER_RED);
        registerCatFood(ModItems.CALAMARI);
        registerParrotFood(ModItems.COTTON_SEEDS, ModItems.BELL_PEPPER_SEEDS);
    }
}
