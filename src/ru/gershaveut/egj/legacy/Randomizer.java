package ru.gershaveut.egj.legacy;

import java.util.Random;

public class Randomizer {

    public static int random(int min, int max) {
        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    public static byte random(byte min, byte max) {
        Random r = new Random();
        return (byte) ((byte) r.nextInt((max - min) + 1) + min);
    }

    public static long random(long min, long max) {
        Random r = new Random();
        return r.nextLong((max - min) + 1) + min;
    }
}
