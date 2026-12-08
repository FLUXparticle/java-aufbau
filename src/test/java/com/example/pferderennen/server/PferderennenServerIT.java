package com.example.pferderennen.server;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class PferderennenServerIT {
    private static String adresse;

    @BeforeAll
    static void warteAufServer() throws Exception {
        adresse = "http://localhost:" + System.getProperty("pferderennen.port", "18080");
        for (int i = 0; i < 100; i++) {
            try (var input = new URL(adresse + "/pferde").openStream()) {
                input.readAllBytes();
                return;
            } catch (IOException e) {
                Thread.sleep(50);
            }
        }
        fail("Testserver ist nicht erreichbar: " + adresse);
    }

    @Test
    void liefertGenauAchtPferde() throws Exception {
        URL url = new URL(adresse + "/pferde");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                url.openStream(), StandardCharsets.UTF_8))) {
            int anzahl = 0;
            while (reader.readLine() != null) {
                anzahl++;
            }
            assertEquals(8, anzahl);
        }
    }
}
