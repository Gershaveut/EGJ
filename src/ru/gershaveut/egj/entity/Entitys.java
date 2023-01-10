package ru.gershaveut.egj.entity;

import ru.gershaveut.egj.legacy.Randomizer;

public class Entitys {
    public Entity ghost = new Entity("Призрак", new Specifications(1, 1, 1, 1, 1, 1));
    public Entity slug = new Entity("Слизень", new Specifications(3, 3, 4, 2, 1, 4));
    public Entity zombie = new Entity("Зомби", new Specifications(2, 3, 4, 2, 1, 2));
    public Entity skeleton = new Entity("Скелет", new Specifications(3, 3, 4, 2, 1, 4));

    public Entity getRandomEntity() {
        return switch (Randomizer.random(1, 3)) {
            default -> ghost;
            case (1) -> slug;
            case (2) -> zombie;
            case (3) -> skeleton;
        };
    }
}
