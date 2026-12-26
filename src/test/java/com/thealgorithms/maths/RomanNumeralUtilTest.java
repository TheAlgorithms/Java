package com.thealgorithms.maths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class RomanNumeralUtilTest {

    @Test
    void testSingleDigits() {
        assertEquals("I", RomanNumeralUtil.generate(1));
        assertEquals("IV", RomanNumeralUtil.generate(4));
        assertEquals("V", RomanNumeralUtil.generate(5));
        assertEquals("IX", RomanNumeralUtil.generate(9));
    }

    @Test
    void testSubtractiveForms() {
        assertEquals("XL", RomanNumeralUtil.generate(40));
        assertEquals("XC", RomanNumeralUtil.generate(90));
        assertEquals("CD", RomanNumeralUtil.generate(400));
        assertEquals("CM", RomanNumeralUtil.generate(900));
        assertEquals("MCMXCIV", RomanNumeralUtil.generate(1994));
        assertEquals("MMXXVI", RomanNumeralUtil.generate(2026));
    }

    @Test
    void testRangeBoundaries() {
        assertEquals("MMMCMXCIX", RomanNumeralUtil.generate(3999));
        // The documented range goes up to 5999, past the usual 3999 limit.
        assertEquals("MMMM", RomanNumeralUtil.generate(4000));
        assertEquals("MMMMMCMXCIX", RomanNumeralUtil.generate(5999));
    }

    @Test
    void testOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralUtil.generate(0));
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralUtil.generate(-1));
        assertThrows(IllegalArgumentException.class, () -> RomanNumeralUtil.generate(6000));
    }
}
