package com.phantomwing.rusticdelight.recipe;

import com.phantomwing.rusticdelight.RusticDelight;
import net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModRecipes {
    public static void registerModRecipes() {
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER,
                Identifier.fromNamespaceAndPath(RusticDelight.MOD_ID, "coffee_crafting"), CoffeeRecipe.SERIALIZER);
        // The client only knows the recipes sent to it, and recipe viewers list what it knows.
        RecipeSynchronization.synchronizeRecipeSerializer(CoffeeRecipe.SERIALIZER);
    }
}
