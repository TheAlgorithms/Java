package com.thealgorithms.datastructures.heaps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MedianFinderTest {
    @Test
    public void testMedianMaintenance() {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        assertEquals(1.5, mf.findMedian());
        mf.addNum(3);
        assertEquals(2.0, mf.findMedian());
    }

    @Test
    public void testMedianOfValuesNearIntegerMax() {
        MedianFinder mf = new MedianFinder();
        mf.addNum(Integer.MAX_VALUE);
        mf.addNum(Integer.MAX_VALUE - 1);
        assertEquals(2147483646.5, mf.findMedian());
    }

    @Test
    public void testMedianOfValuesNearIntegerMin() {
        MedianFinder mf = new MedianFinder();
        mf.addNum(Integer.MIN_VALUE);
        mf.addNum(Integer.MIN_VALUE + 1);
        assertEquals(-2147483647.5, mf.findMedian());
    }

    @Test
    public void testMedianOfValuesFarApart() {
        MedianFinder mf = new MedianFinder();
        mf.addNum(Integer.MIN_VALUE);
        mf.addNum(1);
        mf.addNum(2);
        mf.addNum(3);
        assertEquals(1.5, mf.findMedian());
    }
}
