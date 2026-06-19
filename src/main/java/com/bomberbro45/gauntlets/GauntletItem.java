package com.bomberbro45.gauntlets;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public class GauntletItem extends Item {
    private final GauntletType type;

    public GauntletItem(Item.Properties properties, GauntletType type) {
        super(properties.stacksTo(1));
        this.type = type;
    }

    public GauntletType getGauntletType() {
        return type;
    }

    public float getDamageBoost(ItemStack itemStack) {
        float baseDamage = type.getDamageBoost();
        
        // Apply Sharpness enchantment
        int sharpness = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.BLOCK_EFFICIENCY, itemStack);
        baseDamage += sharpness * 0.5f;
        
        return baseDamage;
    }

    public float getKnockback(ItemStack itemStack) {
        float baseKnockback = type.getKnockbackMultiplier();
        
        // Apply Knockback enchantment
        int knockbackLevel = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.BLOCK_EFFICIENCY, itemStack);
        baseKnockback += knockbackLevel * 0.1f;
        
        return baseKnockback;
    }

    public int getMaxDurability() {
        return type.getMaxDurability();
    }

    public void damageGauntlet(ItemStack itemStack, Player player) {
        itemStack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(p.getUsedItemHand()));
    }

    /**
     * Better Combat integration: Returns the attack speed for Better Combat system
     * Gauntlets are fast but light weapons
     */
    public float getBetterCombatAttackSpeed() {
        // Gauntlets are faster than swords - ranging from 1.6 to 2.0
        return 1.0f + (type.getDamageBoost() / 5.0f);
    }

    /**
     * Better Combat integration: Returns the attack range for Better Combat system
     * Gauntlets have shorter range but fast attacks
     */
    public float getBetterCombatRange() {
        return 3.5f; // Standard gauntlet range
    }
}
