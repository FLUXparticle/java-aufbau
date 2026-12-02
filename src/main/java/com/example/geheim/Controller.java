package com.example.geheim;

import java.awt.event.ActionEvent;

public class Controller {
    private View view;
    private Model model;
    public Controller() {
        this.view = new View();
        this.model = new Model();
        view.tfInput.addActionListener(this::input);
    }
    private void input(ActionEvent event) {
        String input = view.tfInput.getText();
        String output = model.play(input);
        view.tfOutput.setText(output);
    }
    public static void main(String[] args) {
        Controller controller = new Controller();
        controller.view.setVisible(true);
    }
}
