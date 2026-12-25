package com.thealgorithms.datastructures.trees;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NearestRightKeyTest {

    @Test
    void testEmptyTree() {
        assertEquals(0, NearestRightKey.nearestRightKey(null, 5));
    }

    @Test
    void testStandardCasesAndNoMatch() {
        NRKTree root = new NRKTree(10);
        root.insertKey(root, 5);
        root.insertKey(root, 15);
        root.insertKey(root, 12);

        assertEquals(5, NearestRightKey.nearestRightKey(root, 3));
        assertEquals(10, NearestRightKey.nearestRightKey(root, 5));
        assertEquals(12, NearestRightKey.nearestRightKey(root, 10));
        assertEquals(15, NearestRightKey.nearestRightKey(root, 12));
        assertEquals(0, NearestRightKey.nearestRightKey(root, 15));
    }

    @Test
    void testZeroKeyIsNotTreatedAsMissing() {
        NRKTree root = new NRKTree(5);
        root.insertKey(root, 0);
        root.insertKey(root, 10);

        assertEquals(0, NearestRightKey.nearestRightKey(root, -1));
        assertEquals(5, NearestRightKey.nearestRightKey(root, 0));
    }

    @Test
    void testNegativeKeys() {
        NRKTree root = new NRKTree(-10);
        root.insertKey(root, -20);
        root.insertKey(root, -5);

        assertEquals(-20, NearestRightKey.nearestRightKey(root, -25));
        assertEquals(-10, NearestRightKey.nearestRightKey(root, -15));
        assertEquals(-5, NearestRightKey.nearestRightKey(root, -10));
    }

    @Test
    void testExtremeIntValuesNoOverflow() {
        NRKTree root = new NRKTree(10);
        root.insertKey(root, 20);
        assertEquals(10, NearestRightKey.nearestRightKey(root, Integer.MIN_VALUE));

        NRKTree minRoot = new NRKTree(Integer.MIN_VALUE);
        minRoot.insertKey(minRoot, 50);
        assertEquals(50, NearestRightKey.nearestRightKey(minRoot, 10));

        NRKTree maxCheck = new NRKTree(-2);
        maxCheck.insertKey(maxCheck, 10);
        assertEquals(0, NearestRightKey.nearestRightKey(maxCheck, Integer.MAX_VALUE));
    }
}
