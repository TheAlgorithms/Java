package com.thealgorithms.stacks;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

public class MaximumMinimumWindowTest {

    @Test
    void testDocumentedExample() {
        int[] arr = {10, 20, 30, 50, 10, 70, 30};
        assertArrayEquals(new int[] {70, 30, 20, 10, 10, 10, 10}, MaximumMinimumWindow.calculateMaxOfMin(arr, arr.length));
    }

    @Test
    void testSingleElement() {
        assertArrayEquals(new int[] {5}, MaximumMinimumWindow.calculateMaxOfMin(new int[] {5}, 1));
        assertArrayEquals(new int[] {-3}, MaximumMinimumWindow.calculateMaxOfMin(new int[] {-3}, 1));
    }

    @Test
    void testNegativeValues() {
        int[] arr = {-1, -2, -3};
        assertArrayEquals(new int[] {-1, -2, -3}, MaximumMinimumWindow.calculateMaxOfMin(arr, arr.length));
    }

    @Test
    void testMixedValues() {
        int[] arr = {3, -1, 4, -2};
        assertArrayEquals(new int[] {4, -1, -1, -2}, MaximumMinimumWindow.calculateMaxOfMin(arr, arr.length));
    }

    @Test
    void testDuplicates() {
        int[] arr = {5, 5, 5};
        assertArrayEquals(new int[] {5, 5, 5}, MaximumMinimumWindow.calculateMaxOfMin(arr, arr.length));
    }

    @Test
    void testResultLengthMatchesArrayLength() {
        int[] arr = {2, 1, 4, 3};
        assertArrayEquals(new int[] {4, 3, 1, 1}, MaximumMinimumWindow.calculateMaxOfMin(arr, arr.length));
    }
}
