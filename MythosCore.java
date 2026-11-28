package com.mythos.core;

import com.mythos.core.storage.PlayerStorage;
import com.mythos.core.profile.ProfileManager;
import com.mythos.core.commands.MythosCommand;
import com.mythos.core.commands.StatsCommand;
import com.mythos.core.listeners.PlayerListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class MythosCore extends JavaPlugin {
    private PlayerStorage storage;
    private ProfileManager profiles;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        storage = new PlayerStorage(this);
        try {
            storage.initialize();
        } catch (Exception e) {
            getLogger().severe("Failed to initialize SQLite: " + e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        profiles = new ProfileManager(this, storage);
        getServer().getPluginManager().registerEvents(new PlayerListener(profiles), this);
        MythosCommand mythos = new MythosCommand(this, profiles);
        getCommand("mythos").setExecutor(mythos);
        getCommand("mythos").setTabCompleter(mythos);
        StatsCommand stats = new StatsCommand(this, profiles);
        getCommand("stats").setExecutor(stats);
        getCommand("stats").setTabCompleter(stats);
        getLogger().info("MythosCore V1.0 enabled.");
    }

    @Override
    public void onDisable() {
        if (profiles != null) profiles.saveAll();
        if (storage != null) storage.close();
    }

    public ProfileManager getProfiles() { return profiles; }
}
