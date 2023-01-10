package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Player {

    public static int MAXhealth;
    public static int MAXmana;

    public static int health;
    public static int mana;
    public static int damage;
    public static int defense;

    public static int moneyNEW;

    public static int statusALL;
    public static int statusPOISON;

    public static void hmUPDATE() {
        if (health > MAXhealth) {
            health = MAXhealth;
        }
        if (mana > MAXmana) {
            mana = MAXmana;
        }
    }

    public static void playerCREATE() {
        MAXhealth = Specifications.health * 10;
        MAXmana = Specifications.mana * 10;

        health = MAXhealth;
        mana = MAXmana;
        damage = (int) (Equipment.weaponDAMAGE + Specifications.power * 0.5);
        defense = (Equipment.equipmentDEFENSE + Specifications.protection) / 2;
    }

    public static void playerLOOT() {
        Inventory.itemLOOT(Randomizer.random(0, 100) + Specifications.luck);
        Inventory.money = Inventory.money + moneyNEW;
        System.out.println(Color.ANSI_YELLOW + "Вы получили: " + moneyNEW + " монет" + Color.ANSI_RESET);
    }

    public static void playerSTATUS(int statusTYPE, int statusPOWER) {
        if (statusPOISON == 0) {
            if (statusTYPE == 1) {
                System.out.println(Color.ANSI_GREEN + "Вы отровились" + Color.ANSI_RESET);
                statusPOISON += statusPOWER;
            }
        }
    }

    public static void levelUP(boolean location) {
        while (true) {
            System.out.println(Color.ANSI_YELLOW + "Выбирете характеристику для повышения:");
            System.out.println("[1] Жизненая сила: " + Specifications.health);
            System.out.println("[2] Внутреняя сила: " + Specifications.mana);
            System.out.println("[3] Сила: " + Specifications.power);
            System.out.println("[4] Сопротивление: " + Specifications.protection);
            System.out.println("[5] Концетрация: " + Specifications.concentration);
            System.out.println("[6] Удача: " + Specifications.luck);
            Scanner in = new Scanner(System.in);
            byte choiceUP = in.nextByte();
            switch (choiceUP) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (1):
                    Clear.clean();
                    Specifications.health += 1;
                    System.out.println("Жизненая сила была повышена до: " + Specifications.health + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
                case (2):
                    Clear.clean();
                    Specifications.mana += 1;
                    System.out.println("Внутреняя сила была повышена до: " + Specifications.mana + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
                case (3):
                    Clear.clean();
                    Specifications.power += 1;
                    System.out.println("Сила была повышена до: " + Specifications.power + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
                case (4):
                    Clear.clean();
                    Specifications.protection += 1;
                    System.out.println("Сопротивление был повышен до: " + Specifications.protection + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
                case (5):
                    Clear.clean();
                    Specifications.concentration += 1;
                    System.out.println("Концетрация была повышена до: " + Specifications.concentration + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
                case (6):
                    Clear.clean();
                    Specifications.luck += 1;
                    System.out.println("Удача была повышена до: " + Specifications.luck + Color.ANSI_RESET);
                    Specifications.statusUPDATE();
                    if (location) {
                        Locations.locationsMOVING();
                    } else {
                        Game.game();
                    }
                    break;
            }
        }
    }

    public static void playerHMM(int color) {
        if (color == 1) {
            System.out.println(Color.ANSI_YELLOW + "Здоровье: " + Player.health + "/" + Player.MAXhealth + "   Мана: " + Player.mana + "/" + Player.MAXmana + "   Монеты: " + Inventory.money + Color.ANSI_RESET);
        } else {
            System.out.println("Здоровье: " + Player.health + "/" + Player.MAXhealth + "   Мана: " + Player.mana + "/" + Player.MAXmana + "   Монеты: " + Inventory.money);
        }
    }

    public static void healthPLUS(int healthP) {
        health += healthP;
        if (health > MAXhealth) {
            health = MAXhealth;
        }
    }

    public static void manaPLUS(int manaP) {
        mana += manaP;
        if (mana > MAXmana) {
            mana = MAXmana;
        }
    }

    public static void statusPRINT() {
        while (true) {
            System.out.println(Color.ANSI_YELLOW + "Уровень: " + Specifications.level);
            System.out.println("Жизненая сила: " + Specifications.health);
            System.out.println("Внутреняя сила: " + Specifications.mana);
            System.out.println("Сила: " + Specifications.power);
            System.out.println("Сопротивление: " + Specifications.protection);
            System.out.println("Концетрация: " + Specifications.concentration);
            System.out.println("Удача: " + Specifications.luck);
            if (Player.statusPOISON > 0) {
                System.out.println("Вы ослабли на: " + Game.consequencesPOISON);
            }
            System.out.println("[0] Назад" + Color.ANSI_RESET);
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (0):
                    Clear.clean();
                    Game.game();
                    break;
            }
        }
    }
}
