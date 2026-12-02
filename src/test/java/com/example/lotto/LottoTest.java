package com.example.lotto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LottoTest {
    @Test
    void sechsAus49() {
        assertEquals(13_983_816L, Lotto.choose(49, 6));
    }

    @Test
    void euroJackpotAusDemSkript() {
        long chance = Lotto.choose(50, 5) * Lotto.choose(10, 2);
        assertEquals(95_344_200L, chance);
    }

    @Test
    void keineKugelZiehen() {
        assertEquals(1L, Lotto.choose(49, 0));
    }

    @Test
    void alleKugelnZiehen() {
        assertEquals(1L, Lotto.choose(6, 6));
    }

    @Test
    void ergebnisGroesserAlsInt() {
        assertEquals(137_846_528_820L, Lotto.choose(40, 20));
    }

    @Test
    void ungueltigeParameter() {
        assertThrows(IllegalArgumentException.class, () -> Lotto.choose(5, 6));
        assertThrows(IllegalArgumentException.class, () -> Lotto.choose(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> Lotto.choose(5, -1));
    }
}
