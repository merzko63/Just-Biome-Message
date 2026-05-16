package ru.merzko63.justbiomemessage.moduls;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import ru.merzko63.justbiomemessage.JustBiomeMessage;

public class MessageSender {

    public static void sendBiomeMessage(Player player, String biomeName, boolean useTitle) {
        String rawMsg = JustBiomeMessage.getInstance().getConfigManager().getMessageFormat();
        String msg = rawMsg.replace("%biome%", biomeName);
        msg = ChatColor.translateAlternateColorCodes('&', msg);

        if (useTitle) {
            player.sendTitle(msg, "", 10, 40, 10);
        } else {
            sendActionBar(player, msg);
        }
    }

    private static void sendActionBar(Player player, String message) {
        try {
            player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(message));
        } catch (Exception e) {
            player.sendMessage(message);
        }
    }
}