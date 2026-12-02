package com.example.pferderennen;

import com.example.pferderennen.model.*;

import java.util.Scanner;

public class ConsoleController implements Anzeige {

    private PferderennenModel rennen;

    public ConsoleController() {
        rennen = new PferderennenModel(this);
    }

    public PferderennenModel getRennen() {
        return rennen;
    }

    public void pferdeAnzeigen() {
        pferdeAnzeigen(rennen.getPferde());
    }

    @Override
    public void pferdeAnzeigen(Pferd[] pferde) {
        for (int i = 0; i < pferde.length; i++) {
            System.out.println(pferde[i]);
        }
    }

    @Override
    public void rennenAnzeigen(Pferd[] pferde) {
        for (int i = 0; i < 10; i++) {
            System.out.println();
        }

        for (int i = 0; i < pferde.length; i++) {
            System.out.printf("%20s ", pferde[i].getName());
            for (int m = 0; m < pferde[i].getMeter() / 20; m++) {
                System.out.print('.');
            }
            System.out.println();
        }
    }

    @Override
    public void gewinnerAnzeigen(Pferd gewinner) {
        System.out.println("Gewinner:\n" + gewinner);
    }

    public static void main(String[] args) {
        ConsoleController controller = new ConsoleController();

        // Pferde anzeigen
        controller.pferdeAnzeigen();

        // Auf ENTER warten
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Los?");
        sc.nextLine();

        // Rennen starten
        controller.rennen.run();
    }

}
