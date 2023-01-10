package ru.gershaveut.egj.entity;

import ru.gershaveut.egj.EGJ;
import ru.gershaveut.egj.entity.attack.AttackType;
import ru.gershaveut.egj.inventory.Inventory;

import java.util.ArrayList;

public class PlayerEntity extends Entity implements Inventory {
    protected ArrayList<AttackType> attackTypes;

    public PlayerEntity(String name, Specifications specifications, ArrayList<AttackType> AttackTypes) {
        super(name, specifications);
        this.attackTypes = AttackTypes;
    }

    public void Attack(Entity entity, AttackType attackType) {
        if (getMana() >= attackType.getManaNeed()) {
            entity.removeHealth((int) (getSpecifications().getPower() * attackType.getDamage()));
            EGJ.ui.logAdd("Нанесёный урон: " + (int) (getSpecifications().getPower() * attackType.getDamage()));

            removeMana(attackType.getManaNeed());
            removeHealth(attackType.getHealthNeed());
        } else {
            EGJ.ui.logAdd("Недостаточно маны");
        }
    }

    public ArrayList<AttackType> getAttackTypes() {
        return attackTypes;
    }
}
