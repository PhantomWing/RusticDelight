package com.phantomwing.rusticdelight.item.custom;

import com.phantomwing.rusticdelight.RusticDelightConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.world.World;
import vectorwing.farmersdelight.common.item.DrinkableItem;

/**
 * A coffee drink. Drinking one counts as rest, as waking up from a bed does,
 * so phantoms leave a player who keeps drinking coffee alone, unless the config turns it off.
 */
public class CoffeeItem extends DrinkableItem
{
    public CoffeeItem(Item.Settings settings, boolean hasCustomTooltip) {
        super(settings, true, hasCustomTooltip);
    }

    @Override
    public void affectConsumer(ItemStack stack, World level, LivingEntity consumer) {
        if (consumer instanceof ServerPlayerEntity player && RusticDelightConfig.get().coffee_keeps_phantoms_away) {
            player.resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST));
        }
    }
}
