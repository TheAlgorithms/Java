
package com.thealgorithms.dynamicprogramming;

/**
 * Provides an implementation of the Longest Bitonic Subsequence algorithm.
 *
 * A bitonic subsequence first increases and then decreases.
 * Either the increasing or decreasing part may be empty.
 */
public final class LongestBitonicSubsequence {

    private LongestBitonicSubsequence() {
    }

    /**
     * Calculates the length of the longest bitonic subsequence.
     *
     * @param array the input array
     * @return length of the longest bitonic subsequence
     */
    public static int longestBitonicSubsequence(final int[] array) {

        int n = array.length;

        if (n == 0) {
            return 0;
        }

        int[] increasing = new int[n];
        int[] decreasing = new int[n];

        // Initialize both arrays with 1
        for (int i = 0; i < n; i++) {
            increasing[i] = 1;
            decreasing[i] = 1;
        }

        // Calculate increasing subsequence lengths
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {

                if (array[j] < array[i]) {
                    increasing[i] = Math.max(
                        increasing[i],
                        increasing[j] + 1
                    );
                }
            }
        }

        // Calculate decreasing subsequence lengths
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {

                if (array[j] < array[i]) {
                    decreasing[i] = Math.max(
                        decreasing[i],
                        decreasing[j] + 1
                    );
                }
            }
        }

        // Find the maximum bitonic subsequence length
        int maxLength = 1;

        for (int i = 0; i < n; i++) {
            maxLength = Math.max(
                maxLength,
                increasing[i] + decreasing[i] - 1
            );
        }

        return maxLength;
    }
}
