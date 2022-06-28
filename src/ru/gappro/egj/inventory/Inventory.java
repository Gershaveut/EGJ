package ru.gappro.egj.inventory;

import ru.gappro.egj.EGJ;
import ru.gappro.egj.inventory.item.HealthPotion;
import ru.gappro.egj.inventory.item.Item;
import ru.gappro.egj.inventory.item.ManaPotion;

import java.util.ArrayList;

public interface Inventory {
    HealthPotion health_potion = new HealthPotion(EGJ.player_entity);
    ManaPotion mana_potion = new ManaPotion(EGJ.player_entity);

    public ArrayList<Item> items = new ArrayList<>();

    default void addItem(Item item) {
        items.add(item);
    }
}
