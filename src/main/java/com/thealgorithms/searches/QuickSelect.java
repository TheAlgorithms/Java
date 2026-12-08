package com.thealgorithms.searches;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * An implementation of the Quickselect algorithm (using Median-of-Medians
 * pivot selection) as described
 * <a href="https://en.wikipedia.org/wiki/Median_of_medians">here</a>.
 *
 * <p>Provides both value selection ({@code select}, returning the {@code n}-th
 * smallest element) and C++ {@code std::nth_element}-style in-place partial
 * sorting ({@code nthElement}) for {@link List}, object arrays ({@code T[]}),
 * and primitive arrays ({@code int[]}, {@code long[]}, {@code double[]}) in
 * worst-case {@code O(n)} time.
 */
public final class QuickSelect {

    private static final int GROUP_SIZE = 5;

    private QuickSelect() {
    }

    // =========================================================================
    //  List<T> overloads
    // =========================================================================

    /**
     * Selects the {@code n}-th smallest element of {@code list}, i.e., the element that would
     * be at index {@code n} if the list were sorted in ascending order.
     * <p>
     * Calling this function might change the order of elements in {@code list}.
     *
     * @param list the list of elements
     * @param n    the 0-based index
     * @param <T>  the type of list elements
     * @return the {@code n}-th smallest element in the list
     * @throws IndexOutOfBoundsException if n is less than 0 or greater or equal to
     *                                   the number of elements in the list
     * @throws IllegalArgumentException  if the list is empty
     * @throws NullPointerException      if {@code list} is null
     */
    public static <T extends Comparable<T>> T select(List<T> list, int n) {
        Objects.requireNonNull(list, "The list of elements must not be null.");
        validateRange(list.size(), n, "The list of elements must not be empty.");

        int index = legacySelectIndex(list, 0, list.size() - 1, n);
        return list.get(index);
    }

    /**
     * Selects the {@code n}-th element of {@code list} according to {@code comparator},
     * partitioning {@code list} in-place.
     *
     * @param list       the list of elements
     * @param n          the 0-based target index
     * @param comparator comparator defining the element order
     * @param <T>        the type of list elements
     * @return the element that would appear at index {@code n} when sorted by {@code comparator}
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= list.size()}
     * @throws IllegalArgumentException  if {@code list} is empty
     * @throws NullPointerException      if {@code list} or {@code comparator} is {@code null}
     */
    public static <T> T select(List<T> list, int n, Comparator<? super T> comparator) {
        nthElement(list, n, comparator);
        return list.get(n);
    }

    /**
     * Rearranges {@code list} in-place (analogous to C++ {@code std::nth_element})
     * so that the element at index {@code n} is the {@code n}-th smallest, all
     * elements before {@code n} are {@code <= list.get(n)}, and all elements after
     * {@code n} are {@code >= list.get(n)}.
     *
     * @param list the list to partially sort in-place
     * @param n    the 0-based target index
     * @param <T>  the type of list elements
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= list.size()}
     * @throws IllegalArgumentException  if {@code list} is empty
     * @throws NullPointerException      if {@code list} is {@code null}
     */
    public static <T extends Comparable<T>> void nthElement(List<T> list, int n) {
        nthElement(list, n, Comparator.<T>naturalOrder());
    }

    /**
     * Rearranges {@code list} in-place according to {@code comparator} so that
     * {@code list.get(n)} holds the element that would appear at index {@code n}
     * in sorted order.
     *
     * @param list       the list to partially sort in-place
     * @param n          the 0-based target index
     * @param comparator comparator defining the element order
     * @param <T>        the type of list elements
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= list.size()}
     * @throws IllegalArgumentException  if {@code list} is empty
     * @throws NullPointerException      if {@code list} or {@code comparator} is {@code null}
     */
    public static <T> void nthElement(List<T> list, int n, Comparator<? super T> comparator) {
        Objects.requireNonNull(list, "The list of elements must not be null.");
        Objects.requireNonNull(comparator, "The comparator must not be null.");
        validateRange(list.size(), n, "The list of elements must not be empty.");
        partitionList(list, n, comparator);
    }

    // =========================================================================
    //  Object array T[] overloads
    // =========================================================================

    /**
     * Selects the {@code n}-th smallest element of {@code array}, partitioning
     * {@code array} in-place.
     *
     * @param array the array of elements
     * @param n     the 0-based target index
     * @param <T>   the element type
     * @return the {@code n}-th smallest element
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static <T extends Comparable<T>> T select(T[] array, int n) {
        return select(array, n, Comparator.<T>naturalOrder());
    }

    /**
     * Selects the {@code n}-th element of {@code array} according to {@code comparator},
     * partitioning {@code array} in-place.
     *
     * @param array      the array of elements
     * @param n          the 0-based target index
     * @param comparator comparator defining the element order
     * @param <T>        the element type
     * @return the element that would sit at index {@code n} in sorted order
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} or {@code comparator} is {@code null}
     */
    public static <T> T select(T[] array, int n, Comparator<? super T> comparator) {
        nthElement(array, n, comparator);
        return array[n];
    }

