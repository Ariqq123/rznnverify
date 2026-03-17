package com.rznn.security;

import org.bukkit.plugin.java.JavaPlugin;

import com.rznn.security.commands.VerifyCommand;
import com.rznn.security.commands.ClearCommand;
import com.rznn.security.listeners.OPCommandListener;
import com.rznn.security.listeners.PlayerJoinListener;

public class RznnSecurity extends JavaPlugin {

    private static RznnSecurity instance;

    @Override
    public void onEnable() {

        instance = this;

        saveDefaultConfig();

        getServer().getPluginManager().registerEvents(new OPCommandListener(), this);
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(), this);

        getCommand("rznnverify").setExecutor(new VerifyCommand());
        getCommand("rznnclear").setExecutor(new ClearCommand());

        getLogger().info("RznnSecurity Enabled!");
    }

    public static RznnSecurity getInstance(){
        return instance;
    }

}
