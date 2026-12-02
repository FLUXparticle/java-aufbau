package com.example.pferderennen.model;

public interface Anzeige {

    void rennenAnzeigen(Pferd[] pferde);

    default void pferdeAnzeigen(Pferd[] pferde) {
    }

    default void gewinnerAnzeigen(Pferd gewinner) {
    }

}
