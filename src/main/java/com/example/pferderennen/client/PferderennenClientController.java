package com.example.pferderennen.client;

import com.example.pferderennen.PferderennenView;
import com.example.pferderennen.client.model.Listener;
import com.example.pferderennen.client.model.PferderennenClientModel;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionEvent;

public class PferderennenClientController implements Listener {
    private PferderennenView view;
    private PferderennenClientModel model;

    public PferderennenClientController(String adresse) {
        view = new PferderennenView();
        model = new PferderennenClientModel(adresse, this);
        view.getBtnStart().setEnabled(false);
        view.getBtnStart().addActionListener(this::startRennen);
        view.setVisible(true);
        model.ladePferde();
    }

    private void startRennen(ActionEvent event) {
        view.getBtnStart().setEnabled(false);
        view.setTitle("Pferderennen läuft");
        JButton[] buttons = view.getPferdeButtons();
        for (int i = 0; i < buttons.length; i++) {
            buttons[i].setBackground(null);
            buttons[i].setLocation(20, 70 + i * 40);
        }
        model.startThread();
    }

    @Override
    public void pferdeAnzeigen(String[] namen, double[] quoten) {
        JButton[] buttons = view.getPferdeButtons();
        for (int i = 0; i < namen.length; i++) {
            buttons[i].setText(namen[i]);
            buttons[i].setToolTipText("Quote: " + quoten[i]);
        }
        view.getBtnStart().setEnabled(true);
    }

    @Override
    public void rennenAnzeigen(int[] meter) {
        JButton[] buttons = view.getPferdeButtons();
        for (int i = 0; i < meter.length; i++) {
            buttons[i].setLocation(20 + meter[i], 70 + i * 40);
        }
    }

    @Override
    public void gewinnerAnzeigen(int nummer) {
        JButton button = view.getPferdeButtons()[nummer];
        button.setBackground(Color.GREEN);
        button.setOpaque(true);
        view.setTitle("Pferderennen - Gewinner: " + button.getText() + "!");
        model.ladePferde();
    }

    @Override
    public void verbindungsFehler(String message) {
        view.setTitle("Verbindungsfehler: " + message);
    }

    public static void main(String[] args) {
        new PferderennenClientController("http://localhost:8080");
    }
}
