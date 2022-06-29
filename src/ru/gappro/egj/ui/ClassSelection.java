package ru.gappro.egj.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import ru.gappro.egj.GameHandler;
import ru.gappro.egj.entity.Specifications;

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
            { "Защита"  , null },
            { "Концитрация"  , null },
            { "Удача"  , null }};
    private final Specifications warrior = new Specifications(8,5,6,4,3,4);
    private final Specifications mage = new Specifications(7,6,3,4,5,5);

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
        GameHandler.startGame(textField1.getText(), getSpecifications());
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
            }
            case (1) -> {
                array[0][1] = mage.getHealthPower() * 10;
                array[1][1] = mage.getManaPower() * 10;
                array[2][1] = mage.getPower();
                array[3][1] = mage.getProtection();
                array[4][1] = mage.getConcentration();
                array[5][1] = mage.getLuck();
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
