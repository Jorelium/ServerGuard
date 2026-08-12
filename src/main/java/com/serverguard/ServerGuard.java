package com.serverguard;

import com.serverguard.listeners.CrystalListener;
import com.serverguard.listeners.FeaturesListener;
import com.serverguard.listeners.MaceListener;
import com.serverguard.listeners.PearlListener;
import com.serverguard.listeners.PortalListener;
import com.serverguard.listeners.VillagerTradeListener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class ServerGuard extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        PluginManager pluginManager = getServer().getPluginManager();
        pluginManager.registerEvents(new CrystalListener(this), this);
        pluginManager.registerEvents(new MaceListener(this), this);
        pluginManager.registerEvents(new VillagerTradeListener(this), this);
        pluginManager.registerEvents(new PearlListener(this), this);
        pluginManager.registerEvents(new FeaturesListener(this), this);
        pluginManager.registerEvents(new PortalListener(this), this);

        ServerGuardCommand command = new ServerGuardCommand(this);
        getCommand("serverguard").setExecutor(command);
        getCommand("serverguard").setTabCompleter(command);
        getLogger().info("ServerGuard enabled.");
    }
}
