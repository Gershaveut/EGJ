package ru.gappro.egj;

import ru.gappro.egj.ui.ClassSelection;
import ru.gappro.egj.ui.GameUI;

public class EGJ {
    public static GameUI ui = new GameUI("EGJ");

    public static void main(String[] args) {
        ClassSelection dialog = new ClassSelection("Выбор класса");
        dialog.setVisible(true);
        ui.setVisible(true);
        updateUI();
    }

    @GameStep
    public static void updateUI() {
        ui.update();
    }
}
