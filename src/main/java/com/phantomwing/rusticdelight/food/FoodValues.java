package com.phantomwing.rusticdelight.food;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;
import vectorwing.farmersdelight.common.registry.ModEffects;

import static vectorwing.farmersdelight.common.FoodValues.*;

public class FoodValues {
    // Cooking products
    public static final FoodComponent BATTER = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.2F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 600, 0), 0.3F).snack().build();
    public static final FoodComponent COOKING_OIL = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.3F)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 400, 0), 0.5f).build();
    public static final FoodComponent SYRUP = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.2F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 300, 0, false, false), 1.0F).build();

    // Basic foods
    public static final FoodComponent BELL_PEPPER = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.2F).build();
    public static final FoodComponent BELL_PEPPER_SLICE = (new FoodComponent.Builder())
            .hunger(1).saturationModifier(0.1F).build();
    public static final FoodComponent ROASTED_BELL_PEPPER_SLICE = (new FoodComponent.Builder())
            .hunger(3).saturationModifier(0.6F).build();
    public static final FoodComponent ROASTED_COFFEE_BEANS = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.2F).build();
    public static final FoodComponent GOLDEN_COFFEE_BEANS = (new FoodComponent.Builder())
            .hunger(5).saturationModifier(1.2F).build();
    public static final FoodComponent ROASTED_BELL_PEPPER = (new FoodComponent.Builder())
            .hunger(5).saturationModifier(0.8F).build();
    public static final FoodComponent POTATO_SLICES = (new FoodComponent.Builder())
            .hunger(1).saturationModifier(0.3F).build();
    public static final FoodComponent BAKED_POTATO_SLICES = (new FoodComponent.Builder())
            .hunger(3).saturationModifier(0.6F).build();
    public static final FoodComponent CALAMARI = (new FoodComponent.Builder())
            .hunger(2).saturationModifier(0.2F).build();
    public static final FoodComponent CALAMARI_SLICE = (new FoodComponent.Builder())
            .hunger(1).saturationModifier(0.1F).snack().build();
    public static final FoodComponent COOKED_CALAMARI = (new FoodComponent.Builder())
            .hunger(5).saturationModifier(0.6F).build();
    public static final FoodComponent COOKED_CALAMARI_SLICE = (new FoodComponent.Builder())
            .hunger(3).saturationModifier(0.6F).snack().build();

    // Drinks
    public static final FoodComponent COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1800, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1800, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent MILK_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent CHOCOLATE_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent HONEY_COFFEE = (new FoodComponent.Builder())
            .hunger(6).saturationModifier(0.1F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent DARK_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 900, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 900, 1), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent SYRUP_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1800, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1800, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent PUMPKIN_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 1), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent CHERRY_BLOSSOM_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1200, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 1200, 0), 1.0f)
            .alwaysEdible()
            .build();
    public static final FoodComponent ICED_COFFEE = (new FoodComponent.Builder())
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 3600, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 3600, 0), 1.0f)
            .alwaysEdible()
            .build();

    // Sweets
    public static final FoodComponent SYRUP_SANDWICH = (new FoodComponent.Builder())
            .hunger(8).saturationModifier(0.7F).build();
    public static final FoodComponent FRUIT_BEIGNET = (new FoodComponent.Builder())
            .hunger(7).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0, false, false), 1.0F).build();
    public static final FoodComponent PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F).build();
    public static final FoodComponent HONEY_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodComponent CHOCOLATE_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodComponent CHERRY_BLOSSOM_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    public static final FoodComponent VEGETABLE_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 600, 0, false, false), 1.0F).build();
    public static final FoodComponent PUMPKIN_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    // Carries the coffee family's Haste rather than a pancake effect.
    public static final FoodComponent COFFEE_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 600, 0, false, false), 1.0F).build();
    public static final FoodComponent FROZEN_PANCAKE = (new FoodComponent.Builder())
            .hunger(4).saturationModifier(0.6F)
            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 900, 0, false, false), 1.0F).build();
    // Farmer's Delight's PIE_SLICE, plus the Haste every other coffee item carries.
    public static final FoodComponent COFFEE_CHEESECAKE_SLICE = (new FoodComponent.Builder())
            .hunger(3).saturationModifier(0.3F).snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0, false, false), 1.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 600, 0, false, false), 1.0F).build();
    // Farmer's Delight's PIE_SLICE, plus the Night Vision of the other frozen food.
    public static final FoodComponent FROZEN_CHEESECAKE_SLICE = (new FoodComponent.Builder())
            .hunger(3).saturationModifier(0.3F).snack()
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 600, 0, false, false), 1.0F)
            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0, false, false), 1.0F).build();

    // Handheld foods
    public static final FoodComponent CALAMARI_ROLL = (new FoodComponent.Builder())
            .hunger(7).saturationModifier(0.6F).build();
    public static final FoodComponent CHERRY_BLOSSOM_ROLL = (new FoodComponent.Builder())
            .hunger(6).saturationModifier(0.5F).build();
    public static final FoodComponent BELL_PEPPER_ROLL = (new FoodComponent.Builder())
            .hunger(7).saturationModifier(0.8F).build();
    public static final FoodComponent SPRING_ROLLS = (new FoodComponent.Builder())
            .hunger(6).saturationModifier(0.6F).build();
    public static final FoodComponent FRIED_DOUGH = (new FoodComponent.Builder())
            .hunger(6).saturationModifier(0.5F).build();
    public static final FoodComponent FRIED_DUMPLINGS = (new FoodComponent.Builder())
            .hunger(10).saturationModifier(0.8F).build();
    public static final FoodComponent FRIED_FISH = (new FoodComponent.Builder())
            .hunger(8).saturationModifier(0.7F).build();
    public static final FoodComponent STUFFED_BELL_PEPPER = (new FoodComponent.Builder())
            .hunger(10).saturationModifier(0.7F).build();

    // Bowl foods
    public static final FoodComponent POTATO_SALAD = (new FoodComponent.Builder())
            .hunger(8).saturationModifier(0.7f)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), 1.0F).build();
    public static final FoodComponent SWEET_SALAD = (new FoodComponent.Builder())
            .hunger(8).saturationModifier(0.7f)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), 1.0F).build();
    public static final FoodComponent BELL_PEPPER_SOUP = (new FoodComponent.Builder())
            .hunger(6).saturationModifier(0.6f)
            .statusEffect(nourishment(MEDIUM_DURATION), 1.0F).build();
    // Heartier than the vegetable soup, since it carries calamari, potato and milk.
    public static final FoodComponent CALAMARI_SOUP = (new FoodComponent.Builder())
            .hunger(10).saturationModifier(0.8f)
            .statusEffect(nourishment(MEDIUM_DURATION), 1.0f).build();

    // Plated foods
    public static final FoodComponent BELL_PEPPER_PASTA = (new FoodComponent.Builder())
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodComponent FRIED_CHICKEN = (new FoodComponent.Builder())
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodComponent FRIED_CALAMARI = (new FoodComponent.Builder())
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodComponent FRIED_MUSHROOMS = (new FoodComponent.Builder())
            .hunger(12).saturationModifier(0.8F)
            .statusEffect(new StatusEffectInstance(ModEffects.NOURISHMENT.get(), MEDIUM_DURATION, 0), 1.0f).build();
    public static final FoodComponent COFFEE_BRAISED_BEEF = (new FoodComponent.Builder())
            .hunger(14).saturationModifier(0.75F)
            .statusEffect(new StatusEffectInstance(ModEffects.NOURISHMENT.get(), LONG_DURATION, 0), 1.0f).build();
}
