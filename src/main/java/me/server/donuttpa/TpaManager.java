package me.server.donuttpa;

import java.util.HashMap;
import java.util.UUID;

public class TpaManager {

    private final HashMap<UUID, UUID> requests = new HashMap<>();
    private final HashMap<UUID, Boolean> here = new HashMap<>();
    private final HashMap<UUID, Boolean> toggle = new HashMap<>();

    public void create(UUID target, UUID sender, boolean tpahere){

        requests.put(target,sender);
        here.put(target,tpahere);
    }

    public UUID getSender(UUID target){
        return requests.get(target);
    }

    public boolean isHere(UUID target){
        return here.getOrDefault(target,false);
    }

    public void remove(UUID target){
        requests.remove(target);
        here.remove(target);
    }

    public boolean isToggled(UUID player){
        return toggle.getOrDefault(player,false);
    }

    public void toggle(UUID player){
        toggle.put(player,!isToggled(player));
    }
}
