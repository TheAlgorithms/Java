package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class BinarySearch2dArrayTest {

    @Test
    // valid test case
    public void binarySearch2dArrayTestMiddle() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 6;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(1, ans[0]);
        assertEquals(1, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestMiddleSide() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 8;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(1, ans[0]);
        assertEquals(3, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestUpper() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 2;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(0, ans[0]);
        assertEquals(1, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestUpperSide() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 1;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(0, ans[0]);
        assertEquals(0, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestLower() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 10;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(2, ans[0]);
        assertEquals(1, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestLowerSide() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 11;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(2, ans[0]);
        assertEquals(2, ans[1]);
    }

    @Test
    // valid test case
    public void binarySearch2dArrayTestNotFound() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 100;

        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(-1, ans[0]);
        assertEquals(-1, ans[1]);
    }

    /**
     * Test if the method works with an array that only has one row.
     */
    @Test
    public void binarySearch2dArrayTestOneRow() {
        int[][] arr = {{1, 2, 3, 4}};
        int target = 2;

        // Assert that the requirement, that the array only has one row, is fulfilled.
        assertEquals(arr.length, 1);
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(0, ans[0]);
        assertEquals(1, ans[1]);
    }

    /**
     * Test if the method works with the target in the middle of the input.
     */
    @Test
    public void binarySearch2dArrayTestTargetInMiddle() {
        int[][] arr = {{1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {11, 12, 13, 14, 15}};
        int target = 8;
        // Assert that the requirement, that the target is in the middle row and middle column, is
        // fulfilled.
        assertEquals(target, arr[arr.length / 2][arr[0].length / 2]);
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(1, ans[0]);
        assertEquals(2, ans[1]);
    }

    /**
     * Test if the method works with the target in the middle column,
     * in the row above the middle row.
     */
    @Test
    public void binarySearch2dArrayTestTargetAboveMiddleRowInMiddleColumn() {
        int[][] arr = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        int target = 3;

        // Assert that the requirement, that he target is in the middle column,
        // in an array with an even number of columns, and on the row "above" the middle row.
        assertEquals(0, arr[0].length % 2);
        assertEquals(target, arr[arr.length / 2 - 1][arr[0].length / 2]);
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        System.out.println(Arrays.toString(ans));
        assertEquals(0, ans[0]);
        assertEquals(2, ans[1]);
    }

    /**
     * Test if the method works with an empty array.
     */
    @Test
    public void binarySearch2dArrayTestEmptyArray() {
        int[][] arr = {};
        int target = 5;

        // Assert that an empty array is not valid input for the method.
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> BinarySearch2dArray.binarySearch(arr, target));
    }

    @Test
    public void binarySearch2dArrayTestSingleRowTargetNotFoundGreater() {
        int[][] arr = {{1, 2, 3, 4}};
        int target = 10;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }

    @Test
    public void binarySearch2dArrayTestSingleRowTargetNotFoundSmaller() {
        int[][] arr = {{1, 2, 3, 4}};
        int target = 0;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }

    @Test
    public void binarySearch2dArrayTestSingleColumnPresent() {
        int[][] arr = {{1}, {3}, {5}};
        int target = 3;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {1, 0}, ans);
    }

    @Test
    public void binarySearch2dArrayTestSingleColumnNotFound() {
        int[][] arr = {{1}, {3}, {5}};
        int target = 4;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }

    @Test
    public void binarySearch2dArrayTestSingleElementPresent() {
        int[][] arr = {{42}};
        int target = 42;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {0, 0}, ans);
    }

    @Test
    public void binarySearch2dArrayTestSingleElementNotFound() {
        int[][] arr = {{42}};
        int target = 10;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }

    @Test
    public void binarySearch2dArrayTestTwoColumnsTargetInFirstColumn() {
        int[][] arr = {{9, 23}, {26, 30}};
        int target = 26;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {1, 0}, ans);
    }

    @Test
    public void binarySearch2dArrayTestTwoColumnsTargetNotFound() {
        int[][] arr = {{9, 23}, {26, 30}};
        int target = 28;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }

    @Test
    public void binarySearch2dArrayTestTwoColumnsLargerMatrix() {
        int[][] arr = {{1, 4}, {5, 8}, {9, 12}, {13, 16}};
        int target = 13;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {3, 0}, ans);
    }

    @Test
    public void binarySearch2dArrayTestTargetInValueGap() {
        int[][] arr = {{1, 5, 9}, {10, 14, 18}, {20, 24, 28}};
        int target = 7;
        int[] ans = BinarySearch2dArray.binarySearch(arr, target);
        assertArrayEquals(new int[] {-1, -1}, ans);
    }
}
