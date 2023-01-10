package ru.gershaveut.egj.inventory.item;

import ru.gershaveut.egj.entity.Entity;

public class ManaPotion extends Item {
    public ManaPotion() {
        super("Зелье маны");
    }

    @Override
    public void use(Entity entity) {
        entity.addMana(10);
    }
}
