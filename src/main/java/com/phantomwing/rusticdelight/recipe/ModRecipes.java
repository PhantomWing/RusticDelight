package com.phantomwing.rusticdelight.recipe;

import com.phantomwing.rusticdelight.RusticDelight;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class ModRecipes {
    public static void registerModRecipes() {
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER,
                ResourceLocation.fromNamespaceAndPath(RusticDelight.MOD_ID, "coffee_crafting"), CoffeeRecipe.SERIALIZER);
        syncCoffeeRecipes();
    }

    /**
     * The client only knows the recipes sent to it, and recipe viewers list what it knows. Fabric API sends a mod's
     * own kind of recipe from 0.137 on, which 1.21.9 has no build of, so it is asked by name.
     */
    private static void syncCoffeeRecipes() {
        try {
            Class.forName("net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization")
                    .getMethod("synchronizeRecipeSerializer", RecipeSerializer.class)
                    .invoke(null, CoffeeRecipe.SERIALIZER);
        } catch (ClassNotFoundException e) {
            RusticDelight.LOGGER.debug("This Fabric API doesn't send recipes to clients");
        } catch (ReflectiveOperationException e) {
            RusticDelight.LOGGER.warn("Couldn't have the coffee recipes sent to clients", e);
        }
    }
}
