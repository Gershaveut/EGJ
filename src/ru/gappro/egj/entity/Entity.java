package ru.gappro.egj.entity;

import ru.gappro.egj.entity.attack.AttackType;
import ru.gappro.egj.inventory.item.Item;

import java.util.ArrayList;

public class Entity {
    protected String name;
    protected int health;
    protected int mana;
    protected int maxHealth;
    protected int maxMana;
    protected Specifications specifications;

    public Entity(String name, Specifications specifications) {
        this.name = name;
        this.specifications = specifications;
        this.maxHealth = specifications.getHealthPower() * 10;
        this.maxMana = specifications.getManaPower() * 10;
        this.health = maxHealth;
        this.mana = maxMana;
    }

    public String getName() {
        return name;
    }

    public Specifications getSpecifications() {
        return specifications;
    }

    public int getHealth() {
        return health;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public void removeHealth(int health) {
        this.health -= health;
    }

    public void removeMana(int mana) {
        this.mana -= mana;
    }

    public void addHealth(int health) {
        if ((maxHealth - this.health) >= health) {
            this.health += health;
        } else {
            this.health = maxHealth;
        }
    }

    public void addMana(int mana) {
        if ((maxMana - this.mana) >= mana) {
            this.mana += mana;
        } else {
            this.mana = maxMana;
        }
    }

    public void setHealth(int setHealth) {
        this.health = Math.min(setHealth, maxHealth);
    }

    public void setMana(int setMana) {
        this.mana = Math.min(setMana, maxMana);
    }

    public void setSpecifications(Specifications specifications) {
        this.specifications = specifications;
    }
}
