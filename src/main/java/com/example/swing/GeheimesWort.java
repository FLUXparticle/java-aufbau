package com.example.swing;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class GeheimesWort extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;
    private int fehlversuche = 0;

    public GeheimesWort() {
        setTitle("Geheimes Wort");
        setSize(280, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("Eingabe:"));
        tfInput = new JTextField(15);
        tfInput.addActionListener(this::checkWord);
        add(tfInput);

        add(new JLabel("Ausgabe:"));
        tfOutput = new JTextField(15);
        tfOutput.setEditable(false);
        add(tfOutput);
    }

    private void checkWord(ActionEvent event) {
        String input = tfInput.getText();
        if (input.equals("Geheim")) {
            tfOutput.setText("Richtig!");
        } else {
            fehlversuche++;
            tfOutput.setText("Falsch!");
        }

        if (fehlversuche >= 3) {
            tfOutput.setText("Verloren");
            tfInput.setEditable(false);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new GeheimesWort();
        frame.setVisible(true);
    }
}
