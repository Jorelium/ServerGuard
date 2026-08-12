package com.serverguard.listeners;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.plugin.Plugin;

public final class PearlListener implements Listener {

    private final Plugin plugin;

    public PearlListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onPearlThrow(ProjectileLaunchEvent event) {
        if (event.getEntityType() != EntityType.ENDER_PEARL) {
            return;
        }
        if (!(event.getEntity().getShooter() instanceof Player player)) {
            return;
        }
        int cooldownSeconds = plugin.getConfig().getInt("ender-pearl.cooldown-seconds", 0);
        if (cooldownSeconds <= 0) {
            return;
        }
        int cooldownTicks = cooldownSeconds * 20;
        plugin.getServer().getScheduler().runTaskLater(plugin,
                () -> player.setCooldown(Material.ENDER_PEARL, cooldownTicks), 1L);
    }
}
