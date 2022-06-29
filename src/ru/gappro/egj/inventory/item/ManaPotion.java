package ru.gappro.egj.inventory.item;

import ru.gappro.egj.entity.Entity;

public class ManaPotion extends Item {
    public ManaPotion() {
        super("Зелье маны");
    }

    @Override
    public void use(Entity entity) {
        entity.addMana(10);
    }
}
