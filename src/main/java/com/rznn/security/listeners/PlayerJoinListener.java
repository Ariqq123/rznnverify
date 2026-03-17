package com.rznn.security.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.entity.Player;

import com.rznn.security.RznnSecurity;

public class PlayerJoinListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent e){

        Player p = e.getPlayer();

        String ip = p.getAddress().getAddress().getHostAddress();

        String saved = RznnSecurity.getInstance().getConfig().getString("ips."+p.getName());

        if(saved == null){

            RznnSecurity.getInstance().getConfig().set("ips."+p.getName(), ip);

            RznnSecurity.getInstance().saveConfig();

            return;

        }

        if(!saved.equals(ip)){

            if(p.isOp()){

                p.setOp(false);

                p.sendMessage("§cIP berubah! OP dicabut.");

            }

        }

    }

}