    /**
     * Rearranges {@code array} in-place (analogous to C++ {@code std::nth_element})
     * so that {@code array[n]} holds the {@code n}-th smallest element.
     *
     * @param array the array to partially sort in-place
     * @param n     the 0-based target index
     * @param <T>   the element type
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static <T extends Comparable<T>> void nthElement(T[] array, int n) {
        nthElement(array, n, Comparator.<T>naturalOrder());
    }

    /**
     * Rearranges {@code array} in-place according to {@code comparator} so that
     * {@code array[n]} holds the element that would sit at index {@code n} in sorted order.
     *
     * @param array      the array to partially sort in-place
     * @param n          the 0-based target index
     * @param comparator comparator defining the element order
     * @param <T>        the element type
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} or {@code comparator} is {@code null}
     */
    public static <T> void nthElement(T[] array, int n, Comparator<? super T> comparator) {
        Objects.requireNonNull(array, "The array must not be null.");
        Objects.requireNonNull(comparator, "The comparator must not be null.");
        validateRange(array.length, n, "The array must not be empty.");
        partitionList(Arrays.asList(array), n, comparator);
    }

    // =========================================================================
    //  Primitive array overloads (int[], long[], double[])
    // =========================================================================

    /**
     * Selects the {@code n}-th smallest element of {@code array}, partitioning it in-place.
     *
     * @param array the input array
     * @param n     the 0-based target index
     * @return the {@code n}-th smallest element
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static int select(int[] array, int n) {
        nthElement(array, n);
        return array[n];
    }

    /**
     * Rearranges {@code array} in-place (analogous to C++ {@code std::nth_element})
     * so that {@code array[n]} holds the {@code n}-th smallest element,
     * {@code array[0..n-1] <= array[n]}, and {@code array[n+1..length-1] >= array[n]}.
     *
     * @param array the array to partially sort in-place
     * @param n     the 0-based target index
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static void nthElement(int[] array, int n) {
        Objects.requireNonNull(array, "The array must not be null.");
        validateRange(array.length, n, "The array must not be empty.");
        selectIndex(0, array.length - 1, n, (i, j) -> Integer.compare(array[i], array[j]), (i, j) -> swap(array, i, j));
    }

    /**
     * Selects the {@code n}-th smallest element of {@code array}, partitioning it in-place.
     *
     * @param array the input array
     * @param n     the 0-based target index
     * @return the {@code n}-th smallest element
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static long select(long[] array, int n) {
        nthElement(array, n);
        return array[n];
    }

    /**
     * Rearranges {@code array} in-place (analogous to C++ {@code std::nth_element})
     * so that {@code array[n]} holds the {@code n}-th smallest element.
     *
     * @param array the array to partially sort in-place
     * @param n     the 0-based target index
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static void nthElement(long[] array, int n) {
        Objects.requireNonNull(array, "The array must not be null.");
        validateRange(array.length, n, "The array must not be empty.");
        selectIndex(0, array.length - 1, n, (i, j) -> Long.compare(array[i], array[j]), (i, j) -> swap(array, i, j));
    }

    /**
     * Selects the {@code n}-th smallest element of {@code array}, partitioning it in-place.
     * Ordering follows {@link Double#compare(double, double)}.
     *
     * @param array the input array
     * @param n     the 0-based target index
     * @return the {@code n}-th smallest element
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static double select(double[] array, int n) {
        nthElement(array, n);
        return array[n];
    }

    /**
     * Rearranges {@code array} in-place (analogous to C++ {@code std::nth_element})
     * so that {@code array[n]} holds the {@code n}-th smallest element.
     * Ordering follows {@link Double#compare(double, double)}.
     *
     * @param array the array to partially sort in-place
     * @param n     the 0-based target index
     * @throws IndexOutOfBoundsException if {@code n} is negative or {@code >= array.length}
     * @throws IllegalArgumentException  if {@code array} is empty
     * @throws NullPointerException      if {@code array} is {@code null}
     */
    public static void nthElement(double[] array, int n) {
        Objects.requireNonNull(array, "The array must not be null.");
        validateRange(array.length, n, "The array must not be empty.");
        selectIndex(0, array.length - 1, n, (i, j) -> Double.compare(array[i], array[j]), (i, j) -> swap(array, i, j));
    }

    // =========================================================================
    //  Legacy List<T> path (preserves exact WiggleSort element ordering)
    // =========================================================================

