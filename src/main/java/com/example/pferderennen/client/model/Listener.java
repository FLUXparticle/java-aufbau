package com.example.pferderennen.client.model;

public interface Listener {
    void pferdeAnzeigen(String[] namen, double[] quoten);
    void rennenAnzeigen(int[] meter);
    void gewinnerAnzeigen(int nummer);
    void verbindungsFehler(String message);
}
