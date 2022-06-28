package ru.gappro.egj.ui;

import javax.swing.*;

public class GameUi extends JFrame {
    private JTextArea textArea1;
    private JButton button1;
    private JList list1;
    private JButton button2;
    private JList list2;
    private JTextArea textArea2;
    private JTextArea textArea3;
    private JTextArea textArea4;
    private JButton button3;
    private JButton button4;
    private JList list3;
    private JList list4;
    private JButton button5;
    private JPanel panel1;

    public GameUi(String title) {
        super(title);
        this.setBounds(400, 200, 800, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setContentPane(panel1);
    }
}
