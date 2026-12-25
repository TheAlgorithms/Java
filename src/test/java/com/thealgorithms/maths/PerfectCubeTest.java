package com.thealgorithms.maths;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PerfectCubeTest {

    @Test
    public void perfectCube() {

        Assertions.assertTrue(PerfectCube.isPerfectCube(-27));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(-27));
        Assertions.assertTrue(PerfectCube.isPerfectCube(-1));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(-1));
        Assertions.assertTrue(PerfectCube.isPerfectCube(0));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(0));
        Assertions.assertTrue(PerfectCube.isPerfectCube(1));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(1));
        Assertions.assertTrue(PerfectCube.isPerfectCube(8));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(8));
        Assertions.assertTrue(PerfectCube.isPerfectCube(27));
        Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(27));

        Assertions.assertFalse(PerfectCube.isPerfectCube(-9));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(-9));
        Assertions.assertFalse(PerfectCube.isPerfectCube(2));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(2));
        Assertions.assertFalse(PerfectCube.isPerfectCube(4));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(4));
        Assertions.assertFalse(PerfectCube.isPerfectCube(30));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(30));
    }

    @Test
    public void allPerfectCubesInIntRange() {
        // 1290^3 is the largest perfect cube that fits in an int
        for (int root = -1290; root <= 1290; root++) {
            final int cube = root * root * root;
            Assertions.assertTrue(PerfectCube.isPerfectCube(cube), () -> cube + " is a perfect cube");
            Assertions.assertTrue(PerfectCube.isPerfectCubeMathCbrt(cube), () -> cube + " is a perfect cube");
        }
    }

    @Test
    public void neighboursOfPerfectCubesAreNotPerfectCubes() {
        for (int root = 2; root <= 1290; root++) {
            final int cube = root * root * root;
            Assertions.assertFalse(PerfectCube.isPerfectCube(cube - 1));
            Assertions.assertFalse(PerfectCube.isPerfectCube(cube + 1));
            Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(cube - 1));
            Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(cube + 1));
        }
    }

    @Test
    public void integerLimitsAreNotPerfectCubes() {
        Assertions.assertFalse(PerfectCube.isPerfectCube(Integer.MAX_VALUE));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(Integer.MAX_VALUE));
        Assertions.assertFalse(PerfectCube.isPerfectCube(Integer.MIN_VALUE));
        Assertions.assertFalse(PerfectCube.isPerfectCubeMathCbrt(Integer.MIN_VALUE));
    }
}
