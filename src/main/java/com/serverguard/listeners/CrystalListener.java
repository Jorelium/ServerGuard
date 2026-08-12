package com.serverguard.listeners;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.plugin.Plugin;

public final class CrystalListener implements Listener {

    private final Plugin plugin;

    public CrystalListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onCrystalDamage(EntityDamageByEntityEvent event) {
        if (plugin.getConfig().getBoolean("crystal-pvp.disabled", false)
                && event.getDamager().getType() == EntityType.END_CRYSTAL) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onCrystalExplode(EntityExplodeEvent event) {
        if (plugin.getConfig().getBoolean("crystal-pvp.disabled", false)
                && event.getEntityType() == EntityType.END_CRYSTAL) {
            event.setCancelled(true);
        }
    }
}
