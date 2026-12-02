package com.example.geheim;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    private Model model = new Model();

    @Test
    void richtigesWort() {
        assertEquals("Richtig!", model.play("Geheim"));
    }

    @Test
    void falschesWort() {
        assertEquals("Falsch!", model.play("Test"));
        assertEquals("Falsch!", model.play("geheim"));
    }

    @Test
    void dritterFehlerVerliertDasSpiel() {
        assertEquals("Falsch!", model.play("A"));
        assertEquals("Falsch!", model.play("B"));
        assertEquals("Verloren!", model.play("C"));
        assertEquals("Verloren!", model.play("Geheim"));
    }

    @Test
    void richtigeEingabeZaehltNichtAlsFehler() {
        model.play("A");
        assertEquals("Richtig!", model.play("Geheim"));
        assertEquals("Falsch!", model.play("B"));
        assertEquals("Verloren!", model.play("C"));
    }
}
