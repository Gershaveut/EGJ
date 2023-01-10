package ru.gershaveut.egj.entity.attack;

public class AttackType {
    private final String name;
    private float damage = 1f;
    private int manaNeed;
    private int healthNeed;

    public AttackType(String name) {
        this.name = name;
    }

    public AttackType(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public AttackType(String name, int damage, int manaNeed) {
        this.name = name;
        this.damage = damage;
        this.manaNeed = manaNeed;
    }

    public AttackType(String name, int damage, int manaNeed, int healthNeed) {
        this.name = name;
        this.damage = damage;
        this.manaNeed = manaNeed;
        this.healthNeed = healthNeed;
    }

    public String getName() {
        return name;
    }

    public float getDamage() {
        return damage;
    }

    public int getManaNeed() {
        return manaNeed;
    }

    public int getHealthNeed() {
        return healthNeed;
    }
}
