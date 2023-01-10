package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Inventory {

    public static int item[] = new int[100];
    public static String itemNAME[] = {"Малое зелье здоровья", "Малое зелье маны", "Кристалл силы"};
    public static int money;

    public static void itemLOOT(int get) {
        if (get > 30) {
            int itemNEW = Randomizer.random(0, 2);
            item[itemNEW] += 1;
            System.out.println(Color.ANSI_YELLOW + "Вы получили: " + itemNAME[itemNEW] + Color.ANSI_RESET);
        }
    }

    public static void itemPRINT() {
        while (true) {
            for (byte ID = 0; ID <= 10; ++ID) {
                if (item[ID] > 0) {
                    System.out.println(Color.ANSI_YELLOW + "[" + ++ID + "] " + itemNAME[--ID] + " x" + item[ID]);
                }
            }
            Player.playerHMM(1);
            System.out.println("[0] Назад" + Color.ANSI_RESET);
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    break;
                case (0):
                    Clear.clean();
                    Game.game();
                    break;
                case (1):
                    if (item[0] > 0) {
                        Player.healthPLUS(10);
                        item[0] -= 1;
                        Clear.clean();
                        System.out.println(Color.ANSI_GREEN + "Вылечено здоровья: " + 10 + Color.ANSI_RESET);
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
                case (2):
                    if (item[1] > 0) {
                        Player.manaPLUS(10);
                        item[1] -= 1;
                        Clear.clean();
                        System.out.println(Color.ANSI_GREEN + "Востоновлено маны: " + 10 + Color.ANSI_RESET);
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
                case (3):
                    if (item[2] > 0) {
                        item[2] -= 1;
                        Clear.clean();
                        Player.levelUP(false);
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
            }
        }
    }
}