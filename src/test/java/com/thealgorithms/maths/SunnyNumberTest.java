package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SunnyNumberTest {

    @Test
    void testIsSunny() {
        SunnyNumber sunnyNumber = new SunnyNumber();
        assertThat(sunnyNumber.isSunny(8)).isTrue();
        assertThat(sunnyNumber.isSunny(3)).isTrue();
        assertThat(sunnyNumber.isSunny(15)).isTrue();
        assertThat(sunnyNumber.isSunny(4)).isFalse();
    }
}
