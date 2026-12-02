package com.example.swing;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class EchoBeideFelder extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;

    public EchoBeideFelder() {
        setTitle("Echo für beide Felder");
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
        tfOutput.addActionListener(this::repeatBack);
        add(tfOutput);
    }

    private void repeat(ActionEvent event) {
        String input = tfInput.getText();
        tfOutput.setText(input);
    }

    private void repeatBack(ActionEvent event) {
        String input = tfOutput.getText();
        tfInput.setText(input);
    }

    public static void main(String[] args) {
        JFrame frame = new EchoBeideFelder();
        frame.setVisible(true);
    }
}
