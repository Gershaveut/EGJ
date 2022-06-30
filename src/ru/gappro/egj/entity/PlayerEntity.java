package ru.gappro.egj.entity;

import ru.gappro.egj.entity.attack.AttackType;
import ru.gappro.egj.inventory.Inventory;

import java.util.ArrayList;

public class PlayerEntity extends Entity implements Inventory {
    protected ArrayList<AttackType> attackTypes;

    public PlayerEntity(String name, Specifications specifications, ArrayList<AttackType> AttackTypes) {
        super(name, specifications);
        this.attackTypes = AttackTypes;
    }

    public ArrayList<AttackType> getAttackTypes() {
        return attackTypes;
    }
}
