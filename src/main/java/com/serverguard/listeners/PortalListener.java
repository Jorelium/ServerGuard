package com.serverguard.listeners;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerPortalEvent;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class PortalListener implements Listener {

    private static final long MESSAGE_INTERVAL_MS = 5000;

    private final Plugin plugin;
    private final Map<UUID, Long> lastMessageAt = new HashMap<>();

    public PortalListener(Plugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onPortalUse(PlayerPortalEvent event) {
        String configPath = switch (event.getCause()) {
            case END_PORTAL -> "end-dimension.disabled";
            case NETHER_PORTAL -> "nether-dimension.disabled";
            default -> null;
        };
        if (configPath == null || !plugin.getConfig().getBoolean(configPath, false)) {
            return;
        }
        event.setCancelled(true);
        sendThrottledMessage(event.getPlayer());
    }

    private void sendThrottledMessage(Player player) {
        long now = System.currentTimeMillis();
        if (now - lastMessageAt.getOrDefault(player.getUniqueId(), 0L) < MESSAGE_INTERVAL_MS) {
            return;
        }
        if (lastMessageAt.size() > 256) {
            lastMessageAt.entrySet().removeIf(entry -> now - entry.getValue() > MESSAGE_INTERVAL_MS);
        }
        lastMessageAt.put(player.getUniqueId(), now);
        player.sendMessage("\u00A7cThat dimension is disabled on this server.");
    }
}
