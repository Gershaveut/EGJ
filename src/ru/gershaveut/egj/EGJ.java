package ru.gershaveut.egj;

import ru.gershaveut.egj.ui.ClassSelection;
import ru.gershaveut.egj.ui.GameUI;

public class EGJ {
    public static GameUI ui;

    public static void main(String[] args) {
        ClassSelection dialog = new ClassSelection("Выбор класса");
        dialog.setVisible(true);
        ui = new GameUI("EGJ");
        ui.setVisible(true);
        updateUI();
    }

    @GameStep
    public static void updateUI() {
        ui.update();
    }
}
