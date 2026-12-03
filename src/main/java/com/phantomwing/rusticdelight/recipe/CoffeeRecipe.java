package com.phantomwing.rusticdelight.recipe;

import com.mojang.serialization.MapCodec;
import com.phantomwing.rusticdelight.item.custom.CoffeeItem;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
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
    public static final RecipeSerializer<CoffeeRecipe> SERIALIZER = new RecipeSerializer<>() {
        private final MapCodec<CoffeeRecipe> codec =
                RecipeSerializer.SHAPELESS_RECIPE.codec().xmap(CoffeeRecipe::new, recipe -> recipe);
        private final StreamCodec<RegistryFriendlyByteBuf, CoffeeRecipe> streamCodec =
                RecipeSerializer.SHAPELESS_RECIPE.streamCodec().map(CoffeeRecipe::new, recipe -> recipe);

        @Override
        public MapCodec<CoffeeRecipe> codec() {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CoffeeRecipe> streamCodec() {
            return streamCodec;
        }
    };

    public CoffeeRecipe(ShapelessRecipe recipe) {
        super(recipe.getGroup(), recipe.category(), recipe.getResultItem(RegistryAccess.EMPTY), recipe.getIngredients());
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
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}
