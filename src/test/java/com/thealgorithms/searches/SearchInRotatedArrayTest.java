package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SearchInRotatedArrayTest {

    @Test
    void testRotatedArray() {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(4, SearchInRotatedArray.search(arr, 0));
    }

    @Test
    void testNonRotatedArray() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        assertEquals(3, SearchInRotatedArray.search(arr, 4));
    }

    @Test
    void testTargetNotFound() {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(-1, SearchInRotatedArray.search(arr, 3));
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        assertEquals(-1, SearchInRotatedArray.search(arr, 5));
    }

    @Test
    void testNullArray() {
        assertEquals(-1, SearchInRotatedArray.search(null, 5));
    }

    @Test
    void testSingleElementFound() {
        int[] arr = {5};
        assertEquals(0, SearchInRotatedArray.search(arr, 5));
    }

    @Test
    void testSingleElementNotFound() {
        int[] arr = {5};
        assertEquals(-1, SearchInRotatedArray.search(arr, 10));
    }

    @Test
    void testTargetAtFirstIndex() {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(0, SearchInRotatedArray.search(arr, 4));
    }

    @Test
    void testTargetAtLastIndex() {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        assertEquals(6, SearchInRotatedArray.search(arr, 2));
    }

    @Test
    void testTargetAtRotationPivot() {
        int[] arr = {6, 7, 1, 2, 3, 4, 5};
        assertEquals(2, SearchInRotatedArray.search(arr, 1));
    }

    @Test
    void testNegativeElements() {
        int[] arr = {2, 3, 4, -5, -3, -1, 0};
        assertEquals(4, SearchInRotatedArray.search(arr, -3));
    }

    @Test
    void testTwoElementsRotated() {
        int[] arr = {2, 1};
        assertEquals(0, SearchInRotatedArray.search(arr, 2));
        assertEquals(1, SearchInRotatedArray.search(arr, 1));
    }

    @Test
    void testTargetInSortedRightHalf() {
        int[] arr = {6, 7, 1, 2, 3, 4, 5};
        assertEquals(5, SearchInRotatedArray.search(arr, 4));
    }

    @Test
    void testTargetGreaterThanRightBoundary() {
        int[] arr = {6, 7, 1, 2, 3, 4, 5};
        assertEquals(1, SearchInRotatedArray.search(arr, 7));
    }

    @Test
    void testTargetLessThanMiddleElement() {
        int[] arr = {6, 7, 1, 2, 3, 4, 5};
        assertEquals(2, SearchInRotatedArray.search(arr, 1));
    }
}
