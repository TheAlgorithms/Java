
package com.thealgorithms.dynamicprogramming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LongestBitonicSubsequenceTest {

    @ParameterizedTest
    @MethodSource("testCases")
    public void testLongestBitonicSubsequence(
        final int expected,
        final int[] input
    ) {
        assertEquals(
            expected,
            LongestBitonicSubsequence.longestBitonicSubsequence(input)
        );
    }

    private static Stream<Arguments> testCases() {
        return Stream.of(
            Arguments.of(0, new int[] {}),
            Arguments.of(1, new int[] {1}),
            Arguments.of(1, new int[] {5, 5, 5}),
            Arguments.of(4, new int[] {1, 2, 3, 4}),
            Arguments.of(4, new int[] {4, 3, 2, 1}),
            Arguments.of(6, new int[] {1, 11, 2, 10, 4, 5, 2, 1}),
            Arguments.of(5, new int[] {1, 2, 3, 2, 1}),
            Arguments.of(5, new int[] {12, 11, 40, 5, 3, 1}),
            Arguments.of(3, new int[] {1, 2, 2, 1})
        );
    }
}
