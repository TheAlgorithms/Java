package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class QuickSelectTest {

    private static final int NUM_RND_ELEMENTS = 99;
    private static final Random RANDOM = new Random(42);
    private static final int ASCII_A = 0x41;
    private static final int ASCII_Z = 0x5A;

    @Test
    void quickSelectMinimumOfOneElement() {
        List<Integer> elements = Collections.singletonList(42);
        int minimum = QuickSelect.select(elements, 0);
        assertEquals(42, minimum);
    }

    @Test
    void quickSelectMinimumOfTwoElements() {
        List<Integer> elements1 = Arrays.asList(42, 90);
        List<Integer> elements2 = Arrays.asList(90, 42);

        int minimum1 = QuickSelect.select(elements1, 0);
        int minimum2 = QuickSelect.select(elements2, 0);

        assertEquals(42, minimum1);
        assertEquals(42, minimum2);
    }

    @Test
    void quickSelectMinimumOfThreeElements() {
        List<Integer> elements1 = Arrays.asList(1, 2, 3);
        List<Integer> elements2 = Arrays.asList(2, 1, 3);
        List<Integer> elements3 = Arrays.asList(2, 3, 1);

        int minimum1 = QuickSelect.select(elements1, 0);
        int minimum2 = QuickSelect.select(elements2, 0);
        int minimum3 = QuickSelect.select(elements3, 0);

        assertEquals(1, minimum1);
        assertEquals(1, minimum2);
        assertEquals(1, minimum3);
    }

    @Test
    void quickSelectMinimumOfManyElements() {
        List<Integer> elements = generateRandomIntegers(NUM_RND_ELEMENTS);
        int actual = QuickSelect.select(elements, 0);
        int expected = elements.stream().min(Comparator.naturalOrder()).orElseThrow();
        assertEquals(expected, actual);
    }

    @Test
    void quickSelectMaximumOfOneElement() {
        List<Integer> elements = Collections.singletonList(42);
        int maximum = QuickSelect.select(elements, 0);
        assertEquals(42, maximum);
    }

    @Test
    void quickSelectMaximumOfTwoElements() {
        List<Integer> elements1 = Arrays.asList(42, 90);
        List<Integer> elements2 = Arrays.asList(90, 42);

        int maximum1 = QuickSelect.select(elements1, 1);
        int maximum2 = QuickSelect.select(elements2, 1);

        assertEquals(90, maximum1);
        assertEquals(90, maximum2);
    }

    @Test
    void quickSelectMaximumOfThreeElements() {
        List<Integer> elements1 = Arrays.asList(1, 2, 3);
        List<Integer> elements2 = Arrays.asList(2, 1, 3);
        List<Integer> elements3 = Arrays.asList(2, 3, 1);

        int maximum1 = QuickSelect.select(elements1, 2);
        int maximum2 = QuickSelect.select(elements2, 2);
        int maximum3 = QuickSelect.select(elements3, 2);

        assertEquals(3, maximum1);
        assertEquals(3, maximum2);
        assertEquals(3, maximum3);
    }

    @Test
    void quickSelectMaximumOfManyElements() {
        List<Integer> elements = generateRandomIntegers(NUM_RND_ELEMENTS);
        int actual = QuickSelect.select(elements, NUM_RND_ELEMENTS - 1);
        int expected = elements.stream().max(Comparator.naturalOrder()).orElseThrow();
        assertEquals(expected, actual);
    }

    @Test
    void quickSelectMedianOfOneElement() {
        List<Integer> elements = Collections.singletonList(42);
        int median = QuickSelect.select(elements, 0);
        assertEquals(42, median);
    }

    @Test
    void quickSelectMedianOfThreeElements() {
        List<Integer> elements1 = Arrays.asList(1, 2, 3);
        List<Integer> elements2 = Arrays.asList(2, 1, 3);
        List<Integer> elements3 = Arrays.asList(2, 3, 1);

        int median1 = QuickSelect.select(elements1, 1);
        int median2 = QuickSelect.select(elements2, 1);
        int median3 = QuickSelect.select(elements3, 1);

        assertEquals(2, median1);
        assertEquals(2, median2);
        assertEquals(2, median3);
    }

    @Test
    void quickSelectMedianOfManyElements() {
        int medianIndex = NUM_RND_ELEMENTS / 2;
        List<Integer> elements = generateRandomIntegers(NUM_RND_ELEMENTS);
        int actual = QuickSelect.select(elements, medianIndex);

        List<Integer> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(medianIndex), actual);
    }

    @Test
    void quickSelect30thPercentileOf10Elements() {
        List<Integer> elements = generateRandomIntegers(10);
        int actual = QuickSelect.select(elements, 2);

        List<Integer> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(2), actual);
    }

    @Test
    void quickSelect30thPercentileOfManyElements() {
        int percentile30th = NUM_RND_ELEMENTS / 10 * 3;
        List<Integer> elements = generateRandomIntegers(NUM_RND_ELEMENTS);
        int actual = QuickSelect.select(elements, percentile30th);

        List<Integer> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(percentile30th), actual);
    }

    @Test
    void quickSelect70thPercentileOf10Elements() {
        List<Integer> elements = generateRandomIntegers(10);
        int actual = QuickSelect.select(elements, 6);

        List<Integer> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(6), actual);
    }

    @Test
    void quickSelect70thPercentileOfManyElements() {
        int percentile70th = NUM_RND_ELEMENTS / 10 * 7;
        List<Integer> elements = generateRandomIntegers(NUM_RND_ELEMENTS);
        int actual = QuickSelect.select(elements, percentile70th);

        List<Integer> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(percentile70th), actual);
    }

    @Test
    void quickSelectMedianOfThreeCharacters() {
        List<Character> elements = Arrays.asList('X', 'Z', 'Y');
        char actual = QuickSelect.select(elements, 1);
        assertEquals('Y', actual);
    }

    @Test
    void quickSelectMedianOfManyCharacters() {
        List<Character> elements = generateRandomCharacters(NUM_RND_ELEMENTS);
        char actual = QuickSelect.select(elements, NUM_RND_ELEMENTS / 30);

        List<Character> elementsSorted = getSortedCopyOfList(elements);
        assertEquals(elementsSorted.get(NUM_RND_ELEMENTS / 30), actual);
    }

    @Test
    void quickSelectNullList() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> QuickSelect.select((List<Integer>) null, 0));
        String expectedMsg = "The list of elements must not be null.";
        assertEquals(expectedMsg, exception.getMessage());
    }

    @Test
    void quickSelectEmptyList() {
        List<String> objects = Collections.emptyList();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> QuickSelect.select(objects, 0));
        String expectedMsg = "The list of elements must not be empty.";
        assertEquals(expectedMsg, exception.getMessage());
    }

    @Test
    void quickSelectIndexOutOfLeftBound() {
        IndexOutOfBoundsException exception = assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.select(Collections.singletonList(1), -1));
        String expectedMsg = "The index must not be negative.";
        assertEquals(expectedMsg, exception.getMessage());
    }

    @Test
    void quickSelectIndexOutOfRightBound() {
        IndexOutOfBoundsException exception = assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.select(Collections.singletonList(1), 1));
        String expectedMsg = "The index must be less than the number of elements.";
        assertEquals(expectedMsg, exception.getMessage());
    }

    @Test
    void quickSelectWithComparatorAndNthElementList() {
        List<String> words = Arrays.asList("banana", "apple", "cherry", "date");
        assertEquals("cherry", QuickSelect.select(words, 1, Comparator.reverseOrder()));
        assertPartitioned(words, 1, Comparator.reverseOrder());

        List<String> wordsCopy = Arrays.asList("banana", "apple", "cherry", "date");
        QuickSelect.nthElement(wordsCopy, 1, Comparator.reverseOrder());
        assertEquals("cherry", wordsCopy.get(1));
        assertPartitioned(wordsCopy, 1, Comparator.reverseOrder());

        List<Integer> nums = Arrays.asList(5, 3, 1, 4, 2);
        QuickSelect.nthElement(nums, 2);
        assertEquals(3, nums.get(2));
        assertPartitioned(nums, 2, Comparator.naturalOrder());
    }

    @Test
    void nthElementObjectArray() {
        Integer[] source = {9, 1, 5, 3, 7, 5, 2, 8, 4, 6};
        Integer[] sorted = source.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < source.length; k++) {
            Integer[] copy = source.clone();
            QuickSelect.nthElement(copy, k);
            assertEquals(sorted[k], copy[k]);
            assertPartitioned(Arrays.asList(copy), k, Comparator.naturalOrder());
        }

        Integer[] singleCopy = source.clone();
        assertEquals(sorted[4], QuickSelect.select(singleCopy, 4));

        String[] words = {"pear", "apple", "orange", "kiwi"};
        assertEquals("pear", QuickSelect.select(words, 0, Comparator.reverseOrder()));
    }

    @Test
    void nthElementIntArrayAndPartitionInvariant() {
        int[] source = RANDOM.ints(65, -50, 50).toArray();
        int[] sorted = source.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < source.length; k++) {
            int[] copy = source.clone();
            int selected = QuickSelect.select(copy, k);
            assertEquals(sorted[k], selected);
            assertEquals(sorted[k], copy[k]);
            for (int i = 0; i < k; i++) {
                assertTrue(copy[i] <= copy[k]);
            }
            for (int i = k + 1; i < copy.length; i++) {
                assertTrue(copy[i] >= copy[k]);
            }
        }
    }

    @Test
    void nthElementAllDuplicatesAndBoundaryValuesIntArray() {
        int[] duplicates = {7, 7, 7, 7, 7, 7};
        QuickSelect.nthElement(duplicates, 3);
        assertEquals(7, duplicates[3]);

        int[] extremes = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, 1};
        QuickSelect.nthElement(extremes, 0);
        assertEquals(Integer.MIN_VALUE, extremes[0]);
    }

    @Test
    void nthElementLongArray() {
        long[] source = {10_000_000_000L, Long.MIN_VALUE, 0L, Long.MAX_VALUE, -5L, 42L};
        long[] sorted = source.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < source.length; k++) {
            long[] copy = source.clone();
            assertEquals(sorted[k], QuickSelect.select(copy, k));
            for (int i = 0; i < k; i++) {
                assertTrue(copy[i] <= copy[k]);
            }
            for (int i = k + 1; i < copy.length; i++) {
                assertTrue(copy[i] >= copy[k]);
            }
        }
    }

    @Test
    void nthElementDoubleArray() {
        double[] source = {Double.NaN, -0.0, 0.0, -3.5, 2.25, Double.NEGATIVE_INFINITY};
        double[] sorted = source.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < source.length; k++) {
            double[] copy = source.clone();
            double actual = QuickSelect.select(copy, k);
            assertEquals(Double.doubleToLongBits(sorted[k]), Double.doubleToLongBits(actual));
            for (int i = 0; i < k; i++) {
                assertTrue(Double.compare(copy[i], copy[k]) <= 0);
            }
            for (int i = k + 1; i < copy.length; i++) {
                assertTrue(Double.compare(copy[i], copy[k]) >= 0);
            }
        }
    }

    @Test
    void nthElementSingleElementOverloads() {
        List<Integer> singleList = new ArrayList<>(Collections.singletonList(42));
        assertEquals(42, QuickSelect.select(singleList, 0, Comparator.naturalOrder()));
        QuickSelect.nthElement(singleList, 0);
        assertEquals(42, singleList.get(0));

        List<Integer> singleLinkedList = new LinkedList<>(Collections.singletonList(42));
        assertEquals(42, QuickSelect.select(singleLinkedList, 0));

        Integer[] singleObj = {42};
        assertEquals(42, QuickSelect.select(singleObj, 0));

        int[] singleInt = {42};
        assertEquals(42, QuickSelect.select(singleInt, 0));

        long[] singleLong = {42L};
        assertEquals(42L, QuickSelect.select(singleLong, 0));

        double[] singleDouble = {42.0};
        assertEquals(42.0, QuickSelect.select(singleDouble, 0));
    }

    @Test
    void nonRandomAccessLinkedListPartitionsInPlace() {
        List<Integer> source = generateRandomIntegers(40);
        List<Integer> sorted = getSortedCopyOfList(source);

        LinkedList<Integer> linked = new LinkedList<>(source);
        int medianIndex = source.size() / 2;
        assertEquals(sorted.get(medianIndex), QuickSelect.select(linked, medianIndex));
        assertPartitioned(linked, medianIndex, Comparator.naturalOrder());

        LinkedList<Integer> reversed = new LinkedList<>(source);
        QuickSelect.nthElement(reversed, 5, Comparator.reverseOrder());
        assertEquals(sorted.get(source.size() - 6), reversed.get(5));
        assertPartitioned(reversed, 5, Comparator.reverseOrder());
    }

    @Test
    void arrayValidationErrors() {
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement((List<Integer>) null, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.nthElement(Collections.<Integer>emptyList(), 0));
        assertThrows(NullPointerException.class, () -> QuickSelect.select(Arrays.asList(1, 2), 0, null));
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement((Integer[]) null, 0));
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement(new Integer[] {1, 2}, 0, null));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.nthElement(new Integer[] {}, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.nthElement(new Integer[] {1, 2}, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.nthElement(new Integer[] {1, 2}, 2));
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement((int[]) null, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.nthElement(new int[] {}, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.nthElement(new int[] {1, 2}, -1));
        assertThrows(IndexOutOfBoundsException.class, () -> QuickSelect.nthElement(new int[] {1, 2}, 2));
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement((long[]) null, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.nthElement(new long[] {}, 0));
        assertThrows(NullPointerException.class, () -> QuickSelect.nthElement((double[]) null, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.nthElement(new double[] {}, 0));
    }

    private static <T> void assertPartitioned(List<T> list, int k, Comparator<? super T> cmp) {
        T pivot = list.get(k);
        for (int i = 0; i < k; i++) {
            assertTrue(cmp.compare(list.get(i), pivot) <= 0);
        }
        for (int i = k + 1; i < list.size(); i++) {
            assertTrue(cmp.compare(list.get(i), pivot) >= 0);
        }
    }

    private static List<Integer> generateRandomIntegers(int n) {
        return RANDOM.ints(n).boxed().collect(Collectors.toList());
    }

    private static List<Character> generateRandomCharacters(int n) {
        return RANDOM.ints(n, ASCII_A, ASCII_Z).mapToObj(i -> (char) i).collect(Collectors.toList());
    }

    private static <T extends Comparable<T>> List<T> getSortedCopyOfList(Collection<T> list) {
        return list.stream().sorted().collect(Collectors.toList());
    }
}
