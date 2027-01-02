package com.thealgorithms.sorts;

/**
 * QuickSort is a divide-and-conquer sorting algorithm.
 *
 * <p>Before partitioning a range, this implementation swaps a random element
 * with the rightmost one. It then takes the pivot value from the middle index.
 * Two pointers scan inward and exchange elements that are on the wrong side.
 *
 * <p>The returned index is the start of the right subarray. Values before
 * this boundary are at most the pivot, and values from the boundary onward
 * are at least the pivot. Equal values can occur on both sides.
 *
 * <p>Time Complexity:
 * <ul>
 *   <li>Best Case: O(n log n)</li>
 *   <li>Average Case: O(n log n)</li>
 *   <li>Worst Case: O(n^2)</li>
 * </ul>
 *
 * <p>Partitioning takes O(1) extra space. The recursion stack uses O(log n)
 * space for balanced splits and O(n) in the worst case.
 *
 * @author Varun Upadhyay
 * @author Podshivalov Nikita
 * @see SortAlgorithm
 */

class QuickSort implements SortAlgorithm {

    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        doSort(array, 0, array.length - 1);
        return array;
    }

    /**
     * Recursively sorts both parts of the inclusive range.
     *
     * @param array The array to be sorted
     * @param left  The first index of an array
     * @param right The last index of an array
     */
    private static <T extends Comparable<T>> void doSort(T[] array, final int left, final int right) {
        // Continue sorting only if the subarray has more than one element
        if (left < right) {
            final int pivot = randomPartition(array, left, right);
            // The returned index starts the right subarray and may no longer hold the pivot value.
            doSort(array, left, pivot - 1);
            doSort(array, pivot, right);
        }
    }

    /**
     * Swaps a random element with the last element before partitioning the range.
     *
     * @param array The array to be sorted
     * @param left  The first index of an array
     * @param right The last index of an array
     * @return the first index of the right subarray
     */
    private static <T extends Comparable<T>> int randomPartition(T[] array, final int left, final int right) {
        final int randomIndex = left + (int) (Math.random() * (right - left + 1));
        SortUtils.swap(array, randomIndex, right);
        return partition(array, left, right);
    }

    /**
     * Partitions the range around the value at its middle index. The pivot can end up on either side of the split.
     *
     * @param array The array to be sorted
     * @param left  The first index of an array
     * @param right The last index of an array
     * @return the first index of the right subarray
     */
    private static <T extends Comparable<T>> int partition(T[] array, int left, int right) {
        final int mid = (left + right) >>> 1;
        // Choose the middle element as the pivot
        final T pivot = array[mid];
        // Move the left and right pointers towards each other
        while (left <= right) {
            // Move left pointer until an element >= pivot is found
            while (SortUtils.less(array[left], pivot)) {
                ++left;
            }

            // Move right pointer until an element <= pivot is found
            while (SortUtils.less(pivot, array[right])) {
                --right;
            }

            // Swap elements that are on the wrong side of the pivot
            if (left <= right) {
                SortUtils.swap(array, left, right);
                ++left;
                --right;
            }
        }
        return left;
    }
}
