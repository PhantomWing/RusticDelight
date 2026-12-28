package com.phantomwing.rusticdelight.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * A cold coffee, drunk in half the time of the hot ones. Farmer's Delight's drinks always take 32 ticks, whatever
 * their food's own eating time says.
 */
public class IcedCoffeeItem extends CoffeeItem
{
    public IcedCoffeeItem(Item.Properties properties) {
        super(properties, false);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 16;
    }
}
