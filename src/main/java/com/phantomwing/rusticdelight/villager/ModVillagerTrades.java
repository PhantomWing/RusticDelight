package com.phantomwing.rusticdelight.villager;

import com.phantomwing.rusticdelight.RusticDelightConfig;
import com.phantomwing.rusticdelight.item.ItemFamily;
import com.phantomwing.rusticdelight.item.ModItems;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;

public class ModVillagerTrades {
    public static float PRICE_MULTIPLIER = 0.05f;

    public static void registerVillagerTrades() {
        if (!RusticDelightConfig.getBooleanConfigurationValue(RusticDelightConfig.ENABLE_VILLAGER_TRADES_ID)) {
            return;
        }

        // Farmer level 1
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 1,
                factories -> {
                    if (ItemFamily.COTTON.isEnabled()) {
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(ModItems.COTTON_BOLL, 24),
                                new ItemStack(Items.EMERALD, 1),
                                16, 2, PRICE_MULTIPLIER
                        )));
                    }

                    if (ItemFamily.BELL_PEPPER.isEnabled()) {
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(ModItems.BELL_PEPPER_RED, 24),
                                new ItemStack(Items.EMERALD, 1),
                                16, 2, PRICE_MULTIPLIER
                        )));
                    }

                    if (ItemFamily.COFFEE.isEnabled()) {
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(ModItems.COFFEE_BEANS, 26),
                                new ItemStack(Items.EMERALD, 1),
                                16, 2, PRICE_MULTIPLIER
                        )));
                    }
                }
        );

        // Farmer level 5 (Master)
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 5,
                factories -> {
                    if (ItemFamily.COFFEE.isEnabled()) {
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(Items.EMERALD, 3),
                                new ItemStack(ModItems.GOLDEN_COFFEE_BEANS, 3),
                                12, 30, PRICE_MULTIPLIER
                        )));
                    }
                }
        );

        // Fisherman level 1
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FISHERMAN, 1,
                factories -> {
                    if (ItemFamily.CALAMARI.isEnabled()) {
                        // Emerald first, fish second: that is the slot order vanilla's ItemsAndEmeraldsToItems
                        // builds on 1.20.1, and the discount applies to the first slot. The newer branches
                        // put the fish first because Mojang swapped the order in 1.20.5.
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(Items.EMERALD, 1),
                                new ItemStack(ModItems.CALAMARI, 6),
                                new ItemStack(ModItems.COOKED_CALAMARI, 6),
                                16, 1, PRICE_MULTIPLIER
                        )));
                    }
                }
        );

        // Fisherman level 2
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FISHERMAN, 2,
                factories -> {
                    if (ItemFamily.CALAMARI.isEnabled()) {
                        factories.add(((entity, random) -> new MerchantOffer(
                                new ItemStack(ModItems.CALAMARI, 15),
                                new ItemStack(Items.EMERALD, 1),
                                16, 10, PRICE_MULTIPLIER
                        )));
                    }
                }
        );
    }

    public static void registerWanderingTraderTrades() {
        if (!RusticDelightConfig.getBooleanConfigurationValue(RusticDelightConfig.ENABLE_WANDERING_TRADER_TRADES_ID)) {
            return;
        }

        TradeOfferHelper.registerWanderingTraderOffers(1, factories -> {
            if (ItemFamily.COTTON.isEnabled()) {
                factories.add(((entity, random) -> new MerchantOffer(
                        new ItemStack(Items.EMERALD, 1),
                        new ItemStack(ModItems.COTTON_SEEDS, 1),
                        12, 2, PRICE_MULTIPLIER
                )));
            }

            if (ItemFamily.BELL_PEPPER.isEnabled()) {
                factories.add(((entity, random) -> new MerchantOffer(
                        new ItemStack(Items.EMERALD, 1),
                        new ItemStack(ModItems.BELL_PEPPER_SEEDS, 1),
                        12, 2, PRICE_MULTIPLIER
                )));
            }

            if (ItemFamily.COFFEE.isEnabled()) {
                factories.add(((entity, random) -> new MerchantOffer(
                        new ItemStack(Items.EMERALD, 1),
                        new ItemStack(ModItems.COFFEE_BEANS, 1),
                        12, 2, PRICE_MULTIPLIER
                )));
            }
        });

        // Pale and Dark bell pepper seeds are exotic - offered as rare wandering trader trades.
        TradeOfferHelper.registerWanderingTraderOffers(2, factories -> {
            if (ItemFamily.BELL_PEPPER.isEnabled()) {
                factories.add(((entity, random) -> new MerchantOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.PALE_BELL_PEPPER_SEEDS, 1),
                        3, 1, PRICE_MULTIPLIER
                )));

                factories.add(((entity, random) -> new MerchantOffer(
                        new ItemStack(Items.EMERALD, 5),
                        new ItemStack(ModItems.DARK_BELL_PEPPER_SEEDS, 1),
                        3, 1, PRICE_MULTIPLIER
                )));
            }
        });
    }

}
