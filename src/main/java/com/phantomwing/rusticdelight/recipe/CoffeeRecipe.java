package com.phantomwing.rusticdelight.recipe;

import com.mojang.serialization.MapCodec;
import com.phantomwing.rusticdelight.item.custom.CoffeeItem;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * A shapeless recipe that makes one coffee from another. The coffee going in keeps its bottle, since the coffee
 * coming out is poured into it; a plain shapeless recipe would hand that bottle back as well, making one from nothing.
 * The other ingredients' containers, a milk bottle's or a honey bottle's, still come back.
 */
public class CoffeeRecipe extends ShapelessRecipe {
    public static final RecipeSerializer<ShapelessRecipe> SERIALIZER = new RecipeSerializer<>() {
        private final MapCodec<ShapelessRecipe> codec =
                RecipeSerializer.SHAPELESS_RECIPE.codec().xmap(CoffeeRecipe::new, recipe -> recipe);
        private final StreamCodec<RegistryFriendlyByteBuf, ShapelessRecipe> streamCodec =
                RecipeSerializer.SHAPELESS_RECIPE.streamCodec().map(CoffeeRecipe::new, recipe -> recipe);

        @Override
        public MapCodec<ShapelessRecipe> codec() {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ShapelessRecipe> streamCodec() {
            return streamCodec;
        }
    };

    public CoffeeRecipe(ShapelessRecipe recipe) {
        super(recipe.group(), recipe.category(), recipe.result, recipe.ingredients);
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(input);
        for (int slot = 0; slot < remaining.size(); slot++) {
            if (input.getItem(slot).getItem() instanceof CoffeeItem) {
                remaining.set(slot, ItemStack.EMPTY);
            }
        }
        return remaining;
    }

    @Override
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return SERIALIZER;
    }
}
