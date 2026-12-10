package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the MetaBinarySearch class.
 */
class MetaBinarySearchTest {

    /**
     * Test for meta binary search when the element is found.
     */
    @Test
    void testMetaBinarySearchFound() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512};
        Integer key = 128;
        int expectedIndex = 7; // Index of the key in the array
        assertEquals(expectedIndex, metaBinarySearch.find(array, key), "The index of the found element should be 7.");
    }

    /**
     * Test for meta binary search when the element is not present in the array.
     */
    @Test
    void testMetaBinarySearchNotFound() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        Integer key = 6; // Element not present in the array
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for meta binary search with a key smaller than every element.
     */
    @Test
    void testMetaBinarySearchKeySmallerThanAll() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        Integer key = 0; // Smaller than the first element
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for meta binary search with a key larger than every element.
     */
    @Test
    void testMetaBinarySearchKeyLargerThanAll() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        Integer key = 100; // Larger than the last element
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for meta binary search with the first element as the key.
     */
    @Test
    void testMetaBinarySearchFirstElement() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        Integer key = 1; // First element
        assertEquals(0, metaBinarySearch.find(array, key), "The index of the first element should be 0.");
    }

    /**
     * Test for meta binary search with the last element as the key.
     */
    @Test
    void testMetaBinarySearchLastElement() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        Integer key = 16; // Last element
        assertEquals(4, metaBinarySearch.find(array, key), "The index of the last element should be 4.");
    }

    /**
     * Test for meta binary search with a single element present.
     */
    @Test
    void testMetaBinarySearchSingleElementFound() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1};
        Integer key = 1; // Only element present
        assertEquals(0, metaBinarySearch.find(array, key), "The index of the single element should be 0.");
    }

    /**
     * Test for meta binary search with a single element not present.
     */
    @Test
    void testMetaBinarySearchSingleElementNotFound() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1};
        Integer key = 2; // Key not present
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in the array.");
    }

    /**
     * Test for meta binary search with duplicate elements.
     */
    @Test
    void testMetaBinarySearchDuplicates() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 2, 2, 4, 8};
        Integer key = 2; // Present three times
        int result = metaBinarySearch.find(array, key);
        assertTrue(result >= 1 && result <= 3 && array[result].equals(key), "The result should be an index of the key.");
    }

    /**
     * Test for meta binary search with an empty array.
     */
    @Test
    void testMetaBinarySearchEmptyArray() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {}; // Empty array
        Integer key = 1; // Key not present
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in an empty array.");
    }

    /**
     * Test for meta binary search with a null array.
     */
    @Test
    void testMetaBinarySearchNullArray() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer key = 1;
        assertEquals(-1, metaBinarySearch.find(null, key), "The element should not be found in a null array.");
    }

    /**
     * Test for meta binary search with a null key.
     */
    @Test
    void testMetaBinarySearchNullKey() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = {1, 2, 4, 8, 16};
        assertEquals(-1, metaBinarySearch.find(array, null), "A null search key should return -1.");
    }

    /**
     * Test for meta binary search on a large array.
     */
    @Test
    void testMetaBinarySearchLargeArray() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = new Integer[10000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i * 2;
        } // Array from 0 to 19998, step 2
        Integer key = 9998; // Present in the array
        assertEquals(4999, metaBinarySearch.find(array, key), "The index of the found element should be 4999.");
    }

    /**
     * Test for meta binary search on a large array with a non-existent key.
     */
    @Test
    void testMetaBinarySearchLargeArrayNotFound() {
        MetaBinarySearch metaBinarySearch = new MetaBinarySearch();
        Integer[] array = new Integer[10000];
        for (int i = 0; i < array.length; i++) {
            array[i] = i * 2;
        } // Array from 0 to 19998, step 2
        Integer key = 9999; // Key not present
        assertEquals(-1, metaBinarySearch.find(array, key), "The element should not be found in the array.");
    }
}
