package com.phantomwing.rusticdelight.item.custom;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

/**
 * A cold coffee, drunk in half the time of the hot ones. Farmer's Delight's drinks always take 32 ticks, whatever
 * their food's own eating time says.
 */
public class IcedCoffeeItem extends CoffeeItem
{
    public IcedCoffeeItem(Item.Settings settings) {
        super(settings, false);
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return 16;
    }
}
