package ru.gershaveut.egj.inventory.item;

import ru.gershaveut.egj.entity.Entity;

public abstract class Item {
    protected String name;

    public Item(String name) {
        this.name = name;
    }

    public void use(Entity entity) {
    }
}