package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TriangularNumberTest {

    @Test
    void testIsTriangular() {
        assertThat(TriangularNumber.isTriangular(0)).isTrue();
        assertThat(TriangularNumber.isTriangular(1)).isTrue();
        assertThat(TriangularNumber.isTriangular(3)).isTrue();
        assertThat(TriangularNumber.isTriangular(6)).isTrue();
        assertThat(TriangularNumber.isTriangular(10)).isTrue();
        assertThat(TriangularNumber.isTriangular(5)).isFalse();
        assertThat(TriangularNumber.isTriangular(-1)).isFalse();
        assertThat(TriangularNumber.isTriangular(2_147_450_880)).isTrue();
        assertThat(TriangularNumber.isTriangular(2_147_450_881)).isFalse();
        assertThat(TriangularNumber.isTriangular(Integer.MAX_VALUE)).isFalse();
    }
}
