package com.phantomwing.rusticdelight.recipe;

import com.phantomwing.rusticdelight.RusticDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, RusticDelight.MOD_ID);

    static {
        RECIPE_SERIALIZERS.register("coffee_crafting", () -> CoffeeRecipe.SERIALIZER);
    }

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
