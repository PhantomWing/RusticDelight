package com.phantomwing.rusticdelight.datagen;

import com.phantomwing.rusticdelight.block.ModBlocks;
import com.phantomwing.rusticdelight.tags.CommonTags;
import com.phantomwing.rusticdelight.tags.CompatibilityTags;
import com.phantomwing.rusticdelight.tags.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    private static final Block[] GIANT_BELL_PEPPERS = {
            ModBlocks.BELL_PEPPER_GREEN_BLOCK, ModBlocks.BELL_PEPPER_YELLOW_BLOCK, ModBlocks.BELL_PEPPER_RED_BLOCK,
            ModBlocks.BELL_PEPPER_ORANGE_BLOCK, ModBlocks.BELL_PEPPER_WHITE_BLOCK, ModBlocks.BELL_PEPPER_PINK_BLOCK,
            ModBlocks.BELL_PEPPER_BLUE_BLOCK, ModBlocks.BELL_PEPPER_PURPLE_BLOCK, ModBlocks.BELL_PEPPER_BLACK_BLOCK
    };
    private static final Block[] CHEESECAKES = {
            ModBlocks.SYRUP_CHEESECAKE, ModBlocks.CHERRY_BLOSSOM_CHEESECAKE, ModBlocks.COFFEE_CHEESECAKE, ModBlocks.FROZEN_CHEESECAKE
    };

    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        addMinecraftTags();
        addCommonTags();
        addCompatibilityTags();
        addModTags();
    }

    private void addModTags() {
        this.valueLookupBuilder(ModTags.Blocks.PANCAKES).add(
                ModBlocks.PANCAKES,
                ModBlocks.HONEY_PANCAKES,
                ModBlocks.CHOCOLATE_PANCAKES,
                ModBlocks.CHERRY_BLOSSOM_PANCAKES,
                ModBlocks.VEGETABLE_PANCAKES,
                ModBlocks.PUMPKIN_PANCAKES,
                ModBlocks.COFFEE_PANCAKES,
                ModBlocks.FROZEN_PANCAKES
        );
    }

    private void addMinecraftTags() {
        this.valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(
                        ModBlocks.COTTON_BOLL_CRATE,
                        ModBlocks.BELL_PEPPER_GREEN_CRATE,
                        ModBlocks.BELL_PEPPER_YELLOW_CRATE,
                        ModBlocks.BELL_PEPPER_RED_CRATE,
                        ModBlocks.BELL_PEPPER_ORANGE_CRATE,
                        ModBlocks.BELL_PEPPER_WHITE_CRATE,
                        ModBlocks.BELL_PEPPER_PINK_CRATE,
                        ModBlocks.BELL_PEPPER_BLUE_CRATE,
                        ModBlocks.BELL_PEPPER_PURPLE_CRATE,
                        ModBlocks.BELL_PEPPER_BLACK_CRATE,
                        ModBlocks.CALAMARI_CRATE,
                        ModBlocks.BELL_PEPPER_GREEN_BLOCK,
                        ModBlocks.BELL_PEPPER_YELLOW_BLOCK,
                        ModBlocks.BELL_PEPPER_RED_BLOCK,
                        ModBlocks.BELL_PEPPER_ORANGE_BLOCK,
                        ModBlocks.BELL_PEPPER_WHITE_BLOCK,
                        ModBlocks.BELL_PEPPER_PINK_BLOCK,
                        ModBlocks.BELL_PEPPER_BLUE_BLOCK,
                        ModBlocks.BELL_PEPPER_PURPLE_BLOCK,
                        ModBlocks.BELL_PEPPER_BLACK_BLOCK,
                        // Farmer's Delight's own feasts are axe-mineable.
                        ModBlocks.RICE_ROLL_ROYALE,
                        ModBlocks.BELL_PEPPER_MEDLEY,
                        ModBlocks.PALE_BELL_PEPPER_MEDLEY,
                        ModBlocks.DARK_BELL_PEPPER_MEDLEY
                );

        // Giant Bell Peppers are the Melon's counterpart, which vanilla lists in both.
        this.valueLookupBuilder(BlockTags.SWORD_EFFICIENT).add(GIANT_BELL_PEPPERS);
        this.valueLookupBuilder(BlockTags.ENDERMAN_HOLDABLE).add(GIANT_BELL_PEPPERS);

        this.valueLookupBuilder(BlockTags.SMALL_FLOWERS).add(
            ModBlocks.WILD_COTTON,
            ModBlocks.WILD_BELL_PEPPERS,
            ModBlocks.WILD_PALE_BELL_PEPPERS,
            ModBlocks.WILD_DARK_BELL_PEPPERS,
            ModBlocks.WILD_COFFEE
        );

        this.valueLookupBuilder(BlockTags.CROPS)
                .add(
                        ModBlocks.COTTON_CROP,
                        ModBlocks.BELL_PEPPER_CROP,
                        ModBlocks.PALE_BELL_PEPPER_CROP,
                        ModBlocks.DARK_BELL_PEPPER_CROP,
                        ModBlocks.COFFEE_CROP
                );

        // Without this, farmland with no water nearby turns to dirt under the crop, which then pops off.
        this.valueLookupBuilder(BlockTags.MAINTAINS_FARMLAND)
                .add(
                        ModBlocks.COTTON_CROP,
                        ModBlocks.BELL_PEPPER_CROP,
                        ModBlocks.PALE_BELL_PEPPER_CROP,
                        ModBlocks.DARK_BELL_PEPPER_CROP,
                        ModBlocks.COFFEE_CROP
                );
    }

    private void addCommonTags() {
        // Storage blocks
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_COTTON_SEEDS).add(
                ModBlocks.COTTON_SEEDS_BAG
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_COTTON).add(
                ModBlocks.COTTON_BOLL_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_SEEDS).add(
                ModBlocks.BELL_PEPPER_SEEDS_BAG
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_GREEN).add(
                ModBlocks.BELL_PEPPER_GREEN_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_YELLOW).add(
                ModBlocks.BELL_PEPPER_YELLOW_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_RED).add(
                ModBlocks.BELL_PEPPER_RED_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_PALE_BELL_PEPPER_SEEDS).add(
                ModBlocks.PALE_BELL_PEPPER_SEEDS_BAG
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_DARK_BELL_PEPPER_SEEDS).add(
                ModBlocks.DARK_BELL_PEPPER_SEEDS_BAG
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_ORANGE).add(
                ModBlocks.BELL_PEPPER_ORANGE_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_WHITE).add(
                ModBlocks.BELL_PEPPER_WHITE_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_PINK).add(
                ModBlocks.BELL_PEPPER_PINK_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_BLUE).add(
                ModBlocks.BELL_PEPPER_BLUE_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_PURPLE).add(
                ModBlocks.BELL_PEPPER_PURPLE_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_BLACK).add(
                ModBlocks.BELL_PEPPER_BLACK_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_CALAMARI).add(
                ModBlocks.CALAMARI_CRATE
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_COFFEE_BEANS).add(
                ModBlocks.COFFEE_BEANS_BAG
        );
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_ROASTED_COFFEE_BEANS).add(
                ModBlocks.ROASTED_COFFEE_BEANS_BAG
        );

        // Duplicate tags
        this.valueLookupBuilder(CommonTags.STORAGE_BLOCKS_COFFEE).add(
                ModBlocks.COFFEE_BEANS_BAG
        );

        // Main storage block tag
        this.valueLookupBuilder(ConventionalBlockTags.STORAGE_BLOCKS)
                .addTag(CommonTags.STORAGE_BLOCKS_COTTON_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_COTTON)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_GREEN)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_YELLOW)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_RED)
                .addTag(CommonTags.STORAGE_BLOCKS_PALE_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_DARK_BELL_PEPPER_SEEDS)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_ORANGE)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_WHITE)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_PINK)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_BLUE)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_PURPLE)
                .addTag(CommonTags.STORAGE_BLOCKS_BELL_PEPPER_BLACK)
                .addTag(CommonTags.STORAGE_BLOCKS_CALAMARI)
                .addTag(CommonTags.STORAGE_BLOCKS_COFFEE_BEANS)
                .addTag(CommonTags.STORAGE_BLOCKS_COFFEE)
                .addTag(CommonTags.STORAGE_BLOCKS_ROASTED_COFFEE_BEANS);
    }

    private void addCompatibilityTags() {
        // Farmers Delight
        this.valueLookupBuilder(vectorwing.farmersdelight.common.tag.ModTags.Blocks.WILD_CROPS).add(
                ModBlocks.WILD_COTTON,
                ModBlocks.WILD_BELL_PEPPERS,
                ModBlocks.WILD_PALE_BELL_PEPPERS,
                ModBlocks.WILD_DARK_BELL_PEPPERS,
                ModBlocks.WILD_COFFEE
        );
        this.valueLookupBuilder(vectorwing.farmersdelight.common.tag.ModTags.Blocks.PIES).add(CHEESECAKES);
        this.valueLookupBuilder(vectorwing.farmersdelight.common.tag.ModTags.Blocks.FEASTS).add(
                ModBlocks.RICE_ROLL_ROYALE,
                ModBlocks.BELL_PEPPER_MEDLEY,
                ModBlocks.PALE_BELL_PEPPER_MEDLEY,
                ModBlocks.DARK_BELL_PEPPER_MEDLEY
        );
        // Farmer's Delight's knives cut what it lists: the Melon, cakes, its pies and its Rice Bag.
        this.valueLookupBuilder(vectorwing.farmersdelight.common.tag.ModTags.Blocks.MINEABLE_WITH_KNIFE)
                .add(
                        ModBlocks.COTTON_SEEDS_BAG,
                        ModBlocks.BELL_PEPPER_SEEDS_BAG,
                        ModBlocks.PALE_BELL_PEPPER_SEEDS_BAG,
                        ModBlocks.DARK_BELL_PEPPER_SEEDS_BAG,
                        ModBlocks.COFFEE_BEANS_BAG,
                        ModBlocks.ROASTED_COFFEE_BEANS_BAG
                )
                .add(GIANT_BELL_PEPPERS)
                .add(CHEESECAKES)
                .addTag(ModTags.Blocks.PANCAKES);

        // Serene Seasons
        this.valueLookupBuilder(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS_BLOCK).add(
                ModBlocks.COTTON_CROP
        );
        this.valueLookupBuilder(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS_BLOCK).add(
                ModBlocks.COTTON_CROP,
                ModBlocks.BELL_PEPPER_CROP,
                ModBlocks.PALE_BELL_PEPPER_CROP,
                ModBlocks.DARK_BELL_PEPPER_CROP,
                ModBlocks.COFFEE_CROP
        );
        this.valueLookupBuilder(CompatibilityTags.SERENE_SEASONS_AUTUMN_CROPS_BLOCK).add(
                ModBlocks.BELL_PEPPER_CROP,
                ModBlocks.PALE_BELL_PEPPER_CROP,
                ModBlocks.DARK_BELL_PEPPER_CROP,
                ModBlocks.COFFEE_CROP
        );
    }
}
