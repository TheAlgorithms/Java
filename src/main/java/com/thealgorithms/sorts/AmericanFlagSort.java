package com.thealgorithms.sorts;

import java.util.Arrays;

/**
 * This class provides an implementation of the American flag sort algorithm.
 * It is an in-place variant of radix sort that sorts nonnegative integers
 * digit by digit, starting from the most significant digit. For each digit
 * position it counts how many numbers fall into each bucket (0-9), computes
 * where each bucket starts, and then permutes the numbers in place into
 * their buckets using cycle following, before recursing into each bucket
 * for the next digit.
 *
 * <p>Time complexity: O(n * k), where n is the number of elements and k is
 * the number of digits in the largest element.
 * Space complexity: O(k) for the recursion stack, plus a fixed bucket array.
 *
 * @author Ahmed Chandio (https://github.com/AhmedChandio)
 * @see <a href="https://en.wikipedia.org/wiki/American_flag_sort">American flag sort</a>
 */
public final class AmericanFlagSort {

    private static final int BASE = 10;

    private AmericanFlagSort() {
    }

    /**
     * Sorts an array of nonnegative integers using American flag sort.
     *
     * @param array the array to be sorted
     * @return the sorted array
     * @throws IllegalArgumentException if any negative integers are found
     */
    public static int[] sort(int[] array) {
        if (array.length == 0) {
            return array;
        }
        for (int number : array) {
            if (number < 0) {
                throw new IllegalArgumentException("Array contains negative integers.");
            }
        }
        int max = Arrays.stream(array).max().getAsInt();
        int exponent = 1;
        while (max / exponent >= BASE) {
            exponent *= BASE;
        }
        sortRange(array, 0, array.length, exponent);
        return array;
    }

    private static void sortRange(int[] array, int low, int high, int exponent) {
        if (high - low <= 1 || exponent == 0) {
            return;
        }
        int[] count = new int[BASE];
        for (int i = low; i < high; i++) {
            count[digit(array[i], exponent)]++;
        }
        int[] offset = new int[BASE];
        int start = low;
        for (int d = 0; d < BASE; d++) {
            offset[d] = start;
            start += count[d];
        }
        int[] nextPosition = offset.clone();
        for (int d = 0; d < BASE; d++) {
            while (nextPosition[d] < offset[d] + count[d]) {
                int i = nextPosition[d];
                int digit = digit(array[i], exponent);
                if (digit == d) {
                    nextPosition[d]++;
                } else {
                    int j = nextPosition[digit];
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                    nextPosition[digit]++;
                }
            }
        }
        for (int d = 0; d < BASE; d++) {
            if (count[d] > 1) {
                sortRange(array, offset[d], offset[d] + count[d], exponent / BASE);
            }
        }
    }

    private static int digit(int number, int exponent) {
        return (number / exponent) % BASE;
    }
}
