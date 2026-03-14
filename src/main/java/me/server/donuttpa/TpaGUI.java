package me.server.donuttpa;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.List;

public class TpaGUI {

    private final TpaManager manager;

    public TpaGUI(TpaManager manager){
        this.manager = manager;
    }

    public void open(Player player){

        Inventory inv = Bukkit.createInventory(null,27,"Teleport Request");

        Player sender = Bukkit.getPlayer(manager.getSender(player.getUniqueId()));
        if(sender == null) return;

        ItemStack deny = new ItemStack(Material.RED_CONCRETE);
        ItemStack accept = new ItemStack(Material.GREEN_CONCRETE);

        inv.setItem(11,deny);
        inv.setItem(15,accept);

        Material block = Material.GRASS_BLOCK;

        if(sender.getWorld().getEnvironment()==World.Environment.NETHER)
            block = Material.NETHERRACK;

        if(sender.getWorld().getEnvironment()==World.Environment.THE_END)
            block = Material.END_STONE;

        inv.setItem(12,new ItemStack(block));

        ItemStack head = new ItemStack(Material.PLAYER_HEAD);

        SkullMeta meta = (SkullMeta) head.getItemMeta();

        int ping = sender.getPing();
        int playtime = (int)(sender.getStatistic(Statistic.PLAY_ONE_MINUTE)/20/60);

        String fly = sender.isFlying() ? "§aON" : "§cOFF";

        meta.setOwningPlayer(sender);

        meta.setDisplayName("§e"+sender.getName());

        meta.setLore(List.of(
                "§7Ping: §f"+ping+"ms",
                "§7Playtime: §f"+playtime+" minutes",
                "§7Flying: "+fly
        ));

        head.setItemMeta(meta);

        inv.setItem(13,head);

        ItemStack feather = new ItemStack(Material.FEATHER);

        var fm = feather.getItemMeta();

        fm.setDisplayName("§eFlying Mode: "+fly);

        feather.setItemMeta(fm);

        inv.setItem(14,feather);

        player.openInventory(inv);
    }
}
