package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Locations {

    public static void locationsMOVING() {
        while (true) {
            System.out.println("Выбирите локацию:");
            System.out.println("[1] Лес");
            System.out.println("[2] Катакомбы");
            System.out.println("[3] Замок");
            System.out.println("[4] Магазин на краю");
            System.out.println("[5] Свещеный фонтан");
            System.out.println("[0] Назад");
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (1):
                    Clear.clean();
                    Game.location = 1;
                    System.out.println(Color.ANSI_YELLOW + "Вы переместились в лес" + Color.ANSI_RESET);
                    break;
                case (2):
                    Clear.clean();
                    Game.location = 2;
                    System.out.println(Color.ANSI_YELLOW + "Вы переместились в ?" + Color.ANSI_RESET);
                    break;
                case (3):
                    Clear.clean();
                    Clear.clean();
                    Game.location = 3;
                    System.out.println(Color.ANSI_YELLOW + "Вы переместились в замок" + Color.ANSI_RESET);
                    break;
                case (4):
                    Clear.clean();
                    break;
                case (5):
                    Clear.clean();
                    Player.levelUP(true);
                    break;
                case (0):
                    Clear.clean();
                    Game.game();
                    break;
            }
        }
    }

    private static boolean work = true;

    public static void locationsFOUNTAIN() {
        int moneyNEW;
        if (work) {
            while (true) {
                System.out.println(Color.ANSI_PURPLE + "Выбирете действие:");
                System.out.println("[1] Забросить " + (Specifications.level * 2) + " монет");
                System.out.println("[2] Забать все монеты из фонтана");
                System.out.println("[0] Назад" + Color.ANSI_RESET);
                Scanner in = new Scanner(System.in);
                byte choice = in.nextByte();
                switch (choice) {
                    default:
                        Clear.clean();
                        System.out.println("Неверное число");
                        continue;
                    case (1):
                        Clear.clean();
                        if (Inventory.money >= Specifications.level * 2) {
                            Inventory.money -= Specifications.level * 2;
                            System.out.println(Color.ANSI_YELLOW + "Забросив монеты что-то произошло");

                        } else {
                            System.out.println(Color.ANSI_YELLOW + "Недостаточно монет");
                        }
                    case (2):
                        Clear.clean();
                        work = false;
                        moneyNEW = 1000 + Specifications.level * 2;
                        Inventory.money = Inventory.money + moneyNEW;
                        System.out.println(Color.ANSI_YELLOW + "Вы получили: " + moneyNEW + " монет" + Color.ANSI_RESET);
                        System.out.println(Color.ANSI_PURPLE + "Но фонтан вдруг куда-то изчес..." + Color.ANSI_RESET);
                        locationsMOVING();
                        break;
                    case (0):
                        Clear.clean();
                        locationsMOVING();
                        break;
                }
            }
        } else {
            Clear.clean();
            System.out.println(Color.ANSI_PURPLE + "Фонтан сломан..." + Color.ANSI_RESET);
            locationsMOVING();
        }
    }

}
