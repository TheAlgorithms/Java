package com.thealgorithms.sorts;

/**
 * Dark Sort algorithm implementation.
 *
 * Dark Sort uses a temporary array to count occurrences of elements and
 * reconstructs the sorted array based on the counts.
 */
class DarkSort {

    /**
     * Sorts the array using the Dark Sort algorithm.
     *
     * @param unsorted the array to be sorted
     * @return sorted array
     */
    public Integer[] sort(Integer[] unsorted) {
        if (unsorted == null || unsorted.length <= 1) {
            return unsorted;
        }

        int min = unsorted[0];
        int max = unsorted[0];
        for (int value : unsorted) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }

        // Count from the smallest value so that negative numbers get a valid index
        long range = (long) max - min + 1;
        if (range > Integer.MAX_VALUE - 8) {
            throw new IllegalArgumentException("The range of values is too large to sort");
        }
        int[] temp = new int[(int) range];

        // Count occurrences of each element
        for (int value : unsorted) {
            temp[value - min]++;
        }

        // Reconstruct the sorted array
        int index = 0;
        for (int i = 0; i < temp.length; i++) {
            while (temp[i] > 0) {
                unsorted[index++] = i + min;
                temp[i]--;
            }
        }

        return unsorted;
    }
}
