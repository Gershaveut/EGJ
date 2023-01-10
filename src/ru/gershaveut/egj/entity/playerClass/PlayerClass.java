package ru.gershaveut.egj.entity.playerClass;

import ru.gershaveut.egj.entity.Specifications;
import ru.gershaveut.egj.entity.attack.AttackType;

import java.util.ArrayList;

public class PlayerClass {
    private String name;
    private Specifications specifications;
    private ArrayList<AttackType> attackTypes;

    public PlayerClass (String name, Specifications specifications, ArrayList<AttackType> attackTypes) {
        this.name = name;
        this.specifications = specifications;
        this.attackTypes = attackTypes;
    }

    public String getName() {
        return name;
    }

    public Specifications getSpecifications() {
        return specifications;
    }

    public ArrayList<AttackType> getAttackTypes() {
        return attackTypes;
    }
}
