package ru.gershaveut.egj.legacy;

public class Specifications {

    public static int level;
    public static int health;
    public static int mana;
    public static int power;
    public static int protection;
    public static int concentration;
    public static int luck;

    public static void statusUPDATE() {
        level = health + mana + power + protection + concentration + luck;
        Player.MAXhealth = Specifications.health * 10;
        Player.MAXmana = Specifications.mana * 10;
        Player.damage = (int) (Equipment.weaponDAMAGE + Specifications.power * 0.5);
    }

    public static void specificationsSET(int healthS,int manaS,int powerS,int protectionS,int concentrationS, int luckS) {
        health = healthS;
        mana = manaS;
        power = powerS;
        protection = protectionS;
        concentration = concentrationS;
        luck = luckS;
        level = health + mana + power + protection + concentration + luck;
    }
}
