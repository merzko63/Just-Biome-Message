package ru.merzko63.justbiomemessage.command;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.merzko63.justbiomemessage.*;

public class ReloadCommand implements CommandExecutor {

    private final JustBiomeMessage plugin;

    public ReloadCommand(JustBiomeMessage plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("justbiomemessage.reload")) {
                sender.sendMessage("§cYou don't have permission!");
                return true;
            }

            plugin.reload();
            sender.sendMessage("§aJustBiomeMessage config reloaded!");
            return true;
        }

        sender.sendMessage("§aUsage: /" + label + " reload");
        return true;
    }
}