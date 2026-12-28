package com.phantomwing.rusticdelight.item.custom;

import com.phantomwing.rusticdelight.RusticDelightConfig;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

/**
 * A coffee drink. Drinking one counts as rest, as waking up from a bed does,
 * so phantoms leave a player who keeps drinking coffee alone, unless the config turns it off.
 */
public class CoffeeItem extends ConsumableItem
{
    public CoffeeItem(Item.Properties properties, boolean hasCustomTooltip) {
        super(properties, true, hasCustomTooltip);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        if (consumer instanceof ServerPlayer player && RusticDelightConfig.get().coffee_keeps_phantoms_away) {
            player.resetStat(Stats.CUSTOM.get(Stats.TIME_SINCE_REST));
        }
    }
}
