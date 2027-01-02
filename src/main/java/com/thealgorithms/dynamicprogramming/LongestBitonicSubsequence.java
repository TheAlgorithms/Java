package com.thealgorithms.dynamicprogramming;

/**
 * Finds a longest bitonic subsequence using dynamic programming.
 *
 * @see <a href="https://www.techiedelight.com/longest-bitonic-subsequence/">Longest bitonic subsequence</a>
 */
public final class LongestBitonicSubsequence {

    private LongestBitonicSubsequence() {
    }

    /**
     * Finds the maximum length of a subsequence that strictly increases and then strictly decreases.
     * Either phase may be empty. The algorithm takes O(n^2) time and O(n) extra space.
     *
     * @param array the input array
     * @return the maximum length, or zero for an empty array
     * @throws IllegalArgumentException if the input is null
     */
    public static int longestBitonicSubsequence(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int n = array.length;

        if (n == 0) {
            return 0;
        }

        int[] lis = new int[n];
        int[] lds = new int[n];

        for (int i = 0; i < n; i++) {
            lis[i] = 1;
            lds[i] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (array[j] < array[i]) {
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (array[j] < array[i]) {
                    lds[i] = Math.max(lds[i], lds[j] + 1);
                }
            }
        }

        int maxLength = 1;

        for (int i = 0; i < n; i++) {
            maxLength = Math.max(maxLength, lis[i] + lds[i] - 1);
        }

        return maxLength;
    }
}
