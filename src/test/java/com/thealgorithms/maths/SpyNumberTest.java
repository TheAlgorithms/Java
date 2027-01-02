package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class SpyNumberTest {

    @Test
    void testIsSpy() {
        assertThat(SpyNumber.isSpy(1124)).isTrue();
        assertThat(SpyNumber.isSpy(22)).isTrue();
        assertThat(SpyNumber.isSpy(123)).isTrue();
        assertThat(SpyNumber.isSpy(12)).isFalse();
        assertThat(SpyNumber.isSpy(0)).isTrue();
        assertThat(SpyNumber.isSpy(10)).isFalse();
        assertThat(SpyNumber.isSpy(-22)).isFalse();
    }
}
