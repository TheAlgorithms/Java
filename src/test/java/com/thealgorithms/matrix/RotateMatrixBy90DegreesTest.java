package com.thealgorithms.matrix;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class RotateMatrixBy90DegreesTest {

    @Test
    void testRotate2x2Counterclockwise() {
        int[][] matrix = {{1, 2}, {3, 4}};
        Rotate.rotate(matrix);
        assertArrayEquals(new int[][] {{2, 4}, {1, 3}}, matrix);
    }

    @Test
    void testRotate3x3() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        Rotate.rotate(matrix);
        assertArrayEquals(new int[][] {{3, 6, 9}, {2, 5, 8}, {1, 4, 7}}, matrix);
    }

    @Test
    void testRotateSingleElement() {
        int[][] matrix = {{5}};
        Rotate.rotate(matrix);
        assertArrayEquals(new int[][] {{5}}, matrix);
    }

    @Test
    void testRotateEmptyMatrix() {
        int[][] matrix = {};
        Rotate.rotate(matrix);
        assertArrayEquals(new int[][] {}, matrix);
    }

    @Test
    void testFourRotationsRestoreOriginal() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int i = 0; i < 4; i++) {
            Rotate.rotate(matrix);
        }
        assertArrayEquals(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, matrix);
    }
}
