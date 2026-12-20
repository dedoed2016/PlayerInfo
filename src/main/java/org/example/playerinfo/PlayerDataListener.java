package org.example.playerinfo;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;

import java.util.UUID;
import java.net.InetSocketAddress;

public class PlayerDataListener implements Listener {
    private final PlayerInfo plugin;
    public PlayerDataListener(PlayerInfo plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(org.bukkit.event.player.PlayerJoinEvent event) {
        Player player = event.getPlayer();
        InetSocketAddress address = player.getAddress();
        String nickname = player.getName();
        UUID uuid = player.getUniqueId();
        if (plugin.getConfig().get("players." + nickname) == null) {

            event.setJoinMessage(ChatColor.YELLOW + nickname + " Впервые зашёл на сервер!");

            player.sendMessage(
                    Component.text("Наш дискорд сервер:\n", NamedTextColor.AQUA)
                            .append(
                                    Component.text("https://discord.gg/MUeTGKDggn\n", NamedTextColor.BLUE)
                                            .decorate(TextDecoration.UNDERLINED)
                                            .clickEvent(ClickEvent.openUrl("https://discord.gg/MUeTGKDggn"))
                            )
            );
        }
        if (address != null) {
            String ip = address.getAddress().getHostAddress();
            plugin.getConfig().set("players." + nickname + ".ip", ip);
            plugin.saveConfig();
            Bukkit.getLogger().info("\u001B[36m[PlayerInfo] Айпи игрока " + nickname + ": " + ip + " его UUID: " + uuid + " \u001B[0m");
        }
        else {
            Bukkit.getLogger().severe("Критическая ошибка, address вернул null.");
        }
    }
}
