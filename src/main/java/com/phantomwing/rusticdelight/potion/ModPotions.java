package com.phantomwing.rusticdelight.potion;

import com.phantomwing.rusticdelight.RusticDelight;
import com.phantomwing.rusticdelight.RusticDelightConfig;
import com.phantomwing.rusticdelight.item.ItemFamily;
import com.phantomwing.rusticdelight.item.ModItems;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;

public class ModPotions {
    // Potions
    public static final Potion HASTE_POTION = register("haste", MobEffects.DIG_SPEED, 3600);
    public static final Potion LONG_HASTE_POTION = register("long_haste", "haste", MobEffects.DIG_SPEED, 9600, 0);
    public static final Potion STRONG_HASTE_POTION = register("strong_haste", "haste", MobEffects.DIG_SPEED, 1800, 1);

    private static Potion register(String name, MobEffect effect, int duration) {
        return Registry.register(BuiltInRegistries.POTION, name, new Potion(name, new MobEffectInstance(effect, duration, 0)));
    }

    private static Potion  register(String name, String potionName, MobEffect effect, int duration, int amplifier) {
        return Registry.register(BuiltInRegistries.POTION, name, new Potion(potionName, new MobEffectInstance(effect, duration, amplifier)));
    }

    public static void registerPotionRecipes() {
        // Brewed from an Awkward Potion, matching every other potion.
        FabricBrewingRecipeRegistry.registerPotionRecipe(Potions.AWKWARD, Ingredient.of(ModItems.GOLDEN_COFFEE_BEANS), BuiltInRegistries.POTION.wrapAsHolder(HASTE_POTION).value());
        FabricBrewingRecipeRegistry.registerPotionRecipe(BuiltInRegistries.POTION.wrapAsHolder(HASTE_POTION).value(), Ingredient.of(Items.REDSTONE), BuiltInRegistries.POTION.wrapAsHolder(LONG_HASTE_POTION).value());
        FabricBrewingRecipeRegistry.registerPotionRecipe(BuiltInRegistries.POTION.wrapAsHolder(HASTE_POTION).value(), Ingredient.of(Items.GLOWSTONE_DUST), BuiltInRegistries.POTION.wrapAsHolder(STRONG_HASTE_POTION).value());
    }

    public static void registerModPotions() {
        // Golden Coffee Beans are the only brewing ingredient, so the coffee family gates this too.
        if (!RusticDelightConfig.getBooleanConfigurationValue(RusticDelightConfig.ENABLE_POTIONS_ID)
                || !ItemFamily.COFFEE.isEnabled()) {
            return;
        }

        RusticDelight.LOGGER.info("Registering potions for " + RusticDelight.MOD_ID);

        registerPotionRecipes();
    }
}
