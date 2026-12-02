package com.example.pferderennen.model;

public class PferderennenModel {

    private Anzeige anzeige;
    private Pferd[] pferde;
    private int wartezeit;

    public PferderennenModel(Anzeige anzeige) {
        this(anzeige, 100);
    }

    public PferderennenModel(Anzeige anzeige, boolean wartezeitAktiv) {
        this(anzeige, wartezeitAktiv ? 100 : 0);
    }

    public PferderennenModel(Anzeige anzeige, int wartezeit) {
        this.anzeige = anzeige;
        this.wartezeit = wartezeit;

        pferde = new Pferd[] {
                new Pferd("Joe Law"),
                new Pferd("L. B. J."),
                new Pferd("Herr Washburn"),
                new Pferd("Frl. Karen"),
                new Pferd("Fröhlich"),
                new Pferd("Pferd Nr. 6"),
                new Pferd("Versteife nicht"),
                new Pferd("Mitternacht")
        };

        int summeStaerken = 0;
        for (int i = 0; i < pferde.length; i++) {
            summeStaerken += pferde[i].getStaerke();
        }

        for (int i = 0; i < pferde.length; i++) {
            pferde[i].berechneQuote(summeStaerken);
        }
    }

    public Pferd[] getPferde() {
        return pferde;
    }

    public void run() {
        boolean rennenBeendet = false;
        int gewinner = -1;
        while (!rennenBeendet) {

            if (wartezeit > 0) {
                try {
                    Thread.sleep(wartezeit);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            for (int i = 0; i < pferde.length; i++) {
                pferde[i].lauf();
            }

            for (int i = 0; i < pferde.length; i++) {
                if (pferde[i].getMeter() >= 1000) {
                    gewinner = i;
                    rennenBeendet = true;
                }
            }

            anzeige.rennenAnzeigen(pferde);

        }

        if (gewinner >= 0) {
            anzeige.gewinnerAnzeigen(pferde[gewinner]);
        }
    }

}
