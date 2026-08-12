package com.serverguard.listeners;

import org.bukkit.entity.AbstractVillager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.plugin.Plugin;

public final class VillagerTradeListener implements Listener {

    private final Plugin plugin;

    public VillagerTradeListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onVillagerInteract(PlayerInteractEntityEvent event) {
        if (!plugin.getConfig().getBoolean("villager-trading.disabled", false)) {
            return;
        }
        if (!(event.getRightClicked() instanceof AbstractVillager)) {
            return;
        }
        event.setCancelled(true);
        if (event.getHand() == EquipmentSlot.HAND) {
            event.getPlayer().sendMessage("\u00A7cVillager trading is disabled on this server.");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onMerchantOpen(InventoryOpenEvent event) {
        if (!plugin.getConfig().getBoolean("villager-trading.disabled", false)) {
            return;
        }
        if (event.getInventory() instanceof MerchantInventory merchantInventory
                && merchantInventory.getMerchant() instanceof AbstractVillager) {
            event.setCancelled(true);
        }
    }
}
