package com.example.geheim;

public class Model {
    private static final String GEHEIM = "Geheim";
    private int counter;
    public Model() {
        counter = 0;
    }
    public String play(String input) {
        String output;
        if (input.equals(GEHEIM)) {
            output = "Richtig!";
        } else {
            output = "Falsch!";
            counter++;
        }
        if (counter >= 3) {
            output = "Verloren!";
        }
        return output;
    }
    public static void main(String[] args) {
        Model model = new Model();
        System.out.println(model.play("Test1"));
        System.out.println(model.play("Test2"));
        System.out.println(model.play("Test3"));
        System.out.println(model.play("Geheim"));
    }
}
