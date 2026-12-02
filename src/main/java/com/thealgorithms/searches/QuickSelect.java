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

        if (list.isEmpty()) {
            throw new IllegalArgumentException("The list of elements must not be empty.");
        }

        checkIndex(list.size(), n);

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
        if (list.isEmpty()) {
            throw new IllegalArgumentException("The list of elements must not be empty.");
        }
        checkIndex(list.size(), n);
        selectIndex(list, 0, list.size() - 1, n, comparator);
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
        if (array.length == 0) {
            throw new IllegalArgumentException("The array must not be empty.");
        }
        checkIndex(array.length, n);
        selectIndex(Arrays.asList(array), 0, array.length - 1, n, comparator);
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
        if (array.length == 0) {
            throw new IllegalArgumentException("The array must not be empty.");
        }
        checkIndex(array.length, n);
        selectIndex(array, 0, array.length - 1, n);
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
        if (array.length == 0) {
            throw new IllegalArgumentException("The array must not be empty.");
        }
        checkIndex(array.length, n);
        selectIndex(array, 0, array.length - 1, n);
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
        if (array.length == 0) {
            throw new IllegalArgumentException("The array must not be empty.");
        }
        checkIndex(array.length, n);
        selectIndex(array, 0, array.length - 1, n);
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
    //  Internal nthElement implementations (Median-of-Medians + 3-way DNF)
    // =========================================================================

    private static <T> int selectIndex(List<T> list, int leftIndex, int rightIndex, int n, Comparator<? super T> comparator) {
        int left = leftIndex;
        int right = rightIndex;
        while (left < right) {
            int pivotIndex = pivot(list, left, right, comparator);
            T pivotValue = list.get(pivotIndex);
            int lt = left;
            int i = left;
            int gt = right;
            while (i <= gt) {
                int cmp = comparator.compare(list.get(i), pivotValue);
                if (cmp < 0) {
                    Collections.swap(list, lt++, i++);
                } else if (cmp > 0) {
                    Collections.swap(list, i, gt--);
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

    private static <T> int pivot(List<T> list, int left, int right, Comparator<? super T> comparator) {
        if (right - left < GROUP_SIZE) {
            return partition5(list, left, right, comparator);
        }
        int writeIndex = left;
        for (int i = left; i <= right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = partition5(list, i, subRight, comparator);
            Collections.swap(list, median5, writeIndex);
            writeIndex++;
        }
        int lastMedian = writeIndex - 1;
        int mid = left + ((lastMedian - left) >>> 1);
        return selectIndex(list, left, lastMedian, mid, comparator);
    }

    private static <T> int partition5(List<T> list, int left, int right, Comparator<? super T> comparator) {
        list.subList(left, right + 1).sort(comparator);
        return left + ((right - left) >>> 1);
    }

    private static int selectIndex(int[] array, int leftIndex, int rightIndex, int n) {
        int left = leftIndex;
        int right = rightIndex;
        while (left < right) {
            int pivotValue = array[pivot(array, left, right)];
            int lt = left;
            int i = left;
            int gt = right;
            while (i <= gt) {
                if (array[i] < pivotValue) {
                    swap(array, lt++, i++);
                } else if (array[i] > pivotValue) {
                    swap(array, i, gt--);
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

    private static int pivot(int[] array, int left, int right) {
        if (right - left < GROUP_SIZE) {
            return partition5(array, left, right);
        }
        int writeIndex = left;
        for (int i = left; i <= right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = partition5(array, i, subRight);
            swap(array, median5, writeIndex);
            writeIndex++;
        }
        int lastMedian = writeIndex - 1;
        int mid = left + ((lastMedian - left) >>> 1);
        return selectIndex(array, left, lastMedian, mid);
    }

    private static int partition5(int[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= left && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return left + ((right - left) >>> 1);
    }

    private static int selectIndex(long[] array, int leftIndex, int rightIndex, int n) {
        int left = leftIndex;
        int right = rightIndex;
        while (left < right) {
            long pivotValue = array[pivot(array, left, right)];
            int lt = left;
            int i = left;
            int gt = right;
            while (i <= gt) {
                if (array[i] < pivotValue) {
                    swap(array, lt++, i++);
                } else if (array[i] > pivotValue) {
                    swap(array, i, gt--);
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

    private static int pivot(long[] array, int left, int right) {
        if (right - left < GROUP_SIZE) {
            return partition5(array, left, right);
        }
        int writeIndex = left;
        for (int i = left; i <= right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = partition5(array, i, subRight);
            swap(array, median5, writeIndex);
            writeIndex++;
        }
        int lastMedian = writeIndex - 1;
        int mid = left + ((lastMedian - left) >>> 1);
        return selectIndex(array, left, lastMedian, mid);
    }

    private static int partition5(long[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            long key = array[i];
            int j = i - 1;
            while (j >= left && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
        return left + ((right - left) >>> 1);
    }

    private static int selectIndex(double[] array, int leftIndex, int rightIndex, int n) {
        int left = leftIndex;
        int right = rightIndex;
        while (left < right) {
            double pivotValue = array[pivot(array, left, right)];
            int lt = left;
            int i = left;
            int gt = right;
            while (i <= gt) {
                int cmp = Double.compare(array[i], pivotValue);
                if (cmp < 0) {
                    swap(array, lt++, i++);
                } else if (cmp > 0) {
                    swap(array, i, gt--);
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

    private static int pivot(double[] array, int left, int right) {
        if (right - left < GROUP_SIZE) {
            return partition5(array, left, right);
        }
        int writeIndex = left;
        for (int i = left; i <= right; i += GROUP_SIZE) {
            int subRight = Math.min(i + GROUP_SIZE - 1, right);
            int median5 = partition5(array, i, subRight);
            swap(array, median5, writeIndex);
            writeIndex++;
        }
        int lastMedian = writeIndex - 1;
        int mid = left + ((lastMedian - left) >>> 1);
        return selectIndex(array, left, lastMedian, mid);
    }

    private static int partition5(double[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            double key = array[i];
            int j = i - 1;
            while (j >= left && Double.compare(array[j], key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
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

    private static void checkIndex(int size, int n) {
        if (n < 0) {
            throw new IndexOutOfBoundsException("The index must not be negative.");
        }
        if (n >= size) {
            throw new IndexOutOfBoundsException("The index must be less than the number of elements.");
        }
    }
}
