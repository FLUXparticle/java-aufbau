package com.example.zahlen;

import com.example.zahlen.model.ZahlenratenModel;
import com.example.zahlen.model.State;

import java.awt.Color;
import java.awt.event.ActionEvent;

public class ZahlenratenController {
    private ZahlenratenView view;
    private ZahlenratenModel model;

    public ZahlenratenController() {
        view = new ZahlenratenView();
        model = new ZahlenratenModel();
        view.tfInput.addActionListener(this::input);
    }

    private void input(ActionEvent event) {
        String input = view.tfInput.getText();
        try {
            State state = model.play(input);
            view.tfOutput.setText(state.getText());
            Color color = switch (state) {
                case WAY_TOO_SMALL -> Color.PINK;
                case TOO_SMALL -> Color.RED;
                case WAY_TOO_BIG -> Color.CYAN;
                case TOO_BIG -> Color.BLUE;
                case CORRECT -> Color.GREEN;
                case GAME_OVER -> Color.BLACK;
            };
            view.getContentPane().setBackground(color);
            if (state == State.CORRECT || state == State.GAME_OVER) {
                view.tfInput.setEditable(false);
            }
        } catch (IllegalArgumentException e) {
            view.tfOutput.setText(e.getMessage());
        }
    }

    public static void main(String[] args) {
        ZahlenratenController controller = new ZahlenratenController();
        controller.view.setVisible(true);
    }
}
