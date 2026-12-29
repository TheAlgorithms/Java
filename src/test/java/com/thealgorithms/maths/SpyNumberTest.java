package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SpyNumberTest {

    @Test
    void testIsSpy() {
        SpyNumber spyNumber = new SpyNumber();
        assertThat(spyNumber.isSpy(1124)).isTrue();
        assertThat(spyNumber.isSpy(22)).isTrue();
        assertThat(spyNumber.isSpy(123)).isTrue();
        assertThat(spyNumber.isSpy(12)).isFalse();
    }
}
