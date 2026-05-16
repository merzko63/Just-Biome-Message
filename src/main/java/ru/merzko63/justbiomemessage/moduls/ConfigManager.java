package ru.merzko63.justbiomemessage.moduls;

import org.bukkit.ChatColor;
import org.bukkit.block.Biome;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {

    private final JavaPlugin plugin;
    private String messageFormat;
    private boolean onlyOnNewBiome;
    private boolean useTitle;
    private boolean showInCaves;
    private Map<Biome, String> customBiomeNames;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.customBiomeNames = new HashMap<>();
    }

    public void loadConfig() {
        plugin.saveDefaultConfig();
        plugin.reloadConfig();
        FileConfiguration config = plugin.getConfig();

        messageFormat = config.getString("message_format", "&aWelcome to &e%biome%");
        onlyOnNewBiome = config.getBoolean("only_on_new_biome", true);
        useTitle = config.getString("display_type", "title").equalsIgnoreCase("title");
        showInCaves = config.getBoolean("show_in_caves", true);

        customBiomeNames.clear();
        if (config.contains("biome_names")) {
            for (String key : config.getConfigurationSection("biome_names").getKeys(false)) {
                String value = config.getString("biome_names." + key);
                if (value != null) {
                    try {
                        Biome biome = Biome.valueOf(key.toUpperCase());
                        customBiomeNames.put(biome, value);
                    } catch (IllegalArgumentException e) {
                        plugin.getLogger().warning("Unknown biome: " + key);
                    }
                }
            }
        }
    }

    public String getMessageFormat() {
        return messageFormat;
    }

    public boolean isOnlyOnNewBiome() {
        return onlyOnNewBiome;
    }

    public boolean isUseTitle() {
        return useTitle;
    }

    public boolean isShowInCaves() {
        return showInCaves;
    }

    public String getBiomeDisplayName(Biome biome) {
        String custom = customBiomeNames.get(biome);
        if (custom != null) {
            return ChatColor.translateAlternateColorCodes('&', custom);
        }
        String name = biome.name().toLowerCase().replace('_', ' ');
        StringBuilder result = new StringBuilder();
        for (String word : name.split(" ")) {
            if (word.length() > 0) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1)).append(" ");
            }
        }
        return "&f" + result.toString().trim();
    }
}