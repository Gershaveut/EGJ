package ru.gappro.egj.inventory.item;

import ru.gappro.egj.entity.Entity;

public abstract class Item {
    protected String name;
    protected Runnable function;
    protected Entity entity;

    public Item(String name, Runnable function, Entity entity) {
        this.name = name;
        this.function = function;
        this.entity = entity;
    }

    public void use(Entity entity) {
        function.run();
    }

    public Entity getEntity() {
        return entity;
    }
}