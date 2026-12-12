package com.phantomwing.rusticdelight.gametest;

import com.phantomwing.rusticdelight.Configuration;
import com.phantomwing.rusticdelight.item.ItemFamily;
import com.phantomwing.rusticdelight.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The calls a test makes whose shape differs between Minecraft versions or modloaders, behind one signature, so
 * the test bodies copy across lines unchanged.
 */
public final class TestCompat {
    private TestCompat() {
    }

    /** Every option that turns a family of the mod's content off. */
    public static List<ForgeConfigSpec.BooleanValue> contentToggles() {
        return List.of(Configuration.SQUIDS_DROP_CALAMARI, Configuration.ENABLE_COTTON, Configuration.ENABLE_COFFEE,
                Configuration.ENABLE_BELL_PEPPERS, Configuration.ENABLE_POTATO_SLICES, Configuration.ENABLE_FRIED_FOODS,
                Configuration.ENABLE_CHERRY_BLOSSOM_FOODS, Configuration.ENABLE_PANCAKES, Configuration.ENABLE_SYRUP_FOODS);
    }

    /** Each item the mod puts in its tab, with the families that must all be enabled for it to show. */
    public static Map<Item, ItemFamily[]> familiesOfItems() {
        Map<Item, ItemFamily[]> families = new LinkedHashMap<>();
        ModItems.CREATIVE_TAB_ITEMS.forEach((item, of) -> families.put(item.get(), of));
        return families;
    }

    /** What each category tab shows and searches, built with the server's registries, as JEI and EMI list it. */
    public static Map<String, List<ItemStack>> creativeTabContents(ServerLevel level) {
        Map<String, List<ItemStack>> contents = new LinkedHashMap<>();
        CreativeModeTab.ItemDisplayParameters parameters =
                new CreativeModeTab.ItemDisplayParameters(level.enabledFeatures(), true, level.registryAccess());
        for (CreativeModeTab tab : CreativeModeTabs.allTabs()) {
            if (tab.getType() != CreativeModeTab.Type.CATEGORY) {
                continue;
            }
            tab.buildContents(parameters);
            List<ItemStack> stacks = new ArrayList<>(tab.getDisplayItems());
            Collection<ItemStack> searched = tab.getSearchTabDisplayItems();
            stacks.addAll(searched);
            contents.put(tab.getDisplayName().getString(), stacks);
        }
        return contents;
    }
}
