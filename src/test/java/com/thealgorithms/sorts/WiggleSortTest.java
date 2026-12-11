package com.thealgorithms.sorts;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class WiggleSortTest {

    @Test
    void wiggleTestNumbersEven() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 2, 3, 4};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNumbersOdd() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 2, 3, 4, 5};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNumbersOddDuplicates() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {7, 2, 2, 2, 5};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNumbersOddMultipleDuplicates() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 1, 2, 2, 5};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNumbersEvenMultipleDuplicates() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 1, 2, 2, 2, 5};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNumbersEvenDuplicates() {
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 2, 4, 4};
        Integer[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestStrings() {
        WiggleSort wiggleSort = new WiggleSort();
        String[] values = {"a", "b", "d", "c"};
        String[] expected = values.clone();
        wiggleSort.sort(values);
        assertWiggleSorted(expected, values);
    }

    @Test
    void wiggleTestNonWiggleSortableOddArrayThrows() {
        // [1, 2, 2] is not wiggle-sortable: the median 2 appears ceil(3 / 2) = 2 times
        // but is not the smallest value, so sorting must fail instead of returning
        // a wrongly ordered array
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {1, 2, 2};
        assertThrows(IllegalArgumentException.class, () -> wiggleSort.sort(values));
    }

    @Test
    void wiggleTestTooManyDuplicatesThrows() {
        // more than half of the values are the same, which can never be wiggle-sorted
        WiggleSort wiggleSort = new WiggleSort();
        Integer[] values = {2, 2, 2, 1};
        assertThrows(IllegalArgumentException.class, () -> wiggleSort.sort(values));
    }

    private static <T extends Comparable<T>> void assertWiggleSorted(T[] expectedElements, T[] actual) {
        T[] sortedExpected = expectedElements.clone();
        T[] sortedActual = actual.clone();
        Arrays.sort(sortedExpected);
        Arrays.sort(sortedActual);
        assertArrayEquals(sortedExpected, sortedActual);

        for (int i = 0; i < actual.length - 1; i++) {
            final int idx = i;
            int cmp = actual[i].compareTo(actual[i + 1]);
            if (i % 2 == 0) {
                assertTrue(cmp < 0, () -> "Expected element at index " + idx + " to be < next in " + Arrays.toString(actual));
            } else {
                assertTrue(cmp > 0, () -> "Expected element at index " + idx + " to be > next in " + Arrays.toString(actual));
            }
        }
    }
}
