package ru.gappro.egj.inventory.item;

import ru.gappro.egj.entity.Entity;

public class ManaPotion extends Item {
    public ManaPotion(Entity entity) {
        super("Зелье маны", (() -> {
            entity.addMana(10);
        }), entity);
    }


}
