package com.thealgorithms.others;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class DammTest {

    @ParameterizedTest
    @CsvSource({"572, 5724", "0, 00", "1, 13", "00572, 005724"})
    void addsCheckDigit(String digits, String expected) {
        assertEquals(expected, Damm.addDammChecksum(digits));
    }

    @ParameterizedTest
    @ValueSource(strings = {"5724", "005724", "0", "00", "13"})
    void acceptsValidNumbers(String digits) {
        assertTrue(Damm.dammCheck(digits));
    }

    @ParameterizedTest
    @ValueSource(strings = {"5723", "5824", "7524", "1"})
    void rejectsInvalidNumbers(String digits) {
        assertFalse(Damm.dammCheck(digits));
    }

    @Test
    void detectsEverySingleDigitError() {
        for (int number = 0; number < 1000; number++) {
            String valid = Damm.addDammChecksum(String.format("%03d", number));
            for (int i = 0; i < valid.length(); i++) {
                for (char digit = '0'; digit <= '9'; digit++) {
                    if (digit == valid.charAt(i)) {
                        continue;
                    }
                    char[] corrupted = valid.toCharArray();
                    corrupted[i] = digit;
                    assertFalse(Damm.dammCheck(new String(corrupted)), () -> valid + " -> " + new String(corrupted));
                }
            }
        }
    }

    @Test
    void detectsEveryAdjacentTransposition() {
        for (int number = 0; number < 1000; number++) {
            String valid = Damm.addDammChecksum(String.format("%03d", number));
            for (int i = 0; i + 1 < valid.length(); i++) {
                if (valid.charAt(i) == valid.charAt(i + 1)) {
                    continue;
                }
                char[] swapped = valid.toCharArray();
                swapped[i] = valid.charAt(i + 1);
                swapped[i + 1] = valid.charAt(i);
                assertFalse(Damm.dammCheck(new String(swapped)), () -> valid + " -> " + new String(swapped));
            }
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "12a4", "-572", "57 24", "5.7"})
    void rejectsNonDigitInput(String input) {
        assertThrows(IllegalArgumentException.class, () -> Damm.dammCheck(input));
        assertThrows(IllegalArgumentException.class, () -> Damm.addDammChecksum(input));
    }

    @Test
    void rejectsNullInput() {
        assertThrows(NullPointerException.class, () -> Damm.dammCheck(null));
        assertThrows(NullPointerException.class, () -> Damm.addDammChecksum(null));
    }
}
