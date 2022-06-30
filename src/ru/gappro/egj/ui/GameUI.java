package ru.gappro.egj.ui;

import ru.gappro.egj.GameHandler;
import ru.gappro.egj.entity.Entity;
import ru.gappro.egj.entity.PlayerEntity;
import ru.gappro.egj.entity.attack.AttackType;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Method;

public class GameUI extends JFrame {
    private JTextArea textArea1;
    private JButton атакаButton;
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
    private String log = "Начата игра";
    String[] attacks;

    public GameUI(String title) {
        super(title);
        this.setBounds(400, 200, 800, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(panel1);

        PlayerEntity playerEntity = GameHandler.getPlayerEntity();
        attacks = new String[playerEntity.getAttackTypes().size()];
        for(int i = 0; playerEntity.getAttackTypes().size() > i; i++) {
            attacks[i] = playerEntity.getAttackTypes().get(i).getName();
        }
        list1.setListData(attacks);
        list1.setSelectedIndex(234);

        textArea1.setText(log);
        атакаButton.addActionListener(e -> GameHandler.attackStep());
    }

    public void logAdd(String message) {
        log = log + "\n" + message;
        textArea1.setText(log);
    }

    public void update() {
        PlayerEntity playerEntity = GameHandler.getPlayerEntity();
        attacks = new String[playerEntity.getAttackTypes().size()];
        for(int i = 0; playerEntity.getAttackTypes().size() > i; i++) {
            attacks[i] = playerEntity.getAttackTypes().get(i).getName();
        }
        list1.setListData(attacks);
        System.out.println(list1.getSelectedIndex());
        if (list1.getSelectedIndex() <= 0) {
            list1.setSelectedIndex(1);
        } else {
            list1.setSelectedIndex(list1.getSelectedIndex());
        }
        System.out.println(list1.getSelectedIndex());
        textArea2_1.setText("Имя: " + playerEntity.getName() + "\n" +
                            "Здоровье: " + playerEntity.getHealth() + "/" + playerEntity.getMaxHealth() + "\n" +
                            "Мана: " + playerEntity.getMana() + "/" + playerEntity.getMaxMana() + "\n" +
                            "Уровень: " + playerEntity.getSpecifications().getLevel());
        textArea2_2.setText("Живучесть: " + playerEntity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + playerEntity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + playerEntity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + playerEntity.getSpecifications().getLuck());
        Entity entity = GameHandler.getCurrentEntity();
        textArea3_1.setText("Имя: " + entity.getName() + "\n" +
                            "Здоровье: " + entity.getHealth() + "/" + entity.getMaxHealth() + "\n" +
                            "Мана: " + entity.getMana() + "/" + entity.getMaxMana() + "\n" +
                            "Уровень: " + entity.getSpecifications().getLevel());
        textArea3_2.setText("Живучесть: " + entity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + entity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + entity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + entity.getSpecifications().getLuck());
    }
}
