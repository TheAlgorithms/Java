package com.thealgorithms.sorts;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AmericanFlagSortTest {

    @Test
    void sortsUnsortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5},
                AmericanFlagSort.sort(new int[] {5, 3, 1, 4, 2}));
    }

    @Test
    void sortsMultiDigitNumbers() {
        assertArrayEquals(new int[] {1, 10, 100, 1000},
                AmericanFlagSort.sort(new int[] {1000, 100, 10, 1}));
    }

    @Test
    void sortsAlreadySortedArray() {
        assertArrayEquals(new int[] {1, 2, 3},
                AmericanFlagSort.sort(new int[] {1, 2, 3}));
    }

    @Test
    void sortsReverseSortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4},
                AmericanFlagSort.sort(new int[] {4, 3, 2, 1}));
    }

    @Test
    void sortsArrayWithDuplicates() {
        assertArrayEquals(new int[] {2, 2, 5, 5, 9},
                AmericanFlagSort.sort(new int[] {5, 2, 9, 2, 5}));
    }

    @Test
    void sortsArrayWithZeros() {
        assertArrayEquals(new int[] {0, 0, 1, 7},
                AmericanFlagSort.sort(new int[] {7, 0, 1, 0}));
    }

    @Test
    void sortsSingleElementArray() {
        assertArrayEquals(new int[] {42},
                AmericanFlagSort.sort(new int[] {42}));
    }

    @Test
    void sortsEmptyArray() {
        assertArrayEquals(new int[] {},
                AmericanFlagSort.sort(new int[] {}));
    }

    @Test
    void sortsLargeValues() {
        assertArrayEquals(new int[] {123, 4567, 89012, 999999},
                AmericanFlagSort.sort(new int[] {999999, 123, 89012, 4567}));
    }

    @Test
    void throwsOnNegativeInput() {
        assertThrows(IllegalArgumentException.class,
                () -> AmericanFlagSort.sort(new int[] {3, -1, 2}));
    }
}
