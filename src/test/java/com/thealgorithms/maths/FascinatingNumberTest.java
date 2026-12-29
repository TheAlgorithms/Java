package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FascinatingNumberTest {

    @Test
    void testIsFascinating() {
        FascinatingNumber fascinatingNumber = new FascinatingNumber();
        assertThat(fascinatingNumber.isFascinating(192)).isTrue();
        assertThat(fascinatingNumber.isFascinating(273)).isTrue();
        assertThat(fascinatingNumber.isFascinating(327)).isTrue();
        assertThat(fascinatingNumber.isFascinating(100)).isFalse();
    }
}
