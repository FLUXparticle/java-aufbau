package com.example.zahlen.model;

public enum State {
    WAY_TOO_SMALL("Zu klein! Weit weg."),
    TOO_SMALL("Zu klein! Nah dran."),
    WAY_TOO_BIG("Zu groß! Weit weg."),
    TOO_BIG("Zu groß! Nah dran."),
    CORRECT("Richtig!"),
    GAME_OVER("Verloren! 10 Versuche verbraucht.");

    private final String text;

    State(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
