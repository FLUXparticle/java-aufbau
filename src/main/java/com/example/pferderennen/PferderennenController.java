package com.example.pferderennen;

import com.example.pferderennen.model.*;

import java.awt.*;
import java.awt.event.*;

public class PferderennenController implements Anzeige {

    PferderennenView view;
    PferderennenModel rennen;

    public PferderennenController() {
        this(new PferderennenView());
    }

    public PferderennenController(PferderennenView view) {
        this.view = view;
        this.rennen = new PferderennenModel(this);
        init();
    }

    private void init() {
        pferdeAnzeigen(rennen.getPferde());
        view.btnStart.addActionListener(this::startRennen);
    }

    public PferderennenView getView() {
        return view;
    }

    public PferderennenModel getRennen() {
        return rennen;
    }

    public void startRennen(ActionEvent event) {
        view.btnStart.setEnabled(false);
        new Thread(this::run).start();
    }

    public void run() {
        rennen.run();
    }

    @Override
    public void pferdeAnzeigen(Pferd[] pferde) {
        for (int i = 0; i < pferde.length && i < view.pferdeButtons.length; i++) {
            view.pferdeButtons[i].setText(pferde[i].getName());
            view.pferdeButtons[i].setLocation(20, 70 + i * 40);
        }
    }

    @Override
    public void rennenAnzeigen(Pferd[] pferde) {
        for (int i = 0; i < pferde.length && i < view.pferdeButtons.length; i++) {
            view.pferdeButtons[i].setLocation(20 + pferde[i].getMeter(), 70 + i * 40);
        }
    }

    @Override
    public void gewinnerAnzeigen(Pferd gewinner) {
        view.setTitle("Pferderennen - Gewinner: " + gewinner.getName() + "!");
        for (int i = 0; i < view.pferdeButtons.length; i++) {
            if (view.pferdeButtons[i].getText().equals(gewinner.getName())) {
                view.pferdeButtons[i].setBackground(Color.GREEN);
                view.pferdeButtons[i].setOpaque(true);
            }
        }
    }

    public static void main(String[] args) {
        PferderennenController controller = new PferderennenController();
        controller.view.setVisible(true);
    }

}
