package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TrimorphicNumberTest {

    @Test
    void testIsTrimorphic() {
        assertThat(TrimorphicNumber.isTrimorphic(4)).isTrue();
        assertThat(TrimorphicNumber.isTrimorphic(5)).isTrue();
        assertThat(TrimorphicNumber.isTrimorphic(24)).isTrue();
        assertThat(TrimorphicNumber.isTrimorphic(10)).isFalse();
        assertThat(TrimorphicNumber.isTrimorphic(0)).isTrue();
        assertThat(TrimorphicNumber.isTrimorphic(-24)).isFalse();
        assertThat(TrimorphicNumber.isTrimorphic(5_000_001)).isTrue();
        assertThat(TrimorphicNumber.isTrimorphic(5_000_002)).isFalse();
    }
}
