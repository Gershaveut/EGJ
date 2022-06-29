package ru.gappro.egj.inventory.item;

import ru.gappro.egj.entity.Entity;

public class HealthPotion extends Item {
    public HealthPotion() {
        super("Зелье лечения");
    }

    @Override
    public void use(Entity entity) {
        entity.addHealth(10);
    }
}
