package com.rznn.security.managers;

import java.util.HashMap;

public class PinManager {

    private static HashMap<String,String> pins = new HashMap<>();

    public static void createPin(String player,String pin){

        pins.put(player,pin);

    }

    public static boolean verifyPin(String player,String pin){

        if(!pins.containsKey(player)) return false;

        return pins.get(player).equals(pin);

    }

    /** Removes a pin; returns true if one existed. */
    public static boolean removePin(String player){
        return pins.remove(player) != null;
    }

}
