package com.example.zahlen;

import javax.swing.*;
import java.awt.FlowLayout;

public class ZahlenratenView extends JFrame {
    JTextField tfInput;
    JTextField tfOutput;
    public ZahlenratenView() {
        setTitle("Zahlenraten");
        setSize(400, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        add(new JLabel("Eingabe:"));
        tfInput = new JTextField(25);
        add(tfInput);
        add(new JLabel("Ausgabe:"));
        tfOutput = new JTextField(25);
        add(tfOutput);
    }
    public static void main(String[] args) {
        new ZahlenratenView().setVisible(true);
    }
}
