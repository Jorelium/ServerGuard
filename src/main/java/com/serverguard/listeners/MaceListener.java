package com.serverguard.listeners;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.enchantment.PrepareItemEnchantEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.Map;

public final class MaceListener implements Listener {

    private final Plugin plugin;

    public MaceListener(Plugin plugin) {
        this.plugin = plugin;
    }

    private boolean enabled() {
        return plugin.getConfig().getBoolean("mace.no-enchant", false);
    }

    @EventHandler(ignoreCancelled = true)
    public void onPrepareEnchant(PrepareItemEnchantEvent event) {
        if (enabled() && event.getItem().getType() == Material.MACE) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onEnchant(EnchantItemEvent event) {
        if (enabled() && event.getItem().getType() == Material.MACE) {
            event.setCancelled(true);
            event.getEnchanter().sendMessage("\u00A7cMaces cannot be enchanted on this server.");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onAnvil(PrepareAnvilEvent event) {
        if (!enabled()) {
            return;
        }
        ItemStack first = event.getInventory().getFirstItem();
        ItemStack result = event.getResult();
        if (first == null || first.getType() != Material.MACE || result == null) {
            return;
        }
        Map<Enchantment, Integer> before = first.getEnchantments();
        for (Map.Entry<Enchantment, Integer> entry : result.getEnchantments().entrySet()) {
            Integer previousLevel = before.get(entry.getKey());
            if (previousLevel == null || entry.getValue() > previousLevel) {
                event.setResult(null);
                return;
            }
        }
    }
}
