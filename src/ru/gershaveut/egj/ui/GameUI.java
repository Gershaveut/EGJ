package ru.gershaveut.egj.ui;

import ru.gershaveut.egj.GameHandler;
import ru.gershaveut.egj.entity.Entity;
import ru.gershaveut.egj.entity.PlayerEntity;

import javax.swing.*;

public class GameUI extends JFrame {
    private JTextArea gameLog;
    private JButton attackButton;
    private JList attacksList;
    private JButton button2;
    private JList list2;
    private JTextArea playerInfo;
    private JButton button3;
    private JButton button4;
    private JList list3;
    private JList list4;
    private JButton button5;
    private JPanel panel1;
    private JTabbedPane tabbedPane1;
    private JTextArea playerStats;
    private JTextArea entityInfo;
    private JTextArea entityStats;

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
        attacksList.setListData(attacks);
        attacksList.setSelectedIndex(0);

        gameLog.setText(log);
        attackButton.addActionListener(e -> GameHandler.attackStep());
    }

    public void logAdd(String message) {
        log = log + "\n" + message;
        gameLog.setText(log);
    }

    public void update() {
        PlayerEntity playerEntity = GameHandler.getPlayerEntity();
        playerInfo.setText( "Имя: " + playerEntity.getName() + "\n" +
                            "Здоровье: " + playerEntity.getHealth() + "/" + playerEntity.getMaxHealth() + "\n" +
                            "Мана: " + playerEntity.getMana() + "/" + playerEntity.getMaxMana() + "\n" +
                            "Уровень: " + playerEntity.getSpecifications().getLevel());
        playerStats.setText("Живучесть: " + playerEntity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + playerEntity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + playerEntity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + playerEntity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + playerEntity.getSpecifications().getLuck());

        Entity entity = GameHandler.getCurrentEntity();
        entityInfo.setText( "Имя: " + entity.getName() + "\n" +
                            "Здоровье: " + entity.getHealth() + "/" + entity.getMaxHealth() + "\n" +
                            "Мана: " + entity.getMana() + "/" + entity.getMaxMana() + "\n" +
                            "Уровень: " + entity.getSpecifications().getLevel());
        entityStats.setText("Живучесть: " + entity.getSpecifications().getHealthPower() + "\n" +
                            "Ученость: " + entity.getSpecifications().getManaPower() + "\n" +
                            "Сила: " + entity.getSpecifications().getPower() + "\n" +
                            "Сопротивление: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Концитрация: " + entity.getSpecifications().getConcentration() + "\n" +
                            "Удача: " + entity.getSpecifications().getLuck());
    }
}
