package ru.gappro.egj.legacy;

public class Enemy {

    public static String enemy;
    public static int enemyHP;
    public static int enemyMA;
    public static int enemyDAMAGE;
    public static int enemyCRITICAL;
    public static int enemySPELL;

    public static int enemySTATUS;
    public static int enemyStatusTYPE;
    public static int enemyStatusPOWER;

    public static int enemyStatusALL;
    public static int statusPOISON;

    public static void enemyDEATH() {
        enemy = null;
        enemyHP = 0;
        enemyMA = 0;
        enemyDAMAGE = 0;
        enemyCRITICAL = 0;
        enemySPELL = 0;
        enemyStatusALL = 0;
        statusPOISON = 0;
        enemySTATUS = 0;
        enemyStatusTYPE = 0;
        enemyStatusPOWER = 0;
        Player.playerLOOT();
    }

    public static void enemySPELL() {
        if (Randomaizer.random(0, 100) > 50) {
            if (enemySPELL > 1) {
                if (enemyMA >= 10) {
                    enemyMA -= 10;
                    enemyHIT(10);
                } else {
                    Battle.battleENEMY();
                }
            } else {
                enemySPELL();
            }
        } else {
            if (enemyMA >= 5) {
                if (enemyHP < 20) {
                    enemyMA -= 5;
                    int currentHeal = Randomaizer.random(5, 10);
                    enemyHP += currentHeal;
                    System.out.println(Color.ANSI_GREEN + "Противник выличился на: " + currentHeal + Color.ANSI_RESET);
                } else {
                    Battle.battleENEMY();
                }
            } else {
                Battle.battleENEMY();
            }

        }
    }

    public static void enemyHIT() {
        int currentDamage;
        if (Randomaizer.random(0, 100) > enemySTATUS) {
            Player.playerSTATUS(enemyStatusTYPE, enemyStatusPOWER);
        }
        if (Randomaizer.random(0, 100) > enemyCRITICAL) {
            currentDamage = enemyDAMAGE - Player.defense;
            if (currentDamage < 1) {
                currentDamage = 1;
            }
            System.out.println(Color.ANSI_RED + "Получиный урон: " + currentDamage + Color.ANSI_RESET);
        } else {
            currentDamage = enemyDAMAGE * 2 - Player.defense;
            if (currentDamage < 2) {
                currentDamage = 2;
            }
            System.out.println(Color.ANSI_PURPLE + "Получиный критический урон: " + currentDamage + Color.ANSI_RESET);
        }
        Player.health = Player.health - currentDamage;
    }

    public static void enemySTATUS(int statusTYPE, int statusPOWER) {
        if (statusTYPE == 1) {
            System.out.println(Color.ANSI_GREEN + "Противник отравился" + Color.ANSI_RESET);
            statusPOISON += statusPOWER;
        }
    }

    public static void enemyHIT(int damage) {
        int currentDamage;
        currentDamage = damage;
        System.out.println(Color.ANSI_CYAN + "Получиный магический урон: " + currentDamage + Color.ANSI_RESET);
        Player.health = (Player.health - currentDamage);
    }

    public static void enemyCREATE(int enemyID) {
        switch (enemyID) {
            default:
                enemy = "Призрак";
                enemyHP = 10;
                enemyMA = 0;
                enemyDAMAGE = Specifications.level;
                enemyCRITICAL = 5;
                enemySPELL = 0;
                Player.moneyNEW = (Randomaizer.random(0, 100) + Specifications.luck);
                break;
            case (1):
                enemy = "Скелет";
                enemyHP = 30;
                enemyMA = 15;
                enemyDAMAGE = 10;
                enemyCRITICAL = 5;
                enemySPELL = 1;
                Player.moneyNEW = (Randomaizer.random(0, 30) + Specifications.luck);
                break;
            case (2):
                enemy = "Слизень";
                enemyHP = 40;
                enemyMA = 0;
                enemyDAMAGE = 13;
                enemyCRITICAL = 10;
                enemySPELL = 0;
                enemySTATUS = 5;
                enemyStatusTYPE = 1;
                enemyStatusPOWER = 3;
                Player.moneyNEW = (Randomaizer.random(0, 30) + Specifications.luck);
                break;
            case (3):
                enemy = "Элитный скелет";
                enemyHP = 60;
                enemyMA = 45;
                enemyDAMAGE = 15;
                enemyCRITICAL = 12;
                enemySPELL = 2;
                Player.moneyNEW = (Randomaizer.random(0, 60) + Specifications.luck);
                break;
            case (4):
            case (5):
            case (6):
            case (7):
            case (8):
                enemy = "Рыцарь";
                enemyHP = 75;
                enemyMA = 20;
                enemyDAMAGE = 15;
                enemyCRITICAL = 8;
                enemySPELL = 0;
                Player.moneyNEW = (Randomaizer.random(50, 100) + Specifications.luck);
                break;
            case (9):
                enemy = "Элитный рыцарь";
                enemyHP = 105;
                enemyMA = 45;
                enemyDAMAGE = 20;
                enemyCRITICAL = 12;
                enemySPELL = 1;
                Player.moneyNEW = (Randomaizer.random(50, 150) + Specifications.luck);
                break;
            case (10):
                enemy = "Рыцарь с арбалетом который с отровляющими болтами";
                enemyHP = 50;
                enemyMA = 5;
                enemyDAMAGE = 15;
                enemyCRITICAL = 1;
                enemySPELL = 0;
                enemySTATUS = 5;
                enemyStatusTYPE = 1;
                enemyStatusPOWER = 3;
                Player.moneyNEW = (Randomaizer.random(50, 100) + Specifications.luck);
                break;
            case (11):
                enemy = "Маг";
                enemyHP = 50;
                enemyMA = 100;
                enemyDAMAGE = 10;
                enemyCRITICAL = 0;
                enemySPELL = 3;
                Player.moneyNEW = (Randomaizer.random(50, 100) + Specifications.luck);
                break;
        }
        System.out.println("Противник: " + Enemy.enemy + "   Здоровье: " + Enemy.enemyHP + "   Мана: " + Enemy.enemyMA + "\n");
    }
}

