package com.rznn.security.utils;

import java.util.Random;

public class PinGenerator {

    public static String generatePin(){

        Random r = new Random();

        int pin = 100000 + r.nextInt(900000);

        return String.valueOf(pin);
    }

}