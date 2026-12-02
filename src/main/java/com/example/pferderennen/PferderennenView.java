package com.example.pferderennen;

import javax.swing.*;

public class PferderennenView extends JFrame {

    JButton btnStart;
    JButton[] pferdeButtons;

    public PferderennenView() {
        setTitle("Pferderennen");
        setSize(1200, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        btnStart = new JButton("Start");
        btnStart.setLocation(20, 20);
        btnStart.setSize(120, 30);
        add(btnStart);

        pferdeButtons = new JButton[8];
        for (int i = 0; i < pferdeButtons.length; i++) {
            pferdeButtons[i] = new JButton();
            pferdeButtons[i].setLocation(20, 70 + i * 40);
            pferdeButtons[i].setSize(140, 30);
            add(pferdeButtons[i]);
        }
    }

    public JButton getBtnStart() {
        return btnStart;
    }


    public JButton[] getPferdeButtons() {
        return pferdeButtons;
    }


    public static void main(String[] args) {
        PferderennenView frame = new PferderennenView();
        frame.setVisible(true);
    }

}
