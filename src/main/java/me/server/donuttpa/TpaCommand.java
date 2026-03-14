package me.server.donuttpa;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import org.bukkit.*;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class TpaCommand implements CommandExecutor {

    private final TpaManager manager;
    private final boolean here;

    public TpaCommand(TpaManager manager, boolean here){
        this.manager = manager;
        this.here = here;
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){

        if(!(sender instanceof Player player)) return true;

        if(args.length == 0){
            player.sendMessage("§cUse /"+label+" <player>");
            return true;
        }

        if(args[0].equalsIgnoreCase("toggle")){

            manager.toggle(player.getUniqueId());

            player.sendMessage("§eTeleport requests toggled.");
            player.playSound(player.getLocation(),Sound.UI_BUTTON_CLICK,1,1);

            return true;
        }

        if(args[0].equalsIgnoreCase("accept")){
            new TpaGUI(manager).open(player);
            return true;
        }

        if(args[0].equalsIgnoreCase("deny")){

            manager.remove(player.getUniqueId());
            player.sendMessage("§cRequest denied.");
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);

        if(target == null){
            player.sendMessage("§cPlayer offline.");
            return true;
        }

        manager.create(target.getUniqueId(),player.getUniqueId(),here);

        Component msg = Component.text("§eTeleport request from §f"+player.getName()+" ");

        Component accept = Component.text("§a[ACCEPT]")
                .clickEvent(ClickEvent.runCommand("/tpa accept"));

        Component deny = Component.text("§c[DENY]")
                .clickEvent(ClickEvent.runCommand("/tpa deny"));

        target.sendMessage(msg.append(accept).append(Component.text(" ")).append(deny));

        target.playSound(target.getLocation(),Sound.BLOCK_NOTE_BLOCK_PLING,1,2);

        int timeout = Donuttpa.get().getConfig().getInt("request-timeout");

        new BukkitRunnable(){

            public void run(){

                if(manager.getSender(target.getUniqueId()) != null){

                    manager.remove(target.getUniqueId());

                    target.sendMessage("§cTPA request expired.");
                    player.sendMessage("§cTPA request expired.");

                }

            }

        }.runTaskLater(Donuttpa.get(), timeout*20L);

        return true;
    }
}
