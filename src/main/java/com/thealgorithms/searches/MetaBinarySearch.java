package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * Meta binary search, also known as one-sided binary search, is a variation of
 * binary search that searches a sorted array using decreasing powers of two.
 *
 * <p>Instead of keeping both a left and a right bound, it keeps a single
 * position {@code pos} and tries to move it forward by the largest power of
 * two first, then by half of that, and so on. A jump is taken only if the
 * element at the new position is not greater than the key, so {@code pos}
 * never passes the key. When the jumps run out, {@code pos} is either the
 * index of the key or the index of the largest element smaller than it.
 * This needs only one comparison per step.
 *
 * <p>IMPORTANT: This algorithm ONLY works correctly if the input array is
 * sorted in ascending order.
 *
 * <p>Performance:
 * <ul>
 *   <li>Best-case: O(1)</li>
 *   <li>Average-case: O(log n)</li>
 *   <li>Worst-case: O(log n)</li>
 *   <li>Space complexity: O(1)</li>
 * </ul>
 *
 * @author Ahmed Chandio (https://github.com/AhmedChandio)
 * @see SearchAlgorithm
 * @see BinarySearch
 * @see IterativeBinarySearch
 */
public final class MetaBinarySearch implements SearchAlgorithm {

    /**
     * Performs meta binary search on a sorted array.
     *
     * @param array the sorted array
     * @param key the element to search
     * @param <T> type of elements (must be Comparable)
     * @return index of the key if found, otherwise -1
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
        if (array == null || array.length == 0 || key == null) {
            return -1;
        }

        int n = array.length;
        // Largest power of two not greater than n, expressed as its exponent:
        // for example, n = 10 gives lg = 3, so the jumps are 8, 4, 2 and 1.
        int lg = 31 - Integer.numberOfLeadingZeros(n);
        int pos = 0;

        for (int i = lg; i >= 0; i--) {
            if (array[pos].compareTo(key) == 0) {
                return pos;
            }
            int newPos = pos + (1 << i);
            if (newPos < n && array[newPos].compareTo(key) <= 0) {
                pos = newPos;
            }
        }

        return array[pos].compareTo(key) == 0 ? pos : -1;
    }
}
