package com.rznn.security.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.rznn.security.managers.PinManager;

public class VerifyCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender,Command cmd,String label,String[] args){

        if(!(sender instanceof Player)) return true;

        Player p = (Player) sender;

        if(args.length != 1){

            p.sendMessage("§cGunakan: /rznnverify <pin>");

            return true;

        }

        String pin = args[0];

        if(PinManager.verifyPin(p.getName(), pin)){

            p.setOp(true);

            PinManager.removePin(p.getName());

            p.sendMessage("§aVerifikasi berhasil! Kamu sekarang OP.");

        }else{

            p.sendMessage("§cPIN salah!");

        }

        return true;

    }

}