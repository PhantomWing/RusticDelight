package com.phantomwing.rusticdelight.recipe;

import com.phantomwing.rusticdelight.RusticDelight;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
    public static void registerModRecipes() {
        Registry.register(Registries.RECIPE_SERIALIZER,
                Identifier.of(RusticDelight.MOD_ID, "coffee_crafting"), CoffeeRecipe.SERIALIZER);
    }
}
