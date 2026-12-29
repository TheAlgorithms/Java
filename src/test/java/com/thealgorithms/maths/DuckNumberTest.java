package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class DuckNumberTest {

    @Test
    void testIsDuck() {
        DuckNumber duckNumber = new DuckNumber();
        assertThat(duckNumber.isDuck(3210)).isTrue();
        assertThat(duckNumber.isDuck(705)).isTrue();
        assertThat(duckNumber.isDuck(1234)).isFalse();
    }
}
