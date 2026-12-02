package com.example.zahlen.model;

public class ZahlenratenModel {
    private int zahl;
    private int versuche;
    private State state;

    public ZahlenratenModel() {
        this((int) (Math.random() * 1000) + 1);
    }

    ZahlenratenModel(int zahl) {
        if (zahl < 1 || zahl > 1000) {
            throw new IllegalArgumentException("Zahl muss zwischen 1 und 1000 liegen.");
        }
        this.zahl = zahl;
        versuche = 0;
    }

    public State play(String input) {
        if (state == State.CORRECT || state == State.GAME_OVER) {
            return state;
        }

        int tipp = Integer.parseInt(input);
        if (tipp < 1 || tipp > 1000) {
            throw new IllegalArgumentException("Zahl muss zwischen 1 und 1000 liegen.");
        }
        versuche++;
        int diff = tipp - zahl;
        if (diff < -100) {
            state = State.WAY_TOO_SMALL;
        } else if (diff < 0) {
            state = State.TOO_SMALL;
        } else if (diff > 100) {
            state = State.WAY_TOO_BIG;
        } else if (diff > 0) {
            state = State.TOO_BIG;
        } else {
            state = State.CORRECT;
        }

        /* Alternative ab Java 21: Pattern Matching mit Guards
        state = switch (Integer.valueOf(diff)) {
            case Integer d when d < -100 -> State.WAY_TOO_SMALL;
            case Integer d when d < 0 -> State.TOO_SMALL;
            case Integer d when d > 100 -> State.WAY_TOO_BIG;
            case Integer d when d > 0 -> State.TOO_BIG;
            default -> State.CORRECT;
        };
        */

        if (versuche >= 10 && state != State.CORRECT) {
            state = State.GAME_OVER;
        }
        return state;
    }
}
