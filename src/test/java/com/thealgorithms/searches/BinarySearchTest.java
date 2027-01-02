package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the BinarySearch class.
 */
class BinarySearchTest {

    /**
     * Test for basic binary search functionality.
     */
    @Test
    void testBinarySearchFound() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int key = 7;
        int expectedIndex = 6; // Index of the key in the array
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the found element should be 6.");
    }

    /**
     * Test for binary search when the element is not present.
     */
    @Test
    void testBinarySearchNotFound() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 3, 4, 5};
        int key = 6; // Element not present in the array
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for binary search with first element as the key.
     */
    @Test
    void testBinarySearchFirstElement() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 3, 4, 5};
        int key = 1; // First element
        int expectedIndex = 0; // Index of the key in the array
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the first element should be 0.");
    }

    /**
     * Test for binary search with last element as the key.
     */
    @Test
    void testBinarySearchLastElement() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 3, 4, 5};
        int key = 5; // Last element
        int expectedIndex = 4; // Index of the key in the array
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the last element should be 4.");
    }

    /**
     * Test for binary search with a single element present.
     */
    @Test
    void testBinarySearchSingleElementFound() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1};
        int key = 1; // Only element present
        int expectedIndex = 0; // Index of the key in the array
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the single element should be 0.");
    }

    /**
     * Test for binary search with a single element not present.
     */
    @Test
    void testBinarySearchSingleElementNotFound() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1};
        int key = 2; // Key not present
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for binary search with an empty array.
     */
    @Test
    void testBinarySearchEmptyArray() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {}; // Empty array
        int key = 1; // Key not present
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in an empty array.");
    }

    /**
     * Test for binary search on large array.
     */
    @Test
    void testBinarySearchLargeArray() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = IntStream.range(0, 10000).boxed().toArray(Integer[] ::new); // Array from 0 to 9999
        int key = 9999; // Last element
        int expectedIndex = 9999; // Index of the last element
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the last element should be 9999.");
    }

    /**
     * Test for binary search with null array.
     */
    @Test
    void testBinarySearchNullArray() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = null;
        int key = 5; // Key to search
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in a null array.");
    }

    /**
     * Test for binary search with duplicate elements.
     */
    @Test
    void testBinarySearchWithDuplicates() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 2, 2, 3};
        int key = 2; // Element present multiple times

        int result = binarySearch.find(array, key);
        assertEquals(2, array[result], "The returned index should contain the searched element.");
    }

    /**
     * Test for binary search where all elements are the same.
     */
    @Test
    void testBinarySearchAllElementsSame() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {5, 5, 5, 5, 5};
        int key = 5; // All elements match

        int result = binarySearch.find(array, key);
        assertEquals(5, array[result], "The returned index should contain the searched element.");
    }

    /**
     * Test for binary search with negative numbers.
     */
    @Test
    void testBinarySearchNegativeNumbers() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {-10, -5, 0, 5, 10};
        int key = -5; // Element present
        int expectedIndex = 1; // Index of the element
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the element should be 1.");
    }

    /**
     * Test for binary search when key is smaller than all elements.
     */
    @Test
    void testBinarySearchKeySmallerThanAll() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {10, 20, 30};
        int key = 5; // Smaller than all elements
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for binary search when key is larger than all elements.
     */
    @Test
    void testBinarySearchKeyLargerThanAll() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {10, 20, 30};
        int key = 40; // Larger than all elements
        int expectedIndex = -1; // Key not found
        assertEquals(expectedIndex, binarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for binary search with String array.
     */
    @Test
    void testBinarySearchStrings() {
        BinarySearch binarySearch = new BinarySearch();
        String[] array = {"apple", "banana", "cherry", "date"};
        String key = "cherry"; // Element present
        int expectedIndex = 2; // Index of the element
        assertEquals(expectedIndex, binarySearch.find(array, key), "The index of the element should be 2.");
    }

    /**
     * Test for binary search with a null key.
     */
    @Test
    void testBinarySearchNullKey() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {1, 2, 3, 4, 5};
        Integer key = null;
        int expectedIndex = -1;
        assertEquals(expectedIndex, binarySearch.find(array, key), "A null key should return -1.");
    }

    /**
     * Test for binary search with minimum and maximum integer values.
     */
    @Test
    void testBinarySearchIntegerBoundaries() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};

        assertEquals(0, binarySearch.find(array, Integer.MIN_VALUE), "The minimum integer value should be found at index 0.");
        assertEquals(4, binarySearch.find(array, Integer.MAX_VALUE), "The maximum integer value should be found at index 4.");
    }

    /**
     * Test for binary search when the key is missing within the array's range.
     */
    @Test
    void testBinarySearchMissingElementWithinRange() {
        BinarySearch binarySearch = new BinarySearch();
        Integer[] array = {10, 20, 30, 40, 50};
        int key = 25;
        int expectedIndex = -1;
        assertEquals(expectedIndex, binarySearch.find(array, key), "A missing element within the range should return -1.");
    }
}
