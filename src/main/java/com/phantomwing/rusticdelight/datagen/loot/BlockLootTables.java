package com.phantomwing.rusticdelight.datagen.loot;

import com.phantomwing.rusticdelight.block.ModBlocks;
import com.phantomwing.rusticdelight.block.custom.*;
import com.phantomwing.rusticdelight.item.ModItems;

import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.LimitCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.Set;

public class BlockLootTables extends BlockLootSubProvider {
    public BlockLootTables(HolderLookup.Provider lookupProvider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), lookupProvider);
    }

    // Actually add our loot tables.
    @Override
    protected void generate() {
        dropCrop(
                ModBlocks.COTTON_CROP.get(), CottonCropBlock.AGE, CottonCropBlock.MAX_AGE,
                ModItems.COTTON_SEEDS, UniformGenerator.between(1.0F, 3.0F),
                ModItems.COTTON_BOLL, UniformGenerator.between(1.0F, 3.0F));
        dropBellPepperCrop(ModBlocks.BELL_PEPPER_CROP.get());
        dropPaleBellPepperCrop(ModBlocks.PALE_BELL_PEPPER_CROP.get());
        dropDarkBellPepperCrop(ModBlocks.DARK_BELL_PEPPER_CROP.get());
        dropCrop(
                ModBlocks.COFFEE_CROP.get(), CoffeeCropBlock.AGE, CoffeeCropBlock.MAX_AGE,
                ModItems.COFFEE_BEANS, UniformGenerator.between(1.0F, 1.0F),
                ModItems.COFFEE_BEANS, UniformGenerator.between(1.0F, 4.0F));

        dropWildCrop(ModBlocks.WILD_COTTON.get(), ModItems.COTTON_SEEDS, ModItems.COTTON_BOLL);
        dropWildCrop(ModBlocks.WILD_BELL_PEPPERS.get(), ModItems.BELL_PEPPER_SEEDS, ModItems.BELL_PEPPER_RED);
        dropWildCrop(ModBlocks.WILD_PALE_BELL_PEPPERS.get(), ModItems.PALE_BELL_PEPPER_SEEDS, ModItems.BELL_PEPPER_PINK);
        dropWildCrop(ModBlocks.WILD_DARK_BELL_PEPPERS.get(), ModItems.DARK_BELL_PEPPER_SEEDS, ModItems.BELL_PEPPER_PURPLE);
        dropWildCrop(ModBlocks.WILD_COFFEE.get(), ModItems.COFFEE_BEANS, ModItems.COFFEE_BEANS);

        dropPottedFlower(ModBlocks.POTTED_WILD_COTTON.get(), ModBlocks.WILD_COTTON.get());
        dropPottedFlower(ModBlocks.POTTED_WILD_BELL_PEPPERS.get(), ModBlocks.WILD_BELL_PEPPERS.get());
        dropPottedFlower(ModBlocks.POTTED_WILD_PALE_BELL_PEPPERS.get(), ModBlocks.WILD_PALE_BELL_PEPPERS.get());
        dropPottedFlower(ModBlocks.POTTED_WILD_DARK_BELL_PEPPERS.get(), ModBlocks.WILD_DARK_BELL_PEPPERS.get());
        dropPottedFlower(ModBlocks.POTTED_WILD_COFFEE.get(), ModBlocks.WILD_COFFEE.get());

        dropSelf(ModBlocks.COTTON_SEEDS_BAG.get());
        dropSelf(ModBlocks.BELL_PEPPER_SEEDS_BAG.get());
        dropSelf(ModBlocks.PALE_BELL_PEPPER_SEEDS_BAG.get());
        dropSelf(ModBlocks.DARK_BELL_PEPPER_SEEDS_BAG.get());
        dropSelf(ModBlocks.COFFEE_BEANS_BAG.get());
        dropSelf(ModBlocks.ROASTED_COFFEE_BEANS_BAG.get());

        dropSelf(ModBlocks.COTTON_BOLL_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_GREEN_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_YELLOW_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_RED_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_ORANGE_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_WHITE_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_PINK_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_BLUE_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_PURPLE_CRATE.get());
        dropSelf(ModBlocks.BELL_PEPPER_BLACK_CRATE.get());
        dropSelf(ModBlocks.CALAMARI_CRATE.get());
        // Bell pepper blocks drop 1-9 slices of their color (not the block itself).
        dropSlices(ModBlocks.BELL_PEPPER_GREEN_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_GREEN);
        dropSlices(ModBlocks.BELL_PEPPER_YELLOW_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_YELLOW);
        dropSlices(ModBlocks.BELL_PEPPER_RED_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_RED);
        dropSlices(ModBlocks.BELL_PEPPER_ORANGE_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_ORANGE);
        dropSlices(ModBlocks.BELL_PEPPER_WHITE_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_WHITE);
        dropSlices(ModBlocks.BELL_PEPPER_PINK_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_PINK);
        dropSlices(ModBlocks.BELL_PEPPER_BLUE_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_BLUE);
        dropSlices(ModBlocks.BELL_PEPPER_PURPLE_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_PURPLE);
        dropSlices(ModBlocks.BELL_PEPPER_BLACK_BLOCK.get(), ModItems.BELL_PEPPER_SLICE_BLACK);

        dropFoodBlock(ModBlocks.SYRUP_CHEESECAKE.get(), PieBlock.BITES);
        dropFoodBlock(ModBlocks.CHERRY_BLOSSOM_CHEESECAKE.get(), PieBlock.BITES);
        dropFoodBlock(ModBlocks.COFFEE_CHEESECAKE.get(), PieBlock.BITES);
        dropFoodBlock(ModBlocks.FROZEN_CHEESECAKE.get(), PieBlock.BITES);

        dropPancakeBlock(ModBlocks.PANCAKES.get(), ModItems.PANCAKE);
        dropPancakeBlock(ModBlocks.HONEY_PANCAKES.get(), ModItems.HONEY_PANCAKE);
        dropPancakeBlock(ModBlocks.CHOCOLATE_PANCAKES.get(), ModItems.CHOCOLATE_PANCAKE);
        dropPancakeBlock(ModBlocks.CHERRY_BLOSSOM_PANCAKES.get(), ModItems.CHERRY_BLOSSOM_PANCAKE);
        dropPancakeBlock(ModBlocks.VEGETABLE_PANCAKES.get(), ModItems.VEGETABLE_PANCAKE);
        dropPancakeBlock(ModBlocks.PUMPKIN_PANCAKES.get(), ModItems.PUMPKIN_PANCAKE);
        dropPancakeBlock(ModBlocks.COFFEE_PANCAKES.get(), ModItems.COFFEE_PANCAKE);
        dropPancakeBlock(ModBlocks.FROZEN_PANCAKES.get(), ModItems.FROZEN_PANCAKE);

        dropFoodBlock(ModBlocks.RICE_ROLL_ROYALE.get(), RiceRollRoyaleBlock.ROLL_SERVINGS, RiceRollRoyaleBlock.MAX_SERVINGS, Items.BOWL);
        dropFoodBlock(ModBlocks.BELL_PEPPER_MEDLEY.get(), BellPepperMedleyBlock.MEDLEY_SERVINGS, BellPepperMedleyBlock.MAX_SERVINGS, Items.BOWL);
        dropFoodBlock(ModBlocks.PALE_BELL_PEPPER_MEDLEY.get(), BellPepperMedleyBlock.MEDLEY_SERVINGS, BellPepperMedleyBlock.MAX_SERVINGS, Items.BOWL);
        dropFoodBlock(ModBlocks.DARK_BELL_PEPPER_MEDLEY.get(), BellPepperMedleyBlock.MEDLEY_SERVINGS, BellPepperMedleyBlock.MAX_SERVINGS, Items.BOWL);
    }

    // The contents of this Iterable are used for validation.
    // We return an Iterable over our block registry's values here.
    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        // The contents of our DeferredRegister.
        return ModBlocks.BLOCKS.getEntries()
                .stream()
                // Cast to Block here, otherwise it will be a ? extends Block and Java will complain.
                .map(e -> (Block) e.value())
                .toList();
    }

    private void dropPottedFlower(Block pottedBlock, Block flowerBlock) {
        this.add(pottedBlock, createPotFlowerItemTable(flowerBlock));
    }

    private void dropCrop(Block block, IntegerProperty age, int maxAge, ItemLike seedsItem, NumberProvider seedsCount, ItemLike cropItem, NumberProvider cropCount) {
        this.add(block, blockParam -> createCropDrops(blockParam, age, maxAge, seedsItem, seedsCount, cropItem, cropCount));
    }

    private void dropBellPepperCrop(Block block) {
        this.add(block, this::createBellPepperDrops);
    }

    private void dropPaleBellPepperCrop(Block block) {
        this.add(block, this::createPaleBellPepperDrops);
    }

    private void dropFoodBlock(Block block, IntegerProperty servings) {
        this.add(block, blockParam -> createFoodBlockDrops(blockParam, servings, 0, null));
    }

    private void dropFoodBlock(Block block, IntegerProperty servings, ItemLike containerItem) {
        this.add(block, blockParam -> createFoodBlockDrops(blockParam, servings, 0, containerItem));
    }

    private void dropPancakeBlock(Block block, ItemLike pancakeItem) {
        this.add(block, blockParam -> createPancakeDrops(blockParam, pancakeItem));
    }

    private void dropFoodBlock(Block block, IntegerProperty servings, int defaultServings, ItemLike containerItem) {
        this.add(block, blockParam -> createFoodBlockDrops(blockParam, servings, defaultServings, containerItem));
    }

    private LootTable.Builder createCropDrops(Block cropBlock, IntegerProperty age, int maxAge, ItemLike seedsItem, NumberProvider seedsCount, ItemLike cropItem, NumberProvider cropCount) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        // Condition that checks if the crop is fully grown.
        LootItemCondition.Builder dropGrownCropCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(age, maxAge));

        return this.applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        // When not fully grown, drop the original seed.
                        .withPool(LootPool.lootPool()
                                .when(InvertedLootItemCondition.invert(dropGrownCropCondition))
                                .add(LootItem.lootTableItem(seedsItem))
                        )
                        // When fully grown, drop additional seeds (including a Fortune bonus).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(seedsItem)
                                        .apply(SetItemCountFunction.setCount(seedsCount))
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // When fully grown, also drop the full-grown crop items (including a Fortune bonus).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(cropItem)
                                        .apply(SetItemCountFunction.setCount(cropCount))
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
        );
    }

    private LootTable.Builder createBellPepperDrops(Block cropBlock) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        // Condition that checks if the crop is fully grown.
        LootItemCondition.Builder dropGrownCropCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(BellPepperCropBlock.AGE, BellPepperCropBlock.MAX_AGE));

        return this.applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        // When not fully grown, drop the original seed.
                        .withPool(LootPool.lootPool()
                                .when(InvertedLootItemCondition.invert(dropGrownCropCondition))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_SEEDS.get()))
                        )
                        // When fully grown, drop additional seeds (including a Fortune bonus).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_SEEDS.get())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // When fully grown, also drop a bell pepper.
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_RED.get()).setWeight(6)) // Red bell peppers are more common
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_GREEN.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_YELLOW.get()))
                        )
                        // When fully grown, potentially drop an additional green bell pepper.
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_GREEN.get()))
                        )
                        // Finally, when fully grown, potentially drop additional yellow bell pepper.
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_YELLOW.get()))
                        )
        );
    }

    private LootTable.Builder createPaleBellPepperDrops(Block cropBlock) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        LootItemCondition.Builder dropGrownCropCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(BellPepperCropBlock.AGE, BellPepperCropBlock.MAX_AGE));

        return this.applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        // When not fully grown, drop the original seed.
                        .withPool(LootPool.lootPool()
                                .when(InvertedLootItemCondition.invert(dropGrownCropCondition))
                                .add(LootItem.lootTableItem(ModItems.PALE_BELL_PEPPER_SEEDS.get()))
                        )
                        // When fully grown, drop additional seeds (including a Fortune bonus).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.PALE_BELL_PEPPER_SEEDS.get())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // When fully grown, drop one bell pepper (orange/white/pink, equal chance).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_ORANGE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_WHITE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PINK.get()))
                        )
                        // Two independent 15% chances for a bonus bell pepper of a random color.
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_ORANGE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_WHITE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PINK.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_ORANGE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_WHITE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PINK.get()))
                        )
        );
    }

    private void dropDarkBellPepperCrop(Block block) {
        this.add(block, this::createDarkBellPepperDrops);
    }

    private LootTable.Builder createDarkBellPepperDrops(Block cropBlock) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        LootItemCondition.Builder dropGrownCropCondition = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(cropBlock)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(BellPepperCropBlock.AGE, BellPepperCropBlock.MAX_AGE));

        return this.applyExplosionDecay(
                cropBlock,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .when(InvertedLootItemCondition.invert(dropGrownCropCondition))
                                .add(LootItem.lootTableItem(ModItems.DARK_BELL_PEPPER_SEEDS.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.DARK_BELL_PEPPER_SEEDS.get())
                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                                )
                        )
                        // When fully grown, drop one bell pepper (blue/purple/black, equal chance).
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLUE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PURPLE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLACK.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLUE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PURPLE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLACK.get()))
                        )
                        .withPool(LootPool.lootPool()
                                .when(dropGrownCropCondition)
                                .when(LootItemRandomChanceCondition.randomChance(0.15f))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLUE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_PURPLE.get()))
                                .add(LootItem.lootTableItem(ModItems.BELL_PEPPER_BLACK.get()))
                        )
        );
    }

    private void dropWildCrop(Block block, ItemLike seedsItem, ItemLike cropItem) {
        this.add(block, blockParam -> createWildCropDrops(blockParam, seedsItem, cropItem));
    }

    // Vanilla's Melon table: the block itself with Silk Touch, else 3-7 slices plus Fortune, at most 9.
    private void dropSlices(Block block, ItemLike slice) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        this.add(block, createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                LootItem.lootTableItem(slice)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 7.0F)))
                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
                        .apply(LimitCount.limitCount(IntRange.upperBound(9))))));
    }

    private LootTable.Builder createWildCropDrops(Block block, ItemLike seedsItem, ItemLike cropItem) {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        return this.applyExplosionDecay(
                block,
                LootTable.lootTable()
                        // When using Silk Touch, drop the actual block.
                        .withPool(LootPool.lootPool()
                                .when(hasShearsOrSilkTouch())
                                .add(LootItem.lootTableItem(block))
                        )
                        // Else, drop the seeds item (including a Fortune bonus).
                        .withPool(LootPool.lootPool()
                                .when(doesNotHaveShearsOrSilkTouch())
                                .add(LootItem.lootTableItem(seedsItem)
                                        .apply(ApplyBonusCount.addUniformBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE))))
                        )
                        // Additionally, add a random chance to drop the grown crop item.
                        .withPool(LootPool.lootPool()
                                .when(AllOfCondition.allOf(doesNotHaveShearsOrSilkTouch(), LootItemRandomChanceCondition.randomChance(0.3f)))
                                .add(LootItem.lootTableItem(cropItem))
                        )
        );
    }

    /**
     * A pancake stack holds 1 to {@link PancakeBlock#MAX_TOTAL_SERVINGS} pancakes. Breaking one that
     * is exactly a crafted plate returns the placeable block; any other height returns the loose
     * pancakes plus the bowl, which previously went missing entirely.
     */
    private LootTable.Builder createPancakeDrops(Block block, ItemLike pancakeItem) {
        LootItemCondition.Builder isCraftedPlate = servingsIs(block, 0);

        LootTable.Builder lootTable = LootTable.lootTable()
                // An untouched plate drops the block itself, matching what the recipe produces.
                .withPool(LootPool.lootPool().when(isCraftedPlate).add(LootItem.lootTableItem(block)));

        for (int servings = 1; servings < PancakeBlock.MAX_TOTAL_SERVINGS; servings++) {
            lootTable.withPool(LootPool.lootPool()
                    .when(servingsIs(block, servings))
                    .add(LootItem.lootTableItem(pancakeItem)
                            .apply(SetItemCountFunction.setCount(
                                    ConstantValue.exactly(PancakeBlock.pancakesPresentFor(servings))))));
        }

        // The plate is only left over once the stack is no longer a whole crafted block.
        lootTable.withPool(LootPool.lootPool()
                .when(InvertedLootItemCondition.invert(isCraftedPlate))
                .add(LootItem.lootTableItem(Items.BOWL)));

        return this.applyExplosionDecay(block, lootTable);
    }

    private static LootItemCondition.Builder servingsIs(Block block, int servings) {
        return LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                .setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(PancakeBlock.SERVINGS, servings));
    }

    private LootTable.Builder createFoodBlockDrops(Block block, IntegerProperty servings, int defaultServings, ItemLike containerItem) {
        // Condition that checks if any servings have been taken.
        LootItemCondition.Builder noServingsTaken = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(block)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(servings, defaultServings));

        LootTable.Builder lootTable = this.applyExplosionDecay(
                block,
                LootTable.lootTable()
                        // If no servings have been taken yet, drop the block.
                        .withPool(LootPool.lootPool()
                                .when(noServingsTaken)
                                .add(LootItem.lootTableItem(block))
                        )

        );

        if (containerItem != null)
        {
            lootTable.withPool(LootPool.lootPool()
                            .when(InvertedLootItemCondition.invert(noServingsTaken))
                            .add(LootItem.lootTableItem(containerItem)));
        }

        return lootTable;
    }

    private LootItemCondition.Builder hasShearsOrSilkTouch() {
        return HAS_SHEARS.or(this.hasSilkTouch());
    }

    private LootItemCondition.Builder doesNotHaveShearsOrSilkTouch() {
        return this.hasShearsOrSilkTouch().invert();
    }
}
