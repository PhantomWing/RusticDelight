package com.phantomwing.rusticdelight.gametest;

import com.phantomwing.rusticdelight.item.ItemFamily;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public final class ContentToggleGameTest {
    private ContentToggleGameTest() {
    }

    /**
     * JEI and EMI list what the creative tabs show, so content a player turned off must be in none of them,
     * the mod's own or another's.
     */
    public static void disabledContentIsInNoCreativeTab(GameTestHelper helper) {
        List<ForgeConfigSpec.BooleanValue> toggles = TestCompat.contentToggles();
        List<Boolean> before = new ArrayList<>();
        toggles.forEach(toggle -> before.add(toggle.get()));
        List<String> shown = new ArrayList<>();
        try {
            toggles.forEach(toggle -> toggle.set(false));
            Map<Item, ItemFamily[]> families = TestCompat.familiesOfItems();
            TestCompat.creativeTabContents(helper.getLevel()).forEach((tab, stacks) -> {
                TreeSet<String> ids = new TreeSet<>();
                for (ItemStack stack : stacks) {
                    ItemFamily[] of = families.get(stack.getItem());
                    if (of != null && !allEnabled(of)) {
                        ids.add(BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath());
                    }
                }
                if (!ids.isEmpty()) {
                    shown.add(tab + ": " + String.join(", ", ids));
                }
            });
        } finally {
            for (int i = 0; i < toggles.size(); i++) {
                toggles.get(i).set(before.get(i));
            }
        }
        helper.assertTrue(shown.isEmpty(), "Turned-off content still in a creative tab - " + String.join("; ", shown));
        helper.succeed();
    }

    private static boolean allEnabled(ItemFamily[] families) {
        for (ItemFamily family : families) {
            if (!family.isEnabled()) {
                return false;
            }
        }
        return true;
    }
}
