package ru.gappro.egj;

import ru.gappro.egj.entity.Entity;
import ru.gappro.egj.entity.PlayerEntity;
import ru.gappro.egj.ui.GameUi;

public class EGJ {
    public static void main(String[] args) {
        GameUi ui = new GameUi("EGJ");
        ui.setVisible(true);
        GameHandler.startGame();
    }

    @GameStep(TypeStep.BATTLE)
    public static void test(PlayerEntity playerEntity) {
        System.out.println(playerEntity);
    }
}
