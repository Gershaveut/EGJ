package ru.gershaveut.egj.inventory.item;

import ru.gershaveut.egj.entity.Entity;

public class HealthPotion extends Item {
    public HealthPotion() {
        super("Зелье лечения");
    }

    @Override
    public void use(Entity entity) {
        entity.addHealth(10);
    }
}
