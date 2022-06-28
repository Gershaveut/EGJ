package ru.gappro.egj;

import ru.gappro.egj.entity.PlayerEntity;
import ru.gappro.egj.ui.GameUi;

public class EGJ {
    public static PlayerEntity player_entity;

    public static void main(String[] args) {
        GameUi ui = new GameUi("EGJ");
        ui.setVisible(true);
    }
}
