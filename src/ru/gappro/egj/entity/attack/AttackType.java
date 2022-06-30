package ru.gappro.egj.entity.attack;

public class AttackType {
    private final String name;
    private float damageModifier = 1f;
    private int manaNeed;
    private int healthNeed;

    public AttackType(String name) {
        this.name = name;
    }

    public AttackType(String name, int damageModifier) {
        this.name = name;
        this.damageModifier = damageModifier;
    }

    public AttackType(String name, int damageModifier, int manaNeed) {
        this.name = name;
        this.damageModifier = damageModifier;
        this.manaNeed = manaNeed;
    }

    public AttackType(String name, int damageModifier, int manaNeed, int healthNeed) {
        this.name = name;
        this.damageModifier = damageModifier;
        this.manaNeed = manaNeed;
        this.healthNeed = healthNeed;
    }

    public String getName() {
        return name;
    }

    public float getDamageModifier() {
        return damageModifier;
    }

    public int getManaNeed() {
        return manaNeed;
    }

    public int getHealthNeed() {
        return healthNeed;
    }
}
