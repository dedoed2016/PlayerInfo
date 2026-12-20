package org.example.playerinfo;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Statistic;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;

public class PlayerInfoLegend implements CommandExecutor {

    private final JavaPlugin plugin;
    public PlayerInfoLegend(PlayerInfo plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        ConfigurationSection players = plugin.getConfig().getConfigurationSection("players");

        List<String> matchedPlayers = new ArrayList<>();

        if (players != null) {
            for (String nickname : players.getKeys(false)) {
                OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(nickname);
                if (!offlinePlayer.isBanned()) {
                    int playTime = offlinePlayer.getStatistic(Statistic.PLAY_ONE_MINUTE);

                    int days;
                    int hours;
                    int minutes;
                    int seconds;

                    if (playTime >= 20) {
                        if (playTime >= 1728000) {
                            matchedPlayers.add(nickname);
                            days = playTime / 1728000;
                            int a = playTime % 1728000;
                            hours = a / 72000;
                            int b = a % 72000;

                            minutes = b / 1200;
                            int c = b % 1200;
                            seconds = c / 20;


                        } else if (playTime >= 72000){
                            days = 0;
                            hours = playTime / 72000;
                            int a = playTime % 72000;
                            minutes = a / 1200;
                            int b = a % 1200;
                            seconds = b / 20;

                        } else if (playTime >= 1200){
                            days = 0;
                            hours = 0;
                            minutes = playTime / 1200;
                            int a = playTime % 1200;
                            seconds = a / 20;

                        } else {
                            days = 0;
                            hours = 0;
                            minutes = 0;
                            seconds = playTime / 20;
                        }
                    } else {
                        days = 0;
                        hours = 0;
                        minutes = 0;
                        seconds = 0;
                    }
                }
            }
            if (matchedPlayers.isEmpty()) {
                sender.sendMessage("§cИгроки не найдены!");
                return true;
            }
            String allPlayers = String.join("\n", matchedPlayers);

            if (sender instanceof Player) {
                TextComponent message = new TextComponent(
                        "§aИгроки: " + allPlayers
                );
                message.setClickEvent(new ClickEvent(
                        ClickEvent.Action.COPY_TO_CLIPBOARD,
                        allPlayers
                ));
                message.setHoverEvent(new HoverEvent(
                        HoverEvent.Action.SHOW_TEXT,
                        new ComponentBuilder("§eНажми, чтобы скопировать всех игроков")
                                .create()
                ));

                ((Player) sender).spigot().sendMessage(message);
            } else {
                sender.sendMessage("Игроки: " + allPlayers);
            }
        }

        return true;
    }
}
