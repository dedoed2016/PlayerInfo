package org.example.playerinfo;

import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.BanEntry;
import org.bukkit.command.CommandSender;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class PlayerInfoBan implements CommandExecutor {
    public void showBanStats(CommandSender sender) {



        BanList banList = Bukkit.getBanList(BanList.Type.NAME);
        Collection<BanEntry> entries = banList.getBanEntries();
        Map<String, Integer> sources = new HashMap<>();

        int bancount = 0;

        for (BanEntry entry : entries) {
            bancount += 1;
            String source = entry.getSource();
            sources.merge(source, 1, Integer::sum);
        }

        sender.sendMessage("Всего забанено = " + bancount);
        sender.sendMessage("\nSours:");

        for (Map.Entry<String, Integer> entry : sources.entrySet()) {
            String source = entry.getKey();
            int count = entry.getValue();

            sender.sendMessage("    " + source + ": " + count);
        }

    }
    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args
    ) {
        showBanStats(sender);
        return true;
    }
}
