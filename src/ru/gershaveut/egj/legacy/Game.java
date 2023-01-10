package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Game {

    public static boolean battleMODE = true;

    public static int consequencesPOISON;
    public static int location;

    static public void start() {
        System.out.println("Выбирите класс:");
        System.out.println("[1] Воин");
        System.out.println("[2] Маг");
        System.out.println("[3] Бомж");
        Scanner in = new Scanner(System.in);
        byte choice = in.nextByte();
        Class.classSET(choice);
        Player.playerCREATE();
        Enemy.enemyCREATE(1);
        Clear.clean();
        game();
    }

    static public void statusUPDATE() {
        Enemy.enemyStatusALL = Enemy.statusPOISON;
        if (Enemy.statusPOISON > 0) {
            System.out.println(Color.ANSI_GREEN + "Противник слабеет от отравления" + Color.ANSI_RESET);
            Enemy.statusPOISON -= 1;
            Enemy.enemyHP -= Enemy.enemyHP / 1.5;
            Enemy.enemyMA -= Enemy.enemyMA / 1.25;
        }
        Player.statusALL = Player.statusPOISON;
        if (Player.statusPOISON > 0) {
            System.out.println(Color.ANSI_GREEN + "Вы слабейте от отравления" + Color.ANSI_RESET);
            Player.statusPOISON -= 1;
            consequencesPOISON += 1;
            Specifications.luck -= 1;
            Specifications.concentration -= 1;
            Specifications.power -= 1;
            Specifications.mana -= 1;
            Specifications.health -= 1;
            Specifications.protection -= 1;
            Specifications.statusUPDATE();
        } else {
            Specifications.luck += consequencesPOISON;
            Specifications.concentration += consequencesPOISON;
            Specifications.power += consequencesPOISON;
            Specifications.mana += consequencesPOISON;
            Specifications.health += consequencesPOISON;
            Specifications.protection += consequencesPOISON;
            consequencesPOISON = 0;
        }
    }

    static public void game() {
        while (true) {
            Player.hmUPDATE();
            if (Player.health <= 0) {
                System.out.println(Color.ANSI_RED + "Вы погибли, это конец..." + Color.ANSI_RESET);
                System.exit(1);
            }
            if (Enemy.enemyHP > 0) {
                System.out.print("Противник: " + Enemy.enemy + "   Здоровье: " + Enemy.enemyHP + "   Мана: " + Enemy.enemyMA);
                if (Enemy.statusPOISON > 0) {
                    System.out.print("   Эфекты статуса: ");
                }
                if (Enemy.statusPOISON > 0) {
                    System.out.print(Color.ANSI_GREEN + "Отравление " + Enemy.statusPOISON + "⏱" + Color.ANSI_RESET);
                }
                System.out.println("\n");
            } else {
                if (Enemy.enemy != null) {
                    System.out.println(Color.ANSI_RED + "Противник уничтожен: " + Enemy.enemy + Color.ANSI_RESET);
                    Enemy.enemyDEATH();
                }
                if (battleMODE) {
                    switch (location) {
                        case (1):
                            Enemy.enemyCREATE(Randomizer.random(1, 3));
                            break;
                        case (2):
                            Enemy.enemyCREATE(Randomizer.random(4, 7));
                        case (3):
                            Enemy.enemyCREATE(Randomizer.random(8, 11));
                    }
                }
            }
            Player.playerHMM(0);
            System.out.print("[1] Атака [2] Магия [3] Инвентарь [4] Снарежение [5] Статус [6] Локации");
            if (battleMODE) {
                System.out.print(" [9] Режим битвы [*]");
            } else {
                System.out.print(" [9] Режим битвы [ ]");
            }
            if (Player.statusPOISON > 0) {
                System.out.print("   Эфекты статуса: ");
            }
            if (Player.statusPOISON > 0) {
                System.out.print(Color.ANSI_GREEN + "Отравление " + Player.statusPOISON + "⏱" + Color.ANSI_RESET);
            }
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (1):
                    Clear.clean();
                    if (Enemy.enemyHP <= 0) {
                        System.out.println("Вам некого атаковать");
                    } else {
                        Battle.battleHIT();
                    }
                    break;
                case (2):
                    Clear.clean();
                    if (Enemy.enemyHP <= 0) {
                        System.out.println("Использовать магию можно только во время битвы!");
                    } else {
                        Battle.battleSPELLS();
                    }
                    break;
                case (3):
                    Clear.clean();
                    int total = 0;
                    for (int count = 0; count <= 99; ++count) {
                        total += Inventory.item[count];
                    }
                    if (total > 0) {
                        Inventory.itemPRINT();
                    } else {
                        System.out.println("У вас нет предметов");
                    }
                    break;
                case (4):
                    Clear.clean();
                    Equipment.equipmentPRINT();
                    break;
                case (5):
                    Clear.clean();
                    Player.statusPRINT();
                    break;
                case (6):
                    Clear.clean();
                    if (Enemy.enemyHP > 0) {
                        System.out.println("Нельзя менять локацию во время битвы!");
                    } else {
                        Locations.locationsMOVING();
                    }
                    break;
                case (9):
                    Clear.clean();
                    battleMODE = !battleMODE;
                    break;
            }
        }
    }
}
