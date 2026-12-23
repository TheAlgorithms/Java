package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * An implementation of the Jump Search algorithm.
 *
 * <p>
 * Jump Search is an algorithm for searching sorted arrays. It works by dividing the array
 * into blocks of a fixed size (the block size is typically the square root of the array length)
 * and jumping ahead by this block size to find a range where the target element may be located.
 * Once the range is found, a linear search is performed within that block.
 *
 * <p>
 * <b>How it works:</b>
 * <ol>
 *   <li>Set {@code blockSize} to the square root of the array length, rounded down.</li>
 *   <li>Start at {@code limit = blockSize}. Advance {@code limit} by one block while
 *       it is in bounds and {@code array[limit]} is less than the target.</li>
 *   <li>Scan forward from {@code limit - blockSize} through {@code limit}, stopping
 *       at a match or the end of the array.</li>
 * </ol>
 *
 * <p>
 * <b>Example:</b><br>
 * Array: [1, 3, 5, 7, 9, 11, 13, 15, 17, 19], Target: 9<br>
 * Step 1: Check index 3 (value 7), then stop jumping at index 6 (value 13).<br>
 * Step 2: Scan forward from index 3 and find 9 at index 4.<br>
 * Result: Index = 4
 *
 * <p>
 * <b>Time Complexity:</b><br>
 * - Best-case: O(1) - element found at first position<br>
 * - Average: O(√n) - optimal block size reduces jumps<br>
 * - Worst-case: O(√n) - element at end of array or not present<br>
 *
 * <p>
 * <b>Space Complexity:</b> O(1) - only uses a constant amount of extra space
 *
 * <p>
 * <b>Edge Cases:</b>
 * <ul>
 *   <li>Empty array → returns -1</li>
 *   <li>Element not present → returns -1</li>
 *   <li>Single element array</li>
 * </ul>
 * <p>
 * <b>Note:</b> Jump Search requires a sorted array. For unsorted arrays, use Linear Search.
 * Compared to Linear Search (O(n)), Jump Search is faster for large arrays.
 * Compared to Binary Search (O(log n)), Jump Search is less efficient but may be
 * preferable when jumping through a linked list or when backward scanning is costly.
 *
 * <p>
 * This class implements the {@link SearchAlgorithm} interface, providing a generic search method
 * for any comparable type.
 *
 * @see SearchAlgorithm
 * @see BinarySearch
 * @see LinearSearch
 */
public final class JumpSearch implements SearchAlgorithm {

    /**
     * Jump Search algorithm implementation.
     *
     * @param array the sorted array containing elements (must be sorted in ascending order)
     * @param key   the element to be searched for
     * @return the index of {@code key} if found, otherwise -1
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
        if (array == null || array.length == 0 || key == null) {
            return -1;
        }

        int length = array.length;
        int blockSize = (int) Math.sqrt(length);

        int limit = blockSize;
        // Jumping ahead to find the block where the key may be located
        while (limit < length && key.compareTo(array[limit]) > 0) {
            limit += blockSize;
        }

        // Perform linear search within the identified block
        for (int i = limit - blockSize; i <= limit && i < length; i++) {
            if (array[i] != null && key.compareTo(array[i]) == 0) {
                return i;
            }
        }
        return -1;
    }
}
