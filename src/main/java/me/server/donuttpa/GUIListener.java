package me.server.donuttpa;

import org.bukkit.*;
import org.bukkit.boss.*;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class GUIListener implements Listener {

    private final TpaManager manager;

    public GUIListener(TpaManager manager){
        this.manager = manager;
    }

    @EventHandler
    public void click(InventoryClickEvent e){

        if(!e.getView().getTitle().equals("Teleport Request")) return;

        e.setCancelled(true);

        Player player = (Player)e.getWhoClicked();

        if(e.getSlot()==11){

            manager.remove(player.getUniqueId());

            player.closeInventory();
            player.sendMessage("§cTeleport denied.");
            return;
        }

        if(e.getSlot()==15){

            Player sender = Bukkit.getPlayer(manager.getSender(player.getUniqueId()));
            if(sender == null) return;

            int delay = Donuttpa.get().getConfig().getInt("teleport-delay");

            BossBar bar = Bukkit.createBossBar("Teleporting...", BarColor.GREEN, BarStyle.SOLID);

            bar.addPlayer(player);

            new BukkitRunnable(){

                int time = delay;

                public void run(){

                    bar.setProgress((double)time/delay);

                    if(time==0){

                        if(manager.isHere(player.getUniqueId()))
                            player.teleport(sender);
                        else
                            sender.teleport(player);

                        bar.removeAll();

                        player.playSound(player.getLocation(),Sound.ENTITY_ENDERMAN_TELEPORT,1,1);
                        sender.playSound(sender.getLocation(),Sound.ENTITY_ENDERMAN_TELEPORT,1,1);

                        manager.remove(player.getUniqueId());

                        cancel();
                        return;
                    }

                    bar.setTitle("Teleporting in "+time+"s");

                    time--;
                }

            }.runTaskTimer(Donuttpa.get(),0,20);

            player.closeInventory();
        }
    }
}
