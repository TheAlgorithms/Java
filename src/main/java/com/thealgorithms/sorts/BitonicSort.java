package com.thealgorithms.sorts;

import java.util.Objects;
import java.util.function.BiPredicate;

/**
 * Bitonic sort for arrays of arbitrary length.
 *
 * @see <a href="https://hwlang.de/algorithmen/sortieren/bitonic/oddn.htm">Bitonic sorting networks for arbitrary n</a>
 */
public class BitonicSort implements SortAlgorithm {
    private enum Direction {
        DESCENDING,
        ASCENDING,
    }

    /**
     * Sorts the given array using the Bitonic Sort algorithm.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("The input array cannot be null");
        }
        if (array.length == 0) {
            return array;
        }

        for (T value : array) {
            Objects.requireNonNull(value);
        }

        T[] sorted = array.clone();
        bitonicSort(sorted, 0, sorted.length, Direction.ASCENDING);
        return sorted;
    }

    private <T extends Comparable<T>> void bitonicSort(final T[] array, final int low, final int cnt, final Direction direction) {
        if (cnt > 1) {
            final int k = cnt / 2;

            // The longer half of an odd-length range must already follow the merge direction.
            final Direction opposite = direction == Direction.ASCENDING ? Direction.DESCENDING : Direction.ASCENDING;
            bitonicSort(array, low, k, opposite);
            bitonicSort(array, low + k, cnt - k, direction);
            bitonicMerge(array, low, cnt, direction);
        }
    }

    /**
     * Merges the bitonic sequence in the specified direction.
     *
     * @param <T> the type of elements in the array, which must be Comparable
     * @param array the array containing the bitonic sequence to be merged
     * @param low the starting index of the sequence to be merged
     * @param cnt the number of elements in the sequence to be merged
     * @param direction the direction of sorting
     */
    private <T extends Comparable<T>> void bitonicMerge(T[] array, int low, int cnt, Direction direction) {
        if (cnt > 1) {
            // Use the largest power of two below cnt and compare only pairs inside the range.
            final int k = Integer.highestOneBit(cnt - 1);
            final BiPredicate<T, T> areSorted = (direction == Direction.ASCENDING) ? (a, b) -> SortUtils.less(a, b) : (a, b) -> SortUtils.greater(a, b);
            for (int i = low; i < low + cnt - k; i++) {
                if (!areSorted.test(array[i], array[i + k])) {
                    SortUtils.swap(array, i, i + k);
                }
            }

            bitonicMerge(array, low, k, direction);
            bitonicMerge(array, low + k, cnt - k, direction);
        }
    }
}
