package org.example.playerinfo;

import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.BanEntry;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;

import fr.xephi.authme.api.v3.AuthMeApi;


public class PlayerInfoCommand implements CommandExecutor, TabCompleter {
    private final PlayerInfo plugin;
    public PlayerInfoCommand(PlayerInfo plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {

        if (sender instanceof Player) {
            Player player = (Player) sender;

            if (!player.isOp()) {
                player.sendMessage(ChatColor.RED + "У вас нет прав на эту команду.");
                return true;
            }
        }

        if (args.length != 1) {
            sender.sendMessage(ChatColor.RED + "Использование: /info <игрок>");
            return true;
        }

        String targetName = args[0];

        String ip = plugin.getConfig().getString("players." + targetName + ".ip");

        if (ip == null) {
            sender.sendMessage(ChatColor.RED + "Айпи не найден. Вероятно он не указан в базе");
            return true;
        }


        String ifban;
        Date createban;
        String sourceban;
        String reasonban;

        BanList banList = Bukkit.getBanList(BanList.Type.NAME);
        BanEntry banEntry = banList.getBanEntry(targetName);

        if (banEntry == null) {
            ifban = "Игрок не забанен";
        }
        else {
            createban = banEntry.getCreated();
            sourceban = banEntry.getSource();
            reasonban = banEntry.getReason();
            ifban = "\n     Игрок был забанен " + sourceban + " по причине: " + reasonban + "\n     " + createban;
        }


        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(targetName);

        int playTime = offlinePlayer.getStatistic(Statistic.PLAY_ONE_MINUTE);

        int days;
        int hours;
        int minutes;
        int seconds;

        if (playTime >= 20) {
            if (playTime >= 1728000) {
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


        AuthMeApi api = AuthMeApi.getInstance();

        List<String> accounts = api.getNamesByIp(ip);


        Component messageIp = Component.text(ip)
                .clickEvent(ClickEvent.copyToClipboard(ip));

        String accountsText = String.join(", ", accounts);

        Component messageAccounts = Component.text(accountsText)
                .clickEvent(ClickEvent.copyToClipboard(accountsText));

        Component message = Component.text(targetName + ":")
                .append(Component.text("\n   ip: "))
                .append(messageIp)
                .append(Component.text("\n   ban: " + ifban))
                .append(Component.text("\n   playtime: " + days + " days " + hours + " hours " + minutes + " minutes " + seconds + " seconds"))
                .append(Component.text("\n   accounts: "))
                .append(messageAccounts);

        sender.sendMessage(message);

        /*sender.sendMessage(
                targetName + ":" + "\n" +
                "   ip: " + messageIp + "\n" +
                "   ban: " + ifban + "\n" +
                "   playtime: " + days + " days " + hours + " hours " + minutes + " minutes " + seconds + " seconds" + "\n" +
                "   accounts: " + messageaccounts
        );*/

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }

        String prefix = args[0].toLowerCase();

        ConfigurationSection players = plugin.getConfig().getConfigurationSection("players");

        if (players == null) {
            return Collections.emptyList();
        }

        return players.getKeys(false).stream()
                .filter(name -> name.toLowerCase().startsWith(prefix))
                .sorted()
                .collect(Collectors.toList());
    }
}