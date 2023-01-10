package ru.gershaveut.egj.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import ru.gershaveut.egj.GameHandler;
import ru.gershaveut.egj.entity.PlayerEntity;
import ru.gershaveut.egj.entity.Specifications;
import ru.gershaveut.egj.entity.attack.AttackType;
import ru.gershaveut.egj.entity.attack.AttackTypes;
import ru.gershaveut.egj.entity.playerClass.PlayerClass;
import ru.gershaveut.egj.entity.playerClass.PlayerClasses;

public class ClassSelection extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JList classesList;
    private JTable statsTable;
    private JTextField nameField;

    private static final Object[] columnsHeader = new String[] {"Характеристика", "Значение"};
    private static final Object[][] array = new Object[][] {
            { "Здоровье" , null },
            { "Мана"  , null },
            { "Сила", null },
            { "Сопротивление"  , null },
            { "Концитрация"  , null },
            { "Удача"  , null },
            { "Уровень"  , null }};
    private String playerName = "Игрок";

    public ClassSelection(String title) {
        super((Frame) null, title);
        setBounds(400, 200, 400, 200);
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        //classesList.setListData(new String[]{"Воин", "Маг"});

        ArrayList<String> playerClassesNames = new ArrayList<>();
        for (PlayerClass playerClass : PlayerClasses.playerClasses) {
            playerClassesNames.add(playerClass.getName());
        }

        classesList.setListData(playerClassesNames.toArray());
        classesList.setSelectedIndex(0);
        classesList.addListSelectionListener(e -> {
            listChanged();
        });
        listChanged();

        buttonOK.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });

        buttonCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        });

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
    }

    private void onOK() {
        if (!Objects.equals(nameField.getText().trim(), "")) {
            playerName = nameField.getText().trim();
        }

        GameHandler.startGame(new PlayerEntity(playerName, PlayerClasses.playerClasses.get(classesList.getSelectedIndex()).getSpecifications(), PlayerClasses.playerClasses.get(classesList.getSelectedIndex()).getAttackTypes()));
        dispose();
    }

    private void onCancel() {
        System.exit(0);
    }

    private void listChanged() {
        Specifications specifications = PlayerClasses.playerClasses.get(classesList.getSelectedIndex()).getSpecifications();
        array[0][1] = specifications.getHealthPower() * 10;
        array[1][1] = specifications.getManaPower() * 10;
        array[2][1] = specifications.getPower();
        array[3][1] = specifications.getProtection();
        array[4][1] = specifications.getConcentration();
        array[5][1] = specifications.getLuck();
        array[6][1] = specifications.getLevel();

        statsTable.updateUI();
    }

    private void createUIComponents() {
        statsTable = new JTable(array, columnsHeader);
    }
}
