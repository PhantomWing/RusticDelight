package com.phantomwing.rusticdelight.compat;

import com.phantomwing.rusticdelight.item.ModItems;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import net.minecraft.world.item.Item;

import java.util.Set;

/** Hides the content a player turned off, which EMI still listed though its recipes were gone. */
@EmiEntrypoint
@SuppressWarnings("unused")
public class EMIPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        Set<Item> disabled = Set.copyOf(ModItems.disabledItems());
        if (!disabled.isEmpty()) {
            registry.removeEmiStacks(stack -> disabled.contains(stack.getItemStack().getItem()));
        }
    }
}
