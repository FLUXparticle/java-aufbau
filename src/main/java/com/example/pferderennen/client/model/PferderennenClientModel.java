package com.example.pferderennen.client.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class PferderennenClientModel {
    private String adresse;
    private Listener listener;

    public PferderennenClientModel(String adresse, Listener listener) {
        this.adresse = adresse;
        this.listener = listener;
    }

    private BufferedReader verbinde(String pfad) throws IOException {
        URL url = new URL(adresse + pfad);
        return new BufferedReader(new InputStreamReader(url.openStream(), StandardCharsets.UTF_8));
    }

    public void ladePferde() {
        new Thread(this::lesePferde).start();
    }

    private void lesePferde() {
        try (BufferedReader reader = verbinde("/pferde")) {
            List<String[]> zeilen = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                zeilen.add(line.split(";"));
            }
            String[] namen = new String[zeilen.size()];
            double[] quoten = new double[zeilen.size()];
            for (String[] felder : zeilen) {
                int nummer = Integer.parseInt(felder[0]);
                namen[nummer] = felder[1];
                quoten[nummer] = Double.parseDouble(felder[2]);
            }
            listener.pferdeAnzeigen(namen, quoten);
        } catch (IOException | IllegalArgumentException e) {
            listener.verbindungsFehler(e.getMessage());
        }
    }

    public void startThread() {
        new Thread(this::run).start();
    }

    private void run() {
        try (BufferedReader reader = verbinde("/start")) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith("data: ")) {
                    continue;
                }
                String[] felder = line.substring(6).split(";");
                if (felder[0].equals("UPDATE")) {
                    int[] meter = new int[felder.length - 1];
                    for (int i = 0; i < meter.length; i++) {
                        meter[i] = Integer.parseInt(felder[i + 1]);
                    }
                    listener.rennenAnzeigen(meter);
                } else if (felder[0].equals("WINNER")) {
                    listener.gewinnerAnzeigen(Integer.parseInt(felder[1]));
                    return;
                }
            }
            listener.verbindungsFehler("Verbindung ohne Rennergebnis beendet.");
        } catch (IOException | IllegalArgumentException e) {
            listener.verbindungsFehler(e.getMessage());
        }
    }
}
