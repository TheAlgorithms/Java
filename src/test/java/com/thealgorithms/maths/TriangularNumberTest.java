package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TriangularNumberTest {

    @Test
    void testIsTriangular() {
        TriangularNumber triangularNumber = new TriangularNumber();
        assertThat(triangularNumber.isTriangular(0)).isTrue();
        assertThat(triangularNumber.isTriangular(1)).isTrue();
        assertThat(triangularNumber.isTriangular(3)).isTrue();
        assertThat(triangularNumber.isTriangular(6)).isTrue();
        assertThat(triangularNumber.isTriangular(10)).isTrue();
        assertThat(triangularNumber.isTriangular(5)).isFalse();
    }
}
