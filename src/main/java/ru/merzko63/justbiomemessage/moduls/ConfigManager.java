package ru.merzko63.justbiomemessage.moduls;

import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.block.Biome;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Locale;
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
        if (config.contains("biome_names") && config.getConfigurationSection("biome_names") != null) {
            for (String key : config.getConfigurationSection("biome_names").getKeys(false)) {
                String value = config.getString("biome_names." + key);
                if (value == null) continue;

                NamespacedKey nk = NamespacedKey.minecraft(key.toLowerCase(Locale.ROOT));
                Biome biome = Registry.BIOME.get(nk);
                if (biome != null) {
                    customBiomeNames.put(biome, value);
                } else {
                    plugin.getLogger().warning("Unknown biome in config: " + key);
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

        NamespacedKey key = biome.getKey();
        String name = (key != null ? key.getKey() : biome.name().toLowerCase(Locale.ROOT))
                .replace('_', ' ');

        StringBuilder result = new StringBuilder();
        for (String word : name.split(" ")) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1)).append(' ');
            }
        }
        return "&f" + result.toString().trim();
    }
}