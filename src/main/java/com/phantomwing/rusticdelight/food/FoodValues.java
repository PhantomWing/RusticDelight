package com.phantomwing.rusticdelight.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

import static vectorwing.farmersdelight.common.FoodValues.*;

public class FoodValues {
    // Cooking products
    public static final FoodProperties BATTER = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.2F)
            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F).fast().build();
    public static final FoodProperties COOKING_OIL = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.3F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 400, 0), 0.5f).build();
    public static final FoodProperties SYRUP = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.2F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0, false, false), 1.0F).build();

    // Basic foods
    public static final FoodProperties BELL_PEPPER = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.2F).build();
    public static final FoodProperties BELL_PEPPER_SLICE = (new FoodProperties.Builder())
            .nutrition(1).saturationMod(0.1F).build();
    public static final FoodProperties ROASTED_COFFEE_BEANS = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.2F).build();
    public static final FoodProperties GOLDEN_COFFEE_BEANS = (new FoodProperties.Builder())
            .nutrition(5).saturationMod(1.2F).build();
    public static final FoodProperties ROASTED_BELL_PEPPER = (new FoodProperties.Builder())
            .nutrition(5).saturationMod(0.8F).build();
    public static final FoodProperties ROASTED_BELL_PEPPER_SLICE = (new FoodProperties.Builder())
            .nutrition(3).saturationMod(0.6F).build();
    public static final FoodProperties POTATO_SLICES = (new FoodProperties.Builder())
            .nutrition(1).saturationMod(0.3F).build();
    public static final FoodProperties BAKED_POTATO_SLICES = (new FoodProperties.Builder())
            .nutrition(3).saturationMod(0.6F).build();
    public static final FoodProperties CALAMARI = (new FoodProperties.Builder())
            .nutrition(2).saturationMod(0.2F).build();
    public static final FoodProperties CALAMARI_SLICE = (new FoodProperties.Builder())
            .nutrition(1).saturationMod(0.1F).fast().build();
    public static final FoodProperties COOKED_CALAMARI = (new FoodProperties.Builder())
            .nutrition(5).saturationMod(0.6F).build();
    public static final FoodProperties COOKED_CALAMARI_SLICE = (new FoodProperties.Builder())
            .nutrition(3).saturationMod(0.6F).fast().build();

    // Drinks
    public static final FoodProperties COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties MILK_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties CHOCOLATE_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties HONEY_COFFEE = (new FoodProperties.Builder())
            .nutrition(6).saturationMod(0.1F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties SYRUP_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties DARK_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 900, 1), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties PUMPKIN_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 1), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties CHERRY_BLOSSOM_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1200, 0), 1.0f)
            .alwaysEat()
            .build();
    public static final FoodProperties ICED_COFFEE = (new FoodProperties.Builder())
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 0), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 3600, 0), 1.0f)
            .alwaysEat()
            .build();

    // Sweets
    public static final FoodProperties SYRUP_SANDWICH = (new FoodProperties.Builder())
            .nutrition(8).saturationMod(0.7F).build();
    public static final FoodProperties FRUIT_BEIGNET = (new FoodProperties.Builder())
            .nutrition(7).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F).build();
    public static final FoodProperties HONEY_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodProperties CHOCOLATE_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodProperties CHERRY_BLOSSOM_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties VEGETABLE_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties PUMPKIN_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties FROZEN_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 900, 0, false, false), 1.0F).build();
    // Carries the coffee family's Haste rather than a pancake effect.
    public static final FoodProperties COFFEE_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationMod(0.6F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0, false, false), 1.0F).build();
    // Farmer's Delight's PIE_SLICE, plus the Haste every other coffee item carries.
    public static final FoodProperties COFFEE_CHEESECAKE_SLICE = (new FoodProperties.Builder())
            .nutrition(3).saturationMod(0.3F).fast()
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0, false, false), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0, false, false), 1.0F).build();
    // Farmer's Delight's PIE_SLICE, plus the Night Vision of the other frozen food.
    public static final FoodProperties FROZEN_CHEESECAKE_SLICE = (new FoodProperties.Builder())
            .nutrition(3).saturationMod(0.3F).fast()
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 600, 0, false, false), 1.0F)
            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 0, false, false), 1.0F).build();

    // Handheld foods
    public static final FoodProperties CALAMARI_ROLL = (new FoodProperties.Builder())
            .nutrition(7).saturationMod(0.6F).build();
    public static final FoodProperties CHERRY_BLOSSOM_ROLL = (new FoodProperties.Builder())
            .nutrition(6).saturationMod(0.5F).build();
    public static final FoodProperties BELL_PEPPER_ROLL = (new FoodProperties.Builder())
            .nutrition(7).saturationMod(0.8F).build();
    public static final FoodProperties STUFFED_BELL_PEPPER = (new FoodProperties.Builder())
            .nutrition(10).saturationMod(0.7F).build();

    // Fried foods
    public static final FoodProperties FRIED_DOUGH = (new FoodProperties.Builder())
            .nutrition(6).saturationMod(0.5F).build();
    public static final FoodProperties SPRING_ROLLS = (new FoodProperties.Builder())
            .nutrition(6).saturationMod(0.6F).build();
    public static final FoodProperties FRIED_FISH = (new FoodProperties.Builder())
            .nutrition(8).saturationMod(0.7F).build();
    public static final FoodProperties FRIED_DUMPLINGS = (new FoodProperties.Builder())
            .nutrition(10).saturationMod(0.8F).build();

    // Bowl foods
    public static final FoodProperties POTATO_SALAD = (new FoodProperties.Builder())
            .nutrition(8).saturationMod(0.7f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F).build();
    public static final FoodProperties SWEET_SALAD = (new FoodProperties.Builder())
            .nutrition(8).saturationMod(0.7f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F).build();
    public static final FoodProperties BELL_PEPPER_SOUP = (new FoodProperties.Builder())
            .nutrition(6).saturationMod(0.6f)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0F).build();
    // Heartier than the vegetable soup, since it carries calamari, potato and milk.
    public static final FoodProperties CALAMARI_SOUP = (new FoodProperties.Builder())
            .nutrition(10).saturationMod(0.8f)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0F).build();

    // Plated foods
    public static final FoodProperties BELL_PEPPER_PASTA = (new FoodProperties.Builder())
            .nutrition(12).saturationMod(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodProperties FRIED_CHICKEN = (new FoodProperties.Builder())
            .nutrition(12).saturationMod(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodProperties FRIED_CALAMARI = (new FoodProperties.Builder())
            .nutrition(12).saturationMod(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodProperties FRIED_MUSHROOMS = (new FoodProperties.Builder())
            .nutrition(12).saturationMod(0.8F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodProperties COFFEE_BRAISED_BEEF = (new FoodProperties.Builder())
            .nutrition(14).saturationMod(0.75F)
            .effect(() -> new MobEffectInstance(ModEffects.NOURISHMENT.get(), LONG_DURATION, 0), 1.0f).build();
}
