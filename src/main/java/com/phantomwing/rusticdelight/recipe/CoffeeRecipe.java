package com.phantomwing.rusticdelight.recipe;

import com.google.gson.JsonObject;
import com.phantomwing.rusticdelight.item.custom.CoffeeItem;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * A shapeless recipe that makes one coffee from another. The coffee going in keeps its bottle, since the coffee
 * coming out is poured into it; a plain shapeless recipe would hand that bottle back as well, making one from nothing.
 * The other ingredients' containers, a milk bottle's or a honey bottle's, still come back.
 */
public class CoffeeRecipe extends ShapelessRecipe {
    public static final RecipeSerializer<CoffeeRecipe> SERIALIZER = new RecipeSerializer<>() {
        @Override
        public CoffeeRecipe fromJson(ResourceLocation id, JsonObject json) {
            return new CoffeeRecipe(RecipeSerializer.SHAPELESS_RECIPE.fromJson(id, json));
        }

        @Override
        public CoffeeRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            return new CoffeeRecipe(RecipeSerializer.SHAPELESS_RECIPE.fromNetwork(id, buffer));
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, CoffeeRecipe recipe) {
            RecipeSerializer.SHAPELESS_RECIPE.toNetwork(buffer, recipe);
        }
    };

    public CoffeeRecipe(ShapelessRecipe recipe) {
        super(recipe.getId(), recipe.getGroup(), recipe.category(), recipe.getResultItem(RegistryAccess.EMPTY), recipe.getIngredients());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer input) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(input);
        for (int slot = 0; slot < remaining.size(); slot++) {
            if (input.getItem(slot).getItem() instanceof CoffeeItem) {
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
