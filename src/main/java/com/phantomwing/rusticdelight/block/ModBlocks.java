package com.phantomwing.rusticdelight.block;

import com.phantomwing.rusticdelight.RusticDelight;
import com.phantomwing.rusticdelight.block.custom.*;
import com.phantomwing.rusticdelight.item.ModItems;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.List;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RusticDelight.MOD_ID);

    // Seed bags
    public static final DeferredBlock<Block> COTTON_SEEDS_BAG = BLOCKS.register("cotton_seeds_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final DeferredBlock<Block> BELL_PEPPER_SEEDS_BAG = BLOCKS.register("bell_pepper_seeds_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final DeferredBlock<Block> PALE_BELL_PEPPER_SEEDS_BAG = BLOCKS.register("pale_bell_pepper_seeds_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final DeferredBlock<Block> DARK_BELL_PEPPER_SEEDS_BAG = BLOCKS.register("dark_bell_pepper_seeds_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final DeferredBlock<Block> COFFEE_BEANS_BAG = BLOCKS.register("coffee_beans_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));
    public static final DeferredBlock<Block> ROASTED_COFFEE_BEANS_BAG = BLOCKS.register("roasted_coffee_beans_bag",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.WHITE_WOOL)));

    // Crop crates
    public static final DeferredBlock<Block> COTTON_BOLL_CRATE = BLOCKS.register("cotton_boll_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_GREEN_CRATE = BLOCKS.register("bell_pepper_green_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_YELLOW_CRATE = BLOCKS.register("bell_pepper_yellow_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_RED_CRATE = BLOCKS.register("bell_pepper_red_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_ORANGE_CRATE = BLOCKS.register("bell_pepper_orange_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_WHITE_CRATE = BLOCKS.register("bell_pepper_white_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_PINK_CRATE = BLOCKS.register("bell_pepper_pink_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_BLUE_CRATE = BLOCKS.register("bell_pepper_blue_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_PURPLE_CRATE = BLOCKS.register("bell_pepper_purple_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> BELL_PEPPER_BLACK_CRATE = BLOCKS.register("bell_pepper_black_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> CALAMARI_CRATE = BLOCKS.register("calamari_crate",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(SoundType.WOOD)));

    // Bell pepper blocks (9 slices, reversible)
    public static final DeferredBlock<Block> BELL_PEPPER_GREEN_BLOCK = BLOCKS.register("bell_pepper_green_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_YELLOW_BLOCK = BLOCKS.register("bell_pepper_yellow_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_RED_BLOCK = BLOCKS.register("bell_pepper_red_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_ORANGE_BLOCK = BLOCKS.register("bell_pepper_orange_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_WHITE_BLOCK = BLOCKS.register("bell_pepper_white_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_PINK_BLOCK = BLOCKS.register("bell_pepper_pink_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_BLUE_BLOCK = BLOCKS.register("bell_pepper_blue_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_PURPLE_BLOCK = BLOCKS.register("bell_pepper_purple_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));
    public static final DeferredBlock<Block> BELL_PEPPER_BLACK_BLOCK = BLOCKS.register("bell_pepper_black_block",
            () -> new Block(Block.Properties.ofFullCopy(Blocks.MELON)));

    // Edible blocks
    public static final DeferredBlock<Block> SYRUP_CHEESECAKE = BLOCKS.register("syrup_cheesecake",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.SYRUP_CHEESECAKE_SLICE));
    public static final DeferredBlock<Block> CHERRY_BLOSSOM_CHEESECAKE = BLOCKS.register("cherry_blossom_cheesecake",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.CHERRY_BLOSSOM_CHEESECAKE_SLICE));
    public static final DeferredBlock<Block> COFFEE_CHEESECAKE = BLOCKS.register("coffee_cheesecake",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.COFFEE_CHEESECAKE_SLICE));
    public static final DeferredBlock<Block> FROZEN_CHEESECAKE = BLOCKS.register("frozen_cheesecake",
            () -> new PieBlock(Block.Properties.ofFullCopy(Blocks.CAKE), ModItems.FROZEN_CHEESECAKE_SLICE));
    public static final DeferredBlock<Block> PANCAKES = BLOCKS.register("pancakes",
            () -> new PancakeBlock(ModItems.PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> HONEY_PANCAKES = BLOCKS.register("honey_pancakes",
            () -> new PancakeBlock(ModItems.HONEY_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> CHOCOLATE_PANCAKES = BLOCKS.register("chocolate_pancakes",
            () -> new PancakeBlock(ModItems.CHOCOLATE_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> CHERRY_BLOSSOM_PANCAKES = BLOCKS.register("cherry_blossom_pancakes",
            () -> new PancakeBlock(ModItems.CHERRY_BLOSSOM_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> VEGETABLE_PANCAKES = BLOCKS.register("vegetable_pancakes",
            () -> new PancakeBlock(ModItems.VEGETABLE_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> PUMPKIN_PANCAKES = BLOCKS.register("pumpkin_pancakes",
            () -> new PancakeBlock(ModItems.PUMPKIN_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> COFFEE_PANCAKES = BLOCKS.register("coffee_pancakes",
            () -> new PancakeBlock(ModItems.COFFEE_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));
    public static final DeferredBlock<Block> FROZEN_PANCAKES = BLOCKS.register("frozen_pancakes",
            () -> new PancakeBlock(ModItems.FROZEN_PANCAKE, Block.Properties.ofFullCopy(Blocks.CAKE).sound(SoundType.WOOD)));

    // Feasts
    public static final DeferredBlock<Block> RICE_ROLL_ROYALE = BLOCKS.register("rice_roll_royale",
            () -> new RiceRollRoyaleBlock(Block.Properties.ofFullCopy(Blocks.CAKE)));
    // Serving lists are ordered [back-left, back-right, front] to match the stage models.
    public static final DeferredBlock<Block> BELL_PEPPER_MEDLEY = BLOCKS.register("bell_pepper_medley",
            () -> new BellPepperMedleyBlock(Block.Properties.ofFullCopy(Blocks.CAKE), List.of(
                    ModItems.STUFFED_BELL_PEPPER_GREEN, ModItems.STUFFED_BELL_PEPPER_YELLOW, ModItems.STUFFED_BELL_PEPPER_RED)));
    public static final DeferredBlock<Block> PALE_BELL_PEPPER_MEDLEY = BLOCKS.register("pale_bell_pepper_medley",
            () -> new BellPepperMedleyBlock(Block.Properties.ofFullCopy(Blocks.CAKE), List.of(
                    ModItems.STUFFED_BELL_PEPPER_ORANGE, ModItems.STUFFED_BELL_PEPPER_WHITE, ModItems.STUFFED_BELL_PEPPER_PINK)));
    public static final DeferredBlock<Block> DARK_BELL_PEPPER_MEDLEY = BLOCKS.register("dark_bell_pepper_medley",
            () -> new BellPepperMedleyBlock(Block.Properties.ofFullCopy(Blocks.CAKE), List.of(
                    ModItems.STUFFED_BELL_PEPPER_BLUE, ModItems.STUFFED_BELL_PEPPER_PURPLE, ModItems.STUFFED_BELL_PEPPER_BLACK)));

    // Wild crops
    public static final DeferredBlock<Block> WILD_COTTON = BLOCKS.register("wild_cotton",
            () -> new ModWildCropBlock(MobEffects.WEAVING, 12, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    public static final DeferredBlock<Block> WILD_BELL_PEPPERS = BLOCKS.register("wild_bell_peppers",
            () -> new ModWildCropBlock(MobEffects.FIRE_RESISTANCE, 10, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    public static final DeferredBlock<Block> WILD_PALE_BELL_PEPPERS = BLOCKS.register("wild_pale_bell_peppers",
            () -> new ModWildCropBlock(MobEffects.NIGHT_VISION, 10, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    public static final DeferredBlock<Block> WILD_DARK_BELL_PEPPERS = BLOCKS.register("wild_dark_bell_peppers",
            () -> new ModWildCropBlock(MobEffects.INVISIBILITY, 10, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));
    public static final DeferredBlock<Block> WILD_COFFEE = BLOCKS.register("wild_coffee",
            () -> new ModWildCropBlock(MobEffects.MOVEMENT_SPEED, 10, Block.Properties.ofFullCopy(Blocks.TALL_GRASS)));

    // Unobtainable blocks
    public static final DeferredBlock<Block> COTTON_CROP = BLOCKS.register("cotton",
            () -> new CottonCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> BELL_PEPPER_CROP = BLOCKS.register("bell_peppers",
            () -> new BellPepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS).noOcclusion().noCollission(), ModItems.BELL_PEPPER_SEEDS));
    public static final DeferredBlock<Block> PALE_BELL_PEPPER_CROP = BLOCKS.register("pale_bell_peppers",
            () -> new BellPepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS).noOcclusion().noCollission(), ModItems.PALE_BELL_PEPPER_SEEDS));
    public static final DeferredBlock<Block> DARK_BELL_PEPPER_CROP = BLOCKS.register("dark_bell_peppers",
            () -> new BellPepperCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS).noOcclusion().noCollission(), ModItems.DARK_BELL_PEPPER_SEEDS));
    public static final DeferredBlock<Block> COFFEE_CROP = BLOCKS.register("coffee",
            () -> new CoffeeCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CARROTS).noOcclusion().noCollission()));

    public static final DeferredBlock<Block> POTTED_WILD_COTTON = BLOCKS.register("potted_wild_cotton",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.WILD_COTTON, Block.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_WILD_BELL_PEPPERS = BLOCKS.register("potted_wild_bell_peppers",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.WILD_BELL_PEPPERS, Block.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_WILD_PALE_BELL_PEPPERS = BLOCKS.register("potted_wild_pale_bell_peppers",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.WILD_PALE_BELL_PEPPERS, Block.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_WILD_DARK_BELL_PEPPERS = BLOCKS.register("potted_wild_dark_bell_peppers",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.WILD_DARK_BELL_PEPPERS, Block.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion()));
    public static final DeferredBlock<Block> POTTED_WILD_COFFEE = BLOCKS.register("potted_wild_coffee",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.WILD_COFFEE, Block.Properties.ofFullCopy(Blocks.POTTED_ALLIUM).noOcclusion()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
