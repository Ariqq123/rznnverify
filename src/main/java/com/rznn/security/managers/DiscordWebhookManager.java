package com.rznn.security.managers;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.bukkit.entity.Player;

import com.rznn.security.RznnSecurity;

public class DiscordWebhookManager {

    public static void sendPin(Player player,String pin){

        try{

            String webhook = RznnSecurity.getInstance().getConfig().getString("webhook");

            URL url = new URL(webhook);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type","application/json");
            conn.setDoOutput(true);

            String ip = player.getAddress().getAddress().getHostAddress();

            String json = "{ \"content\": \"⚠ OP REQUEST\\nPlayer: "+player.getName()+"\\nIP: "+ip+"\\nPIN: "+pin+"\" }";

            OutputStream os = conn.getOutputStream();

            os.write(json.getBytes());

            os.flush();
            os.close();

            conn.getInputStream().close();

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}