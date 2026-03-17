package com.rznn.security.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.entity.Player;

import com.rznn.security.managers.PinManager;
import com.rznn.security.managers.DiscordWebhookManager;
import com.rznn.security.utils.PinGenerator;

public class OPCommandListener implements Listener {

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent e){

        String msg = e.getMessage().toLowerCase();

        if(msg.startsWith("/op")){

            e.setCancelled(true);

            Player p = e.getPlayer();

            String pin = PinGenerator.generatePin();

            PinManager.createPin(p.getName(), pin);

            DiscordWebhookManager.sendPin(p, pin);

            p.sendMessage("§cVerifikasi OP di Discord lalu gunakan /rznnverify <pin>");

        }

    }

}