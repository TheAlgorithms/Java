package com.thealgorithms.strings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class UpperTest {

    @Test
    public void toUpperCase() {
        String input1 = "hello world";
        String input2 = "hElLo WoRlD";
        String input3 = "HELLO WORLD";
        assertEquals("HELLO WORLD", Upper.toUpperCase(input1));
        assertEquals("HELLO WORLD", Upper.toUpperCase(input2));
        assertEquals("HELLO WORLD", Upper.toUpperCase(input3));
    }

    @Test
    public void toUpperCaseWithEmptyString() {
        assertEquals("", Upper.toUpperCase(""));
    }

    @Test
    public void toUpperCaseWithNullThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> Upper.toUpperCase(null));
        assertEquals("Input string cannot be null", exception.getMessage());
    }
}
