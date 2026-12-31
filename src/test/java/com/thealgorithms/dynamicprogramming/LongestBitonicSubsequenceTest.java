package com.thealgorithms.dynamicprogramming;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LongestBitonicSubsequenceTest {

    @Test
    void testNormalArray() {
        int[] array = {1, 11, 2, 10, 4, 5, 2, 1};
        assertEquals(6, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testIncreasingArray() {
        int[] array = {1, 2, 3, 4, 5};
        assertEquals(5, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testDecreasingArray() {
        int[] array = {5, 4, 3, 2, 1};
        assertEquals(5, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testDuplicateElements() {
        int[] array = {1, 2, 2, 3, 2, 1};
        assertEquals(5, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testSingleElement() {
        int[] array = {10};
        assertEquals(1, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testEmptyArray() {
        int[] array = {};
        assertEquals(0, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testAllEqualElements() {
        int[] array = {4, 4, 4, 4};
        assertEquals(1, LongestBitonicSubsequence.longestBitonicSubsequence(array));
    }

    @Test
    void testNullArray() {
        assertThrows(IllegalArgumentException.class, () -> LongestBitonicSubsequence.longestBitonicSubsequence(null));
    }
}
