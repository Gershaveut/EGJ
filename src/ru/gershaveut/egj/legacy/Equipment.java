package ru.gershaveut.egj.legacy;

import java.util.Scanner;

public class Equipment {

    public static boolean helmet[][] = new boolean[100][100];
    public static boolean body[][] = new boolean[100][100];
    public static boolean pants[][] = new boolean[100][100];
    public static boolean boots[][] = new boolean[100][100];
    public static boolean weapon[][] = new boolean[100][100];
    public static boolean shield[][] = new boolean[100][100];

    public static int helmetDEFENSE;
    public static int bodyDEFENSE;
    public static int pantsDEFENSE;
    public static int bootsDEFENSE;
    public static int weaponDAMAGE;
    public static int shieldDEFENSE;

    public static int equipmentDEFENSE;

    public static void equipmentSET(int helmetS, int bodyS, int pantsS, int bootsS, int shieldS, int weaponS) {
        helmet[helmetS][0] = true;
        body[bodyS][0] = true;
        pants[pantsS][0] = true;
        boots[bootsS][0] = true;
        shield[shieldS][0] = true;
        weapon[weaponS][0] = true;

        helmet[helmetS][1] = true;
        body[bodyS][1] = true;
        pants[pantsS][1] = true;
        boots[bootsS][1] = true;
        shield[shieldS][1] = true;
        weapon[weaponS][1] = true;

        equipmentRELOAD();
    }

    public static void equipmentRELOAD() {
        if (weapon[1][0]) {
            weaponDAMAGE = 8;
        } else if (weapon[2][0]) {
            weaponDAMAGE = 5;
        } else {
            weaponDAMAGE = 3;
        }

        if (helmet[1][0]) {
            helmetDEFENSE = 2;
        } else if (helmet[2][0]) {
            helmetDEFENSE = 1;
        } else if (helmet[3][0]) {
            helmetDEFENSE = 2;
        } else {
            helmetDEFENSE = 0;
        }

        if (body[1][0]) {
            bodyDEFENSE = 2;
        } else if (body[2][0]) {
            bodyDEFENSE = 1;
        } else {
            bodyDEFENSE = 0;
        }

        if (pants[1][0]) {
            pantsDEFENSE = 2;
        } else if (pants[2][0]) {
            pantsDEFENSE = 1;
        } else {
            pantsDEFENSE = 0;
        }

        if (boots[1][0]) {
            bootsDEFENSE = 2;
        } else if (boots[2][0]) {
            bootsDEFENSE = 1;
        } else {
            bootsDEFENSE = 0;
        }

        if (shield[1][0]) {
            shieldDEFENSE = 1;
        } else {
            shieldDEFENSE = 0;
        }
        equipmentDEFENSE = helmetDEFENSE + bodyDEFENSE + pantsDEFENSE + bootsDEFENSE + shieldDEFENSE;
    }

    public static void equipmentDOWN(int type) {
        if (type == 1) {
            for (int place = 0; place <= 99; ++place) {
                helmet[place][0] = false;
            }
        } else if (type == 2) {
            for (int place = 0; place <= 99; ++place) {
                body[place][0] = false;
            }
        } else if (type == 2) {
            for (int place = 0; place <= 99; ++place) {
                pants[place][0] = false;
            }
        } else if (type == 4) {
            for (int place = 0; place <= 99; ++place) {
                boots[place][0] = false;
            }
        } else if (type == 5) {
            for (int place = 0; place <= 99; ++place) {
                shield[place][0] = false;
            }
        } else if (type == 6) {
            for (int place = 0; place <= 99; ++place) {
                weapon[place][0] = false;
            }
        }
    }

    public static void equipmentPRINT() {
        while (true) {
            System.out.println("Общая защита:" + Player.defense);
            System.out.print("[1] Шлем    - ");
            if (helmet[1][0]) {
                System.out.println("Шлем война");
            } else if (helmet[2][0]) {
                System.out.println("Шляпа мага");
            } else if (helmet[3][0]) {
                System.out.println("Кожаный шлем");
            } else {
                System.out.println("Пусто");
            }

            System.out.print("[2] Тело    - ");
            if (body[1][0]) {
                System.out.println("Нагрудник война");
            } else if (body[2][0]) {
                System.out.println("Мантия мага");
            } else {
                System.out.println("Пусто");
            }

            System.out.print("[3] Поножи  - ");
            if (pants[1][0]) {
                System.out.println("Поножи война");
            } else if (pants[2][0]) {
                System.out.println("Поножи мага");
            } else {
                System.out.println("Пусто");
            }

            System.out.print("[4] Ботинки - ");
            if (boots[1][0]) {
                System.out.println("Ботинки война");
            } else if (boots[2][0]) {
                System.out.println("Ботинки мага");
            } else {
                System.out.println("Пусто");
            }

            System.out.print("[5] Щит     - ");
            if (shield[1][0]) {
                System.out.println("Железный щит");
            } else {
                System.out.println("Пусто");
            }

            System.out.print("[6] Оружие  - ");
            if (weapon[1][0]) {
                System.out.println("Железный меч");
            } else if (weapon[2][0]) {
                System.out.println("Посох");
            } else {
                System.out.println("Пусто");
            }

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
                    helmetCHOICE();
                    break;
                case (2):
                    Clear.clean();
                    break;
                case (3):
                    Clear.clean();
                    break;
                case (4):
                    Clear.clean();
                    break;
                case (5):
                    Clear.clean();
                    break;
                case (6):
                    Clear.clean();
                    break;
                case (0):
                    Clear.clean();
                    Game.game();
                    break;
            }
        }
    }

    public static void helmetCHOICE() {
        while (true) {
            if (helmet[1][1]) {
                if (helmet[1][0]) {
                    System.out.println("[1] Шлем война [*]");
                } else {
                    System.out.println("[1] Шлем война [ ]");
                }
            }
            if (helmet[2][1]) {
                if (helmet[2][0]) {
                    System.out.println("[2] Шляпа мага [*]");
                } else {
                    System.out.println("[2] Шляпа мага [ ]");
                }
            }
            if (helmet[3][1]) {
                if (helmet[3][0]) {
                    System.out.println("[3] Кожаный шлем [*]");
                } else {
                    System.out.println("[3] Кожаный шлем [ ]");
                }
            }
            System.out.println("[0] Назад");
            Scanner in = new Scanner(System.in);
            byte choice = in.nextByte();
            switch (choice) {
                default:
                    Clear.clean();
                    System.out.println("Неверное число");
                    continue;
                case (0):
                    Clear.clean();
                    equipmentPRINT();
                    break;
                case (1):
                    Clear.clean();
                    if (helmet[1][1]) {
                        equipmentDOWN(1);
                        helmet[1][0] = true;
                    } else {
                        System.out.println("Неверное число");
                    }
                    break;
                case (2):
                    Clear.clean();
                    if (helmet[2][1]) {
                        equipmentDOWN(1);
                        helmet[2][0] = true;
                    } else {
                        System.out.println("Неверное число");
                    }
                    break;
                case (3):
                    Clear.clean();
                    if (helmet[3][1]) {
                        equipmentDOWN(1);
                        helmet[3][0] = true;
                    } else {
                        System.out.println("Неверное число");
                    }
                    break;
            }
        }
    }
}
