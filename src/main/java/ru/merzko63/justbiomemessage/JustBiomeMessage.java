package ru.merzko63.justbiomemessage;

import org.bukkit.plugin.java.JavaPlugin;
import ru.merzko63.justbiomemessage.command.ReloadCommand;
import ru.merzko63.justbiomemessage.moduls.BiomeListener;
import ru.merzko63.justbiomemessage.moduls.ConfigManager;

public final class JustBiomeMessage extends JavaPlugin {

    private static JustBiomeMessage instance;
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;
        configManager = new ConfigManager(this);
        configManager.loadConfig();

        getServer().getPluginManager().registerEvents(new BiomeListener(this), this);
        if (getCommand("justbiomemessage") != null) {
            getCommand("justbiomemessage").setExecutor(new ReloadCommand(this));
        }
        if (getCommand("jbm") != null) {
            getCommand("jbm").setExecutor(new ReloadCommand(this));
        }

        getLogger().info("JustBiomeMessage enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("JustBiomeMessage disabled!");
    }

    public static JustBiomeMessage getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }
    public void reload() {
        if (configManager != null) {
            configManager.loadConfig();
        }
        getLogger().info("Configuration reloaded!");
    }
}