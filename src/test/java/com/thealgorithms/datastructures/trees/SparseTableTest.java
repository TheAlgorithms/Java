package com.thealgorithms.datastructures.trees;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SparseTableTest {

    @Test
    void testRangeMinimumQueriesAllSubarrays() {
        int[] data = {7, 2, 3, 0, 5, 10, 3, 12, 18, -4, 9};
        SparseTable st = SparseTable.ofMin(data);
        assertEquals(data.length, st.size());

        for (int left = 0; left < data.length; left++) {
            int expected = data[left];
            for (int right = left; right < data.length; right++) {
                expected = Math.min(expected, data[right]);
                assertEquals(expected, st.query(left, right));
                assertEquals(expected, st.queryAssociative(left, right));
            }
        }
    }

    @Test
    void testRangeMaximumQueriesRandomStress() {
        Random rng = new Random(42);
        int[] data = rng.ints(50, -500, 500).toArray();
        SparseTable st = SparseTable.ofMax(data);

        for (int left = 0; left < data.length; left++) {
            int expected = data[left];
            for (int right = left; right < data.length; right++) {
                expected = Math.max(expected, data[right]);
                assertEquals(expected, st.query(left, right));
            }
        }
    }

    @Test
    void testRangeGcdQueriesIncludingZeroAndNegatives() {
        int[] data = {12, 18, 0, -24, 36, 15, 30};
        SparseTable st = SparseTable.ofGcd(data);

        assertEquals(6, st.query(0, 1));
        assertEquals(6, st.query(0, 2));
        assertEquals(6, st.query(0, 4));
        assertEquals(3, st.query(3, 5));
        assertEquals(15, st.query(5, 6));
        assertEquals(0, st.query(2, 2));
        assertEquals(24, st.query(3, 3));

        SparseTable minValueGcd = SparseTable.ofGcd(new int[] {Integer.MIN_VALUE, 4});
        assertEquals(4, minValueGcd.query(0, 1));
    }

    @Test
    void testAssociativeNonIdempotentSumAndXorQueries() {
        int[] data = {3, 1, 4, 1, 5, 9, 2, 6, 5};
        SparseTable sumTable = new SparseTable(data, Integer::sum);
        SparseTable xorTable = new SparseTable(data, (a, b) -> a ^ b);

        for (int left = 0; left < data.length; left++) {
            int expectedSum = 0;
            int expectedXor = 0;
            for (int right = left; right < data.length; right++) {
                expectedSum += data[right];
                expectedXor ^= data[right];
                assertEquals(expectedSum, sumTable.queryAssociative(left, right));
                assertEquals(expectedXor, xorTable.queryAssociative(left, right));
            }
        }
    }

    @Test
    void testSingleElementAndDefensiveCopy() {
        int[] data = {42};
        SparseTable st = SparseTable.ofMin(data);
        data[0] = -999;

        assertEquals(1, st.size());
        assertEquals(42, st.query(0, 0));
        assertEquals(42, st.queryAssociative(0, 0));
    }

    @Test
    void testValidationAndOutOfBoundsExceptions() {
        assertThrows(IllegalArgumentException.class, () -> SparseTable.ofMin(null));
        assertThrows(IllegalArgumentException.class, () -> new SparseTable(new int[] {1}, null));
        assertThrows(IllegalArgumentException.class, () -> SparseTable.ofMin(new int[] {}));

        SparseTable st = SparseTable.ofMin(new int[] {1, 2, 3});
        assertThrows(IndexOutOfBoundsException.class, () -> st.query(-1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> st.query(0, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> st.query(2, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> st.queryAssociative(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> st.queryAssociative(1, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> st.queryAssociative(2, 0));
    }
}
