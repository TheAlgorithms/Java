package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TechNumberTest {

    @Test
    void testIsTech() {
        TechNumber techNumber = new TechNumber();
        assertThat(techNumber.isTech(2025)).isTrue();
        assertThat(techNumber.isTech(3025)).isTrue();
        assertThat(techNumber.isTech(9801)).isTrue();
        assertThat(techNumber.isTech(1234)).isFalse();
    }
}
