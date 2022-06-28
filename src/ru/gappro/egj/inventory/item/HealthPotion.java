package ru.gappro.egj.inventory.item;

import ru.gappro.egj.entity.Entity;

public class HealthPotion extends Item {
    public HealthPotion(Entity entity) {
        super("Зелье лечения", (() -> {
            entity.addHealth(10);
        }), entity);
    }


}
