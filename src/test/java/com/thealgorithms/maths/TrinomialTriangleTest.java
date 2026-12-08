package com.thealgorithms.maths;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TrinomialTriangleTest {

    @Test
    void apexIsOne() {
        assertEquals(1, TrinomialTriangle.trinomialValue(0, 0));
    }

    @Test
    void thirdRow() {
        assertEquals(3, TrinomialTriangle.trinomialValue(2, 0));
        assertEquals(2, TrinomialTriangle.trinomialValue(2, 1));
        assertEquals(1, TrinomialTriangle.trinomialValue(2, 2));
    }

    @Test
    void centralValues() {
        assertEquals(7, TrinomialTriangle.trinomialValue(3, 0));
        assertEquals(19, TrinomialTriangle.trinomialValue(4, 0));
    }

    @Test
    void symmetry() {
        assertEquals(10, TrinomialTriangle.trinomialValue(4, -2));
        assertEquals(10, TrinomialTriangle.trinomialValue(4, 2));
    }

    @Test
    void outOfRange() {
        assertEquals(0, TrinomialTriangle.trinomialValue(2, 3));
        assertEquals(0, TrinomialTriangle.trinomialValue(2, -3));
    }
}
