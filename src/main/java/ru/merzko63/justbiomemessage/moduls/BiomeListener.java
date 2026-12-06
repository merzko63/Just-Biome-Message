package ru.merzko63.justbiomemessage.moduls;

import org.bukkit.Location;
import org.bukkit.Registry;
import org.bukkit.block.Biome;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import ru.merzko63.justbiomemessage.JustBiomeMessage;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BiomeListener implements Listener {

    private final JustBiomeMessage plugin;
    private final Map<UUID, Biome> lastBiomeMap = new HashMap<>();

    public BiomeListener(JustBiomeMessage plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Location from = event.getFrom();
        Location to = event.getTo();

        if (to == null) return;

        if (from.getBlockX() == to.getBlockX()
                && from.getBlockY() == to.getBlockY()
                && from.getBlockZ() == to.getBlockZ()) return;

        Biome currentBiome = to.getBlock().getBiome();
        boolean isCave = isCaveBiome(currentBiome);

        if (isCave && !plugin.getConfigManager().isShowInCaves()) return;

        UUID uuid = player.getUniqueId();
        Biome lastBiome = lastBiomeMap.get(uuid);

        if (plugin.getConfigManager().isOnlyOnNewBiome()) {
            if (lastBiome != null && lastBiome.equals(currentBiome)) return;
        }

        lastBiomeMap.put(uuid, currentBiome);

        String biomeName = plugin.getConfigManager().getBiomeDisplayName(currentBiome);
        MessageSender.sendBiomeMessage(player, biomeName, plugin.getConfigManager().isUseTitle());
    }

    private boolean isCaveBiome(Biome biome) {
        var key = biome.getKey();
        if (key == null) return false;
        String name = key.getKey();
        return name.equals("dripstone_caves")
                || name.equals("lush_caves")
                || name.equals("deep_dark");
    }
}