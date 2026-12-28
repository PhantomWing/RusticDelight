package com.phantomwing.rusticdelight.recipe;

import com.google.gson.JsonObject;
import com.phantomwing.rusticdelight.item.custom.CoffeeItem;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.ShapelessRecipe;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

/**
 * A shapeless recipe that makes one coffee from another. The coffee going in keeps its bottle, since the coffee
 * coming out is poured into it; a plain shapeless recipe would hand that bottle back as well, making one from nothing.
 * The other ingredients' containers, a milk bottle's or a honey bottle's, still come back.
 */
public class CoffeeRecipe extends ShapelessRecipe {
    public static final RecipeSerializer<CoffeeRecipe> SERIALIZER = new RecipeSerializer<>() {
        @Override
        public CoffeeRecipe read(Identifier id, JsonObject json) {
            return new CoffeeRecipe(RecipeSerializer.SHAPELESS.read(id, json));
        }

        @Override
        public CoffeeRecipe read(Identifier id, PacketByteBuf buffer) {
            return new CoffeeRecipe(RecipeSerializer.SHAPELESS.read(id, buffer));
        }

        @Override
        public void write(PacketByteBuf buffer, CoffeeRecipe recipe) {
            RecipeSerializer.SHAPELESS.write(buffer, recipe);
        }
    };

    public CoffeeRecipe(ShapelessRecipe recipe) {
        super(recipe.getId(), recipe.getGroup(), recipe.getCategory(), recipe.getOutput(DynamicRegistryManager.EMPTY), recipe.getIngredients());
    }

    @Override
    public DefaultedList<ItemStack> getRemainder(RecipeInputInventory input) {
        DefaultedList<ItemStack> remaining = super.getRemainder(input);
        for (int slot = 0; slot < remaining.size(); slot++) {
            if (input.getStack(slot).getItem() instanceof CoffeeItem) {
                remaining.set(slot, ItemStack.EMPTY);
            }
        }
        return remaining;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}
