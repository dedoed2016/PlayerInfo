package org.example.playerinfo;

import org.bukkit.configuration.ConfigurationSection;

import javax.security.auth.login.ConfigurationSpi;

public class PlayerInfoApi {
    private final PlayerInfo plugin;
    public PlayerInfoApi(PlayerInfo plugin) {
        this.plugin = plugin;
    }

    public String getIp (String name) {
        return plugin.getConfig().getString("players." + name + ".ip");
    }

    public ConfigurationSection getPlayers () {
        return plugin.getConfig().getConfigurationSection("players");
    }

}