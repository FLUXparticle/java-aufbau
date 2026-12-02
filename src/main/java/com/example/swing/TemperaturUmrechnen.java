package com.example.swing;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class TemperaturUmrechnen extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;

    public TemperaturUmrechnen() {
        setTitle("Temperatur umrechnen");
        setSize(280, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(new JLabel("Fahrenheit:"));
        tfInput = new JTextField(15);
        tfInput.addActionListener(this::toCelsius);
        add(tfInput);

        add(new JLabel("Celsius:"));
        tfOutput = new JTextField(15);
        tfOutput.addActionListener(this::toFahrenheit);
        add(tfOutput);
    }

    private void toCelsius(ActionEvent event) {
        try {
            double fahrenheit = Double.parseDouble(tfInput.getText());
            double celsius = (fahrenheit - 32) * 5 / 9;
            tfOutput.setText(Double.toString(celsius));
        } catch (NumberFormatException e) {
            tfOutput.setText("Ungültige Zahl!");
        }
    }

    private void toFahrenheit(ActionEvent event) {
        try {
            double celsius = Double.parseDouble(tfOutput.getText());
            double fahrenheit = celsius * 1.8 + 32;
            tfInput.setText(Double.toString(fahrenheit));
        } catch (NumberFormatException e) {
            tfInput.setText("Ungültige Zahl!");
        }
    }

    public static void main(String[] args) {
        JFrame frame = new TemperaturUmrechnen();
        frame.setVisible(true);
    }
}
