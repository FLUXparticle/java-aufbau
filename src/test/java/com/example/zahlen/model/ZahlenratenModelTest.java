package com.example.zahlen.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ZahlenratenModelTest {
    @ParameterizedTest
    @CsvSource({
        "1, WAY_TOO_SMALL",
        "399, WAY_TOO_SMALL",
        "400, TOO_SMALL",
        "499, TOO_SMALL",
        "500, CORRECT",
        "501, TOO_BIG",
        "600, TOO_BIG",
        "601, WAY_TOO_BIG",
        "1000, WAY_TOO_BIG"
    })
    void richtungUndEntfernung(String input, State expected) {
        ZahlenratenModel model = new ZahlenratenModel(500);
        assertEquals(expected, model.play(input));
    }

    @Test
    void zehnterFehlerBeendetDasSpiel() {
        ZahlenratenModel model = new ZahlenratenModel(500);
        for (int i = 0; i < 9; i++) {
            assertEquals(State.WAY_TOO_SMALL, model.play("1"));
        }
        assertEquals(State.GAME_OVER, model.play("1"));
        assertEquals(State.GAME_OVER, model.play("500"));
    }

    @Test
    void trefferImZehntenVersuchGewinnt() {
        ZahlenratenModel model = new ZahlenratenModel(500);
        for (int i = 0; i < 9; i++) {
            model.play("1");
        }
        assertEquals(State.CORRECT, model.play("500"));
        assertEquals(State.CORRECT, model.play("1"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abc", "", "1.5", "0", "1001"})
    void ungueltigeEingabeVerbrauchtKeinenVersuch(String input) {
        ZahlenratenModel model = new ZahlenratenModel(500);
        assertThrows(IllegalArgumentException.class, () -> model.play(input));
        for (int i = 0; i < 9; i++) {
            assertEquals(State.WAY_TOO_SMALL, model.play("1"));
        }
        assertEquals(State.CORRECT, model.play("500"));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 1000})
    void zielzahlAnDenGrenzen(int zahl) {
        ZahlenratenModel model = new ZahlenratenModel(zahl);
        assertEquals(State.CORRECT, model.play(Integer.toString(zahl)));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1001})
    void ungueltigeZielzahl(int zahl) {
        assertThrows(IllegalArgumentException.class, () -> new ZahlenratenModel(zahl));
    }
}
