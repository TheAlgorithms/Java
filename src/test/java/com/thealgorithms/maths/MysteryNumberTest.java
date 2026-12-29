package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class MysteryNumberTest {

    @Test
    void testIsMystery() {
        MysteryNumber mysteryNumber = new MysteryNumber();
        assertThat(mysteryNumber.isMystery(22)).isTrue(); // 11 + 11
        assertThat(mysteryNumber.isMystery(12)).isTrue(); // 1 + 11
        assertThat(mysteryNumber.isMystery(3)).isTrue();  // 1 + 2
    }
}
