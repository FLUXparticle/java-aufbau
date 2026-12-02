package com.example.swing;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class TextTausch extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;

    public TextTausch() {
        setTitle("Text-Tausch");
        setSize(280, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("Eingabe:"));
        tfInput = new JTextField(15);
        tfInput.addActionListener(this::swap);
        add(tfInput);

        add(new JLabel("Ausgabe:"));
        tfOutput = new JTextField(15);
        tfOutput.addActionListener(this::swap);
        add(tfOutput);
    }

    private void swap(ActionEvent event) {
        String input = tfInput.getText();
        String output = tfOutput.getText();
        tfInput.setText(output);
        tfOutput.setText(input);
    }

    public static void main(String[] args) {
        JFrame frame = new TextTausch();
        frame.setVisible(true);
    }
}
