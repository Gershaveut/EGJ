package ru.gappro.egj.entity;

import ru.gappro.egj.inventory.Inventory;

public class PlayerEntity extends Entity implements Inventory {

    public PlayerEntity(String name, Specifications specifications) {
        super(name, specifications);
    }


}
