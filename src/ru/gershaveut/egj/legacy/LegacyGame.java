package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class LegacyGame {

    public static boolean debug = false;

    public static void main(String[] args) {
        System.out.println("Game v0.5 by GapPro");
        while (true) {
            System.out.println("Выбирите действие:");
            System.out.println("[1] Начать игру");
            System.out.println("[2] Настройки");
            System.out.println("[3] Выход");
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (1):
                    Clear.clean();
                    Game.start();
                    break;
                case (2):
                    Clear.clean();
                    break;
                case (3):
                    System.exit(1);
            }
        }
    }
}
