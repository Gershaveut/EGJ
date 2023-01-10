package ru.gershaveut.egj.entity.playerClass;

import ru.gershaveut.egj.entity.Specifications;
import ru.gershaveut.egj.entity.attack.AttackTypes;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;

public record PlayerClasses() {
    public static PlayerClass warrior = new PlayerClass("Воин", new Specifications(8,5,6,4,3,4), new ArrayList<>(Arrays.asList(AttackTypes.usual_blow, AttackTypes.strong_blow)));
    public static PlayerClass mage = new PlayerClass("Маг", new Specifications(7,6,3,4,5,5), new ArrayList<>(Arrays.asList(AttackTypes.usual_blow)));

    public static ArrayList<PlayerClass> playerClasses = new ArrayList<>(Arrays.asList(warrior, mage));

    /*
    public ArrayList<PlayerClass> getPlayerClasses() {
        ArrayList<PlayerClass> playerClasses = new ArrayList<>();
        for (Class<?> field : PlayerClasses.class.getFields().getClass().getClasses()) {
            playerClasses.add(field.get);
        }

        return playerClasses;
    }
    */
}
