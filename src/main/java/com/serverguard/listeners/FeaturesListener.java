package com.serverguard.listeners;

import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockSpreadEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerBedEnterEvent;
import org.bukkit.event.weather.ThunderChangeEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.event.world.PortalCreateEvent;
import org.bukkit.plugin.Plugin;

public final class FeaturesListener implements Listener {

    private final Plugin plugin;

    public FeaturesListener(Plugin plugin) {
        this.plugin = plugin;
    }

    private boolean disabled(String path) {
        return plugin.getConfig().getBoolean("features." + path + ".disabled", false);
    }

    @EventHandler(ignoreCancelled = true)
    public void onGlide(EntityToggleGlideEvent event) {
        if (disabled("elytra-flight")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onFireSpread(BlockSpreadEvent event) {
        if (disabled("fire-spread") && event.getSource().getType() == Material.FIRE) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlockBurn(BlockBurnEvent event) {
        if (disabled("fire-spread")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityChangeBlock(EntityChangeBlockEvent event) {
        if (!disabled("enderman-griefing")) {
            return;
        }
        EntityType type = event.getEntity().getType();
        if (type == EntityType.ENDERMAN || type == EntityType.WITHER || type == EntityType.ENDER_DRAGON) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onExplosionBlockDamage(EntityExplodeEvent event) {
        EntityType type = event.getEntityType();
        if (type == EntityType.CREEPER && disabled("creeper-block-damage")
                || type == EntityType.TNT && disabled("tnt-block-damage")) {
            event.blockList().clear();
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPhantomSpawn(EntitySpawnEvent event) {
        if (disabled("phantom-spawn") && event.getEntityType() == EntityType.PHANTOM) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onWeatherChange(WeatherChangeEvent event) {
        if (disabled("weather-change")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onThunderChange(ThunderChangeEvent event) {
        if (disabled("weather-change")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onBedEnter(PlayerBedEnterEvent event) {
        if (disabled("sleeping")) {
            event.setCancelled(true);
            event.getPlayer().sendMessage("\u00A7cSleeping is disabled on this server.");
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onHungerChange(FoodLevelChangeEvent event) {
        if (disabled("hunger")) {
            event.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onPortalCreate(PortalCreateEvent event) {
        if (disabled("portal-creation")) {
            event.setCancelled(true);
        }
    }
}
