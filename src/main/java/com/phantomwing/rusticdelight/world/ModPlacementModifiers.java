package com.phantomwing.rusticdelight.world;

import com.phantomwing.rusticdelight.RusticDelight;
import com.phantomwing.rusticdelight.world.modifiers.ConfigurableRarityFilter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class ModPlacementModifiers {
    public static final PlacementModifierType<ConfigurableRarityFilter> CONFIGURABLE_RARITY_FILTER = registerModifier("configurable_rarity_filter",
            () -> ConfigurableRarityFilter.MODIFIER_CODEC);

    public static <T extends net.minecraft.world.level.levelgen.placement.PlacementModifier> PlacementModifierType<T> registerModifier(String name, PlacementModifierType<T> type) {
        return Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, ResourceLocation.tryBuild(RusticDelight.MOD_ID, name), type);
    }

    public static void registerPlacementModifiers() {
        RusticDelight.LOGGER.info("Registering placement modifiers for " + RusticDelight.MOD_ID);
    }
}
