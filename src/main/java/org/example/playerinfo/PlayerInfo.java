package org.example.playerinfo;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerInfo extends JavaPlugin {

    private PlayerInfoApi api;


    @Override
    public void onEnable() {
        getLogger().info("PlayerInfo загружен");

        Bukkit.getPluginManager().registerEvents(
                new PlayerDataListener(this),
                this
        );

        getCommand("info").setExecutor(
                new PlayerInfoCommand(this)
        );

        getCommand("legend").setExecutor(
                new PlayerInfoLegend(this)
        );

        getCommand("infoban").setExecutor(
                new PlayerInfoBan()
        );

        api = new PlayerInfoApi(this);
    }

    public PlayerInfoApi getApi() {
        return api;
    }

    public PlayerInfoApi getPlayers() {
        return api;
    }

}
