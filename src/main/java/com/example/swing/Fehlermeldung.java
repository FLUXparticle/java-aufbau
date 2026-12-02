package com.example.swing;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class Fehlermeldung extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;

    public Fehlermeldung() {
        setTitle("Fehlermeldung");
        setSize(280, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("Eingabe:"));
        tfInput = new JTextField(15);
        tfInput.addActionListener(this::repeat);
        add(tfInput);

        add(new JLabel("Ausgabe:"));
        tfOutput = new JTextField(15);
        tfOutput.addActionListener(this::error);
        add(tfOutput);
    }

    private void repeat(ActionEvent event) {
        String input = tfInput.getText();
        tfOutput.setText(input);
    }

    private void error(ActionEvent event) {
        tfOutput.setText("Fehler!");
    }

    public static void main(String[] args) {
        JFrame frame = new Fehlermeldung();
        frame.setVisible(true);
    }
}
