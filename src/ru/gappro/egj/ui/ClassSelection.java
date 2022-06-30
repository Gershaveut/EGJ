package ru.gappro.egj.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Objects;

import ru.gappro.egj.GameHandler;
import ru.gappro.egj.entity.PlayerEntity;
import ru.gappro.egj.entity.Specifications;
import ru.gappro.egj.entity.attack.AttackType;
import ru.gappro.egj.entity.attack.AttackTypes;

public class ClassSelection extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JButton buttonCancel;
    private JList list1;
    private JTable table1;
    private JTextField textField1;
    private static final Object[] columnsHeader = new String[] {"Характеристика", "Значение"};

    private static final Object[][] array = new Object[][] {
            { "Здоровье" , null },
            { "Мана"  , null },
            { "Сила", null },
            { "Сопротивление"  , null },
            { "Концитрация"  , null },
            { "Удача"  , null },
            { "Уровень"  , null }};
    private final Specifications warrior = new Specifications(8,5,6,4,3,4);
    private final Specifications mage = new Specifications(7,6,3,4,5,5);
    private String playerName = "Игрок";

    public ClassSelection(String title) {
        super((Frame) null, title);
        setBounds(400, 200, 400, 200);
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        listChanged();

        list1.setListData(new String[]{"Воин", "Маг"});
        list1.setSelectedIndex(0);

        list1.addListSelectionListener(e -> {
            listChanged();
        });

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
        if (!Objects.equals(textField1.getText().trim(), "")) {
            playerName = textField1.getText().trim();
        }
        ArrayList<AttackType> attackTypes = new ArrayList<>();
        attackTypes.add(AttackTypes.usual_blow);
        GameHandler.startGame(new PlayerEntity(playerName, getSpecifications(), attackTypes));
        dispose();
    }

    private void onCancel() {
        System.exit(0);
    }

    private void listChanged() {
        switch (list1.getSelectedIndex()) {
            default -> {
                array[0][1] = warrior.getHealthPower() * 10;
                array[1][1] = warrior.getManaPower() * 10;
                array[2][1] = warrior.getPower();
                array[3][1] = warrior.getProtection();
                array[4][1] = warrior.getConcentration();
                array[5][1] = warrior.getLuck();
                array[6][1] = warrior.getLevel();
            }
            case (1) -> {
                array[0][1] = mage.getHealthPower() * 10;
                array[1][1] = mage.getManaPower() * 10;
                array[2][1] = mage.getPower();
                array[3][1] = mage.getProtection();
                array[4][1] = mage.getConcentration();
                array[5][1] = mage.getLuck();
                array[6][1] = mage.getLevel();
            }
        }
        table1.updateUI();
    }

    private Specifications getSpecifications() {
        switch (list1.getSelectedIndex()) {
            default -> {
                return warrior;
            }
            case (1) -> {
                return mage;
            }
        }
    }

    private void createUIComponents() {
        table1 = new JTable(array, columnsHeader);
    }
}
