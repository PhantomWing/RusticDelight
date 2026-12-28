package com.phantomwing.rusticdelight;

import com.phantomwing.rusticdelight.block.ModBlocks;
import com.phantomwing.rusticdelight.condition.ModConditions;
import com.phantomwing.rusticdelight.event.ModEvents;
import com.phantomwing.rusticdelight.item.ModItems;
import com.phantomwing.rusticdelight.itemGroup.ModItemGroups;
import com.phantomwing.rusticdelight.potion.ModPotions;
import com.phantomwing.rusticdelight.recipe.ModRecipes;
import com.phantomwing.rusticdelight.util.AnimalFoodHelper;
import com.phantomwing.rusticdelight.util.ChestLootHelper;
import com.phantomwing.rusticdelight.util.ComposterHelper;
import com.phantomwing.rusticdelight.util.EntityLootHelper;
import com.phantomwing.rusticdelight.util.VillagerHelper;
import com.phantomwing.rusticdelight.villager.ModVillagerTrades;
import com.phantomwing.rusticdelight.world.ModPlacementModifiers;
import com.phantomwing.rusticdelight.world.ModVillageStructures;
import com.phantomwing.rusticdelight.world.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RusticDelight implements ModInitializer {
	public static final String MOD_ID = "rusticdelight";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Configuration
		RusticDelightConfig.register();
		ModConditions.register();

		// Items
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModPotions.registerModPotions();
		ModRecipes.registerModRecipes();

		// World
		ModPlacementModifiers.registerPlacementModifiers();
		ModWorldGeneration.registerModWorldGeneration();
		ModVillageStructures.registerVillageCrops();

		// Trades
		ModVillagerTrades.registerVillagerTrades();
		ModVillagerTrades.registerWanderingTraderTrades();

		// UI
		ModItemGroups.registerModItemGroups();

		ComposterHelper.registerCompostableItems();
		AnimalFoodHelper.registerAnimalFood();
		VillagerHelper.registerGatherableItems();
		VillagerHelper.registerVillagerFood();
		ModEvents.registerModEvents();
		EntityLootHelper.modifyLootTables();
		ChestLootHelper.modifyLootTables();
	}
}