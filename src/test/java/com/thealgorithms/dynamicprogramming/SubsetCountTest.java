package com.thealgorithms.dynamicprogramming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class SubsetCountTest {
    @Test
    void hasMultipleSubset() {
        int[] arr = new int[] {1, 2, 3, 3};
        assertEquals(3, SubsetCount.getCount(arr, 6));
    }
    @Test
    void singleElementSubset() {
        int[] arr = new int[] {1, 1, 1, 1};
        assertEquals(4, SubsetCount.getCount(arr, 1));
    }

    @Test
    void hasMultipleSubsetSO() {
        int[] arr = new int[] {1, 2, 3, 3};
        assertEquals(3, SubsetCount.getCountSO(arr, 6));
    }
    @Test
    void singleSubsetSO() {
        int[] arr = new int[] {1, 1, 1, 1};
        assertEquals(1, SubsetCount.getCountSO(arr, 4));
    }

    @ParameterizedTest
    @MethodSource("subsetCountCases")
    void countsSubsetsWithTargetSum(int[] arr, int target, int expected) {
        assertEquals(expected, SubsetCount.getCount(arr, target));
        assertEquals(expected, SubsetCount.getCountSO(arr, target));
    }

    private static Stream<Arguments> subsetCountCases() {
        return Stream.of(Arguments.of(new int[] {6, 7}, 11, 0), // no subset
            Arguments.of(new int[] {1, 1, 1, 1}, 4, 1), // only the whole array
            Arguments.of(new int[] {2, 3, 5, 6, 8, 10}, 10, 3), // {10}, {2, 8}, {2, 3, 5}
            Arguments.of(new int[] {0, 1}, 1, 2), // {1}, {0, 1}
            Arguments.of(new int[] {1, 0, 0}, 1, 4)); // {1} with any of the zeros
    }
}
