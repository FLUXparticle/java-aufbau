package com.example.quadrat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class VerborgenesQuadratTest {
    @ParameterizedTest
    @ValueSource(longs = {1_020_304_050_607_080_900L, 1_929_394_959_697_989_990L})
    void passendeZiffernfolge(long zahl) {
        assertTrue(VerborgenesQuadrat.concealedSquare(zahl));
    }

    @ParameterizedTest
    @ValueSource(longs = {0, 123, -1_020_304_050_607_080_900L, 102_030_405_060_708_090L})
    void falscheLaengeOderNegativeZahl(long zahl) {
        assertFalse(VerborgenesQuadrat.concealedSquare(zahl));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 2, 4, 6, 8, 10, 12, 14, 16, 18})
    void falscheZifferAnFesterPosition(int position) {
        StringBuilder text = new StringBuilder("1020304050607080900");
        if (text.charAt(position) == '5') {
            text.setCharAt(position, '6');
        } else {
            text.setCharAt(position, '5');
        }
        long zahl = Long.parseLong(text.toString());
        assertFalse(VerborgenesQuadrat.concealedSquare(zahl));
    }

    @Test
    void findetGesuchteZahl() {
        long start = System.nanoTime();
        long zahl = VerborgenesQuadrat.findConcealedSquare();
        long dauer = System.nanoTime() - start;
        System.out.println("Suchdauer: " + dauer / 1_000_000 + " ms");

        assertEquals(1_389_019_170L, zahl);
        assertTrue(VerborgenesQuadrat.concealedSquare(zahl * zahl));
    }
}
