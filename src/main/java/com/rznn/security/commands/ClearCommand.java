package com.rznn.security.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.rznn.security.managers.PinManager;

public class ClearCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) return true;

        Player p = (Player) sender;

        boolean removed = PinManager.removePin(p.getName());

        if (removed) {
            p.sendMessage("§aPIN kamu telah dibersihkan. Jalankan kembali perintah OP untuk membuat PIN baru.");
        } else {
            p.sendMessage("§eTidak ada PIN yang perlu dibersihkan.");
        }

        return true;
    }
}
