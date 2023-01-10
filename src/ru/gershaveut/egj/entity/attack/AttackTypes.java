package ru.gershaveut.egj.entity.attack;

public record AttackTypes() {
    public static AttackType usual_blow = new AttackType("Обычный удар");
    public static AttackType strong_blow = new AttackType("Сильный удар", 2, 30);
}
