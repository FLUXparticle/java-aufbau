package com.example.lotto;

public class Lotto {
    public static long choose(int kugeln, int ziehungen) {
        if (kugeln < 0 || ziehungen < 0 || ziehungen > kugeln) {
            throw new IllegalArgumentException("Ungültige Anzahl Kugeln oder Ziehungen.");
        }
        long ergebnis = 1;
        for (int i = 1; i <= ziehungen; i++) {
            ergebnis *= kugeln - i + 1;
            ergebnis /= i;
        }
        return ergebnis;
    }
}
