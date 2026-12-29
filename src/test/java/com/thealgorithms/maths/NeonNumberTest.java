package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class NeonNumberTest {

    @Test
    void testIsNeon() {
        NeonNumber neonNumber = new NeonNumber();
        assertThat(neonNumber.isNeon(0)).isTrue();
        assertThat(neonNumber.isNeon(1)).isTrue();
        assertThat(neonNumber.isNeon(9)).isTrue();
        assertThat(neonNumber.isNeon(8)).isFalse();
        assertThat(neonNumber.isNeon(10)).isFalse();
    }
}
