package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PronicNumberCheckerTest {

    @Test
    void testIsPronic() {
        PronicNumberChecker pronicNumberChecker = new PronicNumberChecker();
        assertThat(pronicNumberChecker.isPronic(0)).isTrue();  // 0 * 1
        assertThat(pronicNumberChecker.isPronic(2)).isTrue();  // 1 * 2
        assertThat(pronicNumberChecker.isPronic(6)).isTrue();  // 2 * 3
        assertThat(pronicNumberChecker.isPronic(12)).isTrue(); // 3 * 4
        assertThat(pronicNumberChecker.isPronic(5)).isFalse();
    }
}
