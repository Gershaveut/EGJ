package ru.gappro.egj.entity;

import ru.gappro.egj.inventory.Inventory;

public class PlayerEntity extends Entity implements Inventory {

    public PlayerEntity(String name, int maxHealth, int maxMana, Specifications specifications) {
        super(name, maxHealth, maxMana, specifications);
    }


}
