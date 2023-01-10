package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Battle {

    public static boolean hit[] = new boolean[100];
    public static String hitNAME[] = {"Обычный удар", "Сильный удар          -Затраты маны: 30", "Удар чем попало        -Затраты маны: 5"};

    public static int statusBONUS;

    public static void battleHIT() {
        while (true) {
            System.out.println(Color.ANSI_RED + "Выбирете удар: ");
            for (byte ID = 0; ID <= 10; ++ID) {
                if (hit[ID]) {
                    System.out.println("[" + ++ID + "] " + hitNAME[--ID]);
                }
            }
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
                    if (hit[0]) {
                        Clear.clean();
                        Battle.battleENEMY();
                        Game.statusUPDATE();
                        battlePLAYER(0, 1, 30, 0, 0, 0);
                        Game.game();
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
                case (2):
                    if (hit[1]) {
                        if (Player.mana >= 30) {
                            Player.mana -= 30;
                            Clear.clean();
                            Battle.battleENEMY();
                            Game.statusUPDATE();
                            battlePLAYER(0, 2, 10, 0, 0, 0);
                            Game.game();
                        } else {
                            Clear.clean();
                            System.out.println("Недостаточно маны");
                        }
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
                case (3):
                    if (hit[2]) {
                        if (Player.mana >= 5) {
                            Player.mana -= 5;
                            Clear.clean();
                            Battle.battleENEMY();
                            Game.statusUPDATE();
                            battlePLAYER(0, 0.5, 5, 1, 50, 3);
                            Game.game();
                        } else {
                            Clear.clean();
                            System.out.println("Недостаточно маны");
                        }
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
            }
        }
    }

    public static void battlePLAYER(int damage, double multiplier, int critical, int statusTYPE, int status, int statusPOWER) {
        int currentDamage;
        critical += Specifications.luck;
        status += Specifications.luck;
        if (statusTYPE == 0) {
            statusTYPE = statusBONUS;
            status = 10;
            statusPOWER = 3;
        }
        if (Randomizer.random(0, 100) > status) {
            Enemy.enemySTATUS(statusTYPE, statusPOWER);
        }
        if (Randomizer.random(0, 100) > critical) {
            currentDamage = (int) ((Player.damage + damage) * multiplier);
            System.out.println(Color.ANSI_RED + "Нанесёный урон: " + currentDamage + Color.ANSI_RESET);
        } else {
            currentDamage = (int) (((Player.damage + damage) * multiplier) * 2);
            System.out.println(Color.ANSI_PURPLE + "Нанесёный критический урон: " + currentDamage + Color.ANSI_RESET);
        }
        Enemy.enemyHP = (Enemy.enemyHP - currentDamage);
    }

    public static void battlePLAYER(int damage) {
        int currentDamage;
        currentDamage = damage;
        Enemy.enemyHP = (Enemy.enemyHP - currentDamage);
        System.out.println(Color.ANSI_RED + "Нанесёный урон: " + currentDamage + Color.ANSI_RESET);
    }

    public static void battleENEMY() {
        if (Enemy.enemySPELL > 0) {
            if (Randomizer.random(0, 100) > 50) {
                Enemy.enemySPELL();
            } else {
                Enemy.enemyHIT();
            }
        } else {
            Enemy.enemyHIT();
        }
    }


    public static boolean spell[] = new boolean[100];
    public static String spellNAME[] = {"Лечение               -Затраты маны: 10", "Магическая стрела     -Затраты маны: 10"};

    public static void battleSPELLS() {
        while (true) {
            System.out.println(Color.ANSI_CYAN + "Выбирете закленания: ");
            for (byte ID = 0; ID <= 10; ++ID) {
                if (spell[ID]) {
                    System.out.println("[" + ++ID + "] " + spellNAME[--ID]);
                }
            }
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
                    if (spell[0]) {
                        if (Player.mana >= 10) {
                            Clear.clean();
                            Game.statusUPDATE();
                            Player.healthPLUS(5 + Specifications.concentration);
                            Player.mana -= 10;
                            System.out.println(Color.ANSI_GREEN + "Вылечено здоровья: " + (5 + Specifications.concentration) + Color.ANSI_RESET);
                            Game.game();
                        } else {
                            Clear.clean();
                            System.out.println("Недостаточно маны");
                        }
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
                case (2):
                    if (spell[1]) {
                        if (Player.mana >= 10) {
                            Clear.clean();
                            Game.statusUPDATE();
                            Battle.battlePLAYER(6 + Specifications.concentration);
                            Player.mana -= 10;
                            System.out.println(Color.ANSI_CYAN + "Нанесёный урон: " + (6 + Specifications.concentration) + Color.ANSI_RESET);
                            Game.game();
                        } else {
                            Clear.clean();
                            System.out.println("Недостаточно маны");
                        }
                    } else {
                        Clear.clean();
                        System.out.println("Неверное число");
                    }
                    break;
            }
        }
    }
}