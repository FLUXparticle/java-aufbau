package com.example.quadrat;

public class VerborgenesQuadrat {
    public static boolean concealedSquare(long x) {
        String str = Long.toString(x);
        if (str.length() != 19) {
            return false;
        }
        if (str.charAt(0) != '1') {
            return false;
        }
        if (str.charAt(2) != '2') {
            return false;
        }
        if (str.charAt(4) != '3') {
            return false;
        }
        if (str.charAt(6) != '4') {
            return false;
        }
        if (str.charAt(8) != '5') {
            return false;
        }
        if (str.charAt(10) != '6') {
            return false;
        }
        if (str.charAt(12) != '7') {
            return false;
        }
        if (str.charAt(14) != '8') {
            return false;
        }
        if (str.charAt(16) != '9') {
            return false;
        }
        if (str.charAt(18) != '0') {
            return false;
        }
        return true;
    }

    public static long findConcealedSquare() {
        // Das Quadrat endet auf 0, deshalb muss auch die gesuchte Zahl auf 0 enden.
        for (long zahl = 1_000_000_000L; zahl <= 2_000_000_000L; zahl += 10) {
            if (concealedSquare(zahl * zahl)) {
                return zahl;
            }
        }
        return -1;
    }
}