    private static <T extends Comparable<T>> int legacySelectIndex(List<T> list, int leftIndex, int rightIndex, int n) {
        int left = leftIndex;
        int right = rightIndex;
        while (true) {
            if (left == right) {
                return left;
            }
            int pivotIndex = legacyPivot(list, left, right);
            pivotIndex = legacyPartition(list, left, right, pivotIndex, n);
            if (n == pivotIndex) {
                return n;
            } else if (n < pivotIndex) {
                right = pivotIndex - 1;
            } else {
                left = pivotIndex + 1;
            }
        }
    }

    private static <T extends Comparable<T>> int legacyPartition(List<T> list, int left, int right, int pivotIndex, int n) {
        T pivotValue = list.get(pivotIndex);
        Collections.swap(list, pivotIndex, right);
        int storeIndex = left;
        for (int i = left; i < right; i++) {
            if (list.get(i).compareTo(pivotValue) < 0) {
                Collections.swap(list, storeIndex, i);
                storeIndex++;
            }
        }
        int storeIndexEq = storeIndex;
        for (int i = storeIndex; i < right; i++) {
            if (list.get(i).compareTo(pivotValue) == 0) {
                Collections.swap(list, storeIndexEq, i);
                storeIndexEq++;
            }
        }
        Collections.swap(list, right, storeIndexEq);
        return n < storeIndex ? storeIndex : Math.min(n, storeIndexEq);
    }

    private static <T extends Comparable<T>> int legacyPivot(List<T> list, int left, int right) {
        if (right - left < GROUP_SIZE) {
            return legacyPartition5(list, left, right);
        }
        for (int i = left; i < right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = legacyPartition5(list, i, subRight);
            int rightIndex = left + (i - left) / GROUP_SIZE;
            Collections.swap(list, median5, rightIndex);
        }
        int mid = (right - left) / 10 + left + 1;
        int rightIndex = left + (right - left) / GROUP_SIZE;
        return legacySelectIndex(list, left, rightIndex, mid);
    }

    private static <T extends Comparable<T>> int legacyPartition5(List<T> list, int left, int right) {
        List<T> ts = list.subList(left, right);
        ts.sort(Comparator.naturalOrder());
        return (left + right) >>> 1;
    }

    // =========================================================================
    //  Shared Median-of-Medians + 3-way Dutch National Flag engine
    // =========================================================================

    @FunctionalInterface
    private interface IndexComparator {
        int compare(int i, int j);
    }

    @FunctionalInterface
    private interface IndexSwapper {
        void swap(int i, int j);
    }

    private static <T> void partitionList(List<T> list, int n, Comparator<? super T> comparator) {
        selectIndex(0, list.size() - 1, n, (i, j) -> comparator.compare(list.get(i), list.get(j)), (i, j) -> Collections.swap(list, i, j));
    }

    private static int selectIndex(int leftIndex, int rightIndex, int n, IndexComparator cmp, IndexSwapper swapper) {
        int left = leftIndex;
        int right = rightIndex;
        while (left < right) {
            int pivotIndex = pivot(left, right, cmp, swapper);
            swapper.swap(pivotIndex, left);
            int lt = left;
            int i = left + 1;
            int gt = right;
            while (i <= gt) {
                int order = cmp.compare(i, lt);
                if (order < 0) {
                    swapper.swap(lt, i);
                    lt++;
                    i++;
                } else if (order > 0) {
                    swapper.swap(i, gt);
                    gt--;
                } else {
                    i++;
                }
            }
            if (n < lt) {
                right = lt - 1;
            } else if (n > gt) {
                left = gt + 1;
            } else {
                return n;
            }
        }
        return left;
    }

    private static int pivot(int left, int right, IndexComparator cmp, IndexSwapper swapper) {
        if (right - left < GROUP_SIZE) {
            return partition5(left, right, cmp, swapper);
        }
        int writeIndex = left;
        for (int i = left; i <= right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = partition5(i, subRight, cmp, swapper);
            swapper.swap(median5, writeIndex);
            writeIndex++;
        }
        int lastMedian = writeIndex - 1;
        int mid = left + ((lastMedian - left) >>> 1);
        return selectIndex(left, lastMedian, mid, cmp, swapper);
    }

    private static int partition5(int left, int right, IndexComparator cmp, IndexSwapper swapper) {
        for (int i = left + 1; i <= right; i++) {
            for (int j = i; j > left && cmp.compare(j - 1, j) > 0; j--) {
                swapper.swap(j - 1, j);
            }
        }
        return left + ((right - left) >>> 1);
    }

    private static void swap(int[] array, int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    private static void swap(long[] array, int i, int j) {
        long tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    private static void swap(double[] array, int i, int j) {
        double tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    private static void validateRange(int size, int n, String emptyMessage) {
        if (size == 0) {
            throw new IllegalArgumentException(emptyMessage);
        }
        if (n < 0) {
            throw new IndexOutOfBoundsException("The index must not be negative.");
        }
        if (n >= size) {
            throw new IndexOutOfBoundsException("The index must be less than the number of elements.");
        }
    }
}
