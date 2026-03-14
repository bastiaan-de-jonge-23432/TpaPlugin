package me.server.donuttpa;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Donuttpa extends JavaPlugin {

    private static Donuttpa instance;
    private TpaManager manager;

    public void onEnable(){

        getLogger().info("DonutTPA enabled!");
        getLogger().warning("DonutTPA is in early development, expect bugs and missing features!");
        instance = this;

        saveDefaultConfig();

        manager = new TpaManager();

        getCommand("tpa").setExecutor(new TpaCommand(manager,false));
        getCommand("tpahere").setExecutor(new TpaCommand(manager,true));

        Bukkit.getPluginManager().registerEvents(new GUIListener(manager),this);

        startAdvert();
    }

    public static Donuttpa get(){
        return instance;
    }

    private void startAdvert(){

        if(!getConfig().getBoolean("discord-ad.enabled")) return;

        int interval = getConfig().getInt("discord-ad.interval-minutes");

        Bukkit.getScheduler().runTaskTimer(this, () -> {

            Bukkit.broadcast(Component.text("§6ItzCritLowDev"));
            Bukkit.broadcast(Component.text("§eFree Custom Plugins!"));

            Bukkit.broadcast(
                    Component.text("§aJoin our Discord!")
                            .clickEvent(ClickEvent.openUrl("https://discord.gg/yrCuFSb95e"))
            );

        },0,interval*60*20L);
    }
}
