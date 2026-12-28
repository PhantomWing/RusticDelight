package com.phantomwing.rusticdelight.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Iterator;

public class ChocolateCoffeeItem extends CoffeeItem
{
    public ChocolateCoffeeItem(Item.Settings settings) {
        super(settings, true);
    }

    @Override
    public void affectConsumer(ItemStack stack, World level, LivingEntity consumer) {
        super.affectConsumer(stack, level, consumer);

        Iterator<StatusEffectInstance> itr = consumer.getStatusEffects().iterator();
        ArrayList<StatusEffect> compatibleEffects = new ArrayList<>();

        while (itr.hasNext()) {
            StatusEffectInstance effect = itr.next();
            if (effect.getEffectType().getCategory().equals(StatusEffectCategory.HARMFUL) && effect.isCurativeItem(new ItemStack(Items.MILK_BUCKET))) {
                compatibleEffects.add(effect.getEffectType());
            }
        }

        if (!compatibleEffects.isEmpty()) {
            StatusEffectInstance selectedEffect = consumer.getStatusEffect(compatibleEffects.get(level.random.nextInt(compatibleEffects.size())));
            if (selectedEffect != null) {
                consumer.removeStatusEffect(selectedEffect.getEffectType());
            }
        }
    }
}