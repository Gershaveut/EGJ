package ru.gershaveut.egj.inventory;

import ru.gershaveut.egj.inventory.item.Item;

import java.util.ArrayList;

public interface Inventory {
    ArrayList<Item> items = new ArrayList<>();

    default void addItem(Item item) {
        items.add(item);
    }

    default void removeItem(Item item) {
        items.remove(item);
    }
}
