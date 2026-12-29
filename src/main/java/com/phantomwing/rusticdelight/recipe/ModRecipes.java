package com.phantomwing.rusticdelight.recipe;

import com.phantomwing.rusticdelight.RusticDelight;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class ModRecipes {
    public static void registerModRecipes() {
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER,
                ResourceLocation.fromNamespaceAndPath(RusticDelight.MOD_ID, "coffee_crafting"), CoffeeRecipe.SERIALIZER);
    }
}
