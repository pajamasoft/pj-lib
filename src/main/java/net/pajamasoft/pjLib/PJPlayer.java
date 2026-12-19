package net.pajamasoft.pjLib;

import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.UUID;

public abstract class PJPlayer {

    protected final UUID id;
    Player p;
    OfflinePlayer op;

    public PJPlayer(Player p){
        this.p = p;
        this.id = p.getUniqueId();
        op = p.getServer().getOfflinePlayer(id);
    }
}
