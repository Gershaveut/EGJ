package ru.gappro.egj.ui;

import ru.gappro.egj.GameHandler;
import ru.gappro.egj.entity.Entity;
import ru.gappro.egj.entity.PlayerEntity;

import javax.swing.*;

public class GameUI extends JFrame {
    private JTextArea textArea1;
    private JButton button1;
    private JList list1;
    private JButton button2;
    private JList list2;
    private JTextArea textArea2_1;
    private JButton button3;
    private JButton button4;
    private JList list3;
    private JList list4;
    private JButton button5;
    private JPanel panel1;
    private JTabbedPane tabbedPane1;
    private JTextArea textArea2_2;
    private JTextArea textArea3_1;
    private JTextArea textArea3_2;

    public GameUI(String title) {
        super(title);
        this.setBounds(400, 200, 800, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(panel1);
    }

    public void update() {
        PlayerEntity playerEntity = GameHandler.playerEntity;
        textArea2_1.setText("Имя: " + playerEntity.getName() + "\n" +
                          "Здоровье: " + playerEntity.getHealth() + "/" + playerEntity.getMaxHealth() + "\n" +
                          "Мана: " + playerEntity.getMana() + "/" + playerEntity.getMaxMana());
        textArea2_2.setText("Живучесть: " + playerEntity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + playerEntity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + playerEntity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + playerEntity.getSpecifications().getLuck());
        Entity entity = GameHandler.сurrentEntity;
        textArea2_1.setText("Имя: " + entity.getName() + "\n" +
                            "Здоровье: " + entity.getHealth() + "/" + entity.getMaxHealth() + "\n" +
                            "Мана: " + entity.getMana() + "/" + entity.getMaxMana());
        textArea2_2.setText("Живучесть: " + entity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + entity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + entity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + entity.getSpecifications().getLuck());
    }
}
