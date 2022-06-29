package ru.gappro.egj;

import ru.gappro.egj.ui.ClassSelection;
import ru.gappro.egj.ui.GameUi;

public class EGJ {
    public static void main(String[] args) {
        ClassSelection dialog = new ClassSelection("Выбор класса");
        dialog.setVisible(true);
        GameUi ui = new GameUi("EGJ");
        ui.setVisible(true);
    }
}
