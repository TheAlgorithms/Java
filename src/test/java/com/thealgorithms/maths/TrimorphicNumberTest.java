package com.thealgorithms.maths;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class TrimorphicNumberTest {

    @Test
    void testIsTrimorphic() {
        TrimorphicNumber trimorphicNumber = new TrimorphicNumber();
        assertThat(trimorphicNumber.isTrimorphic(4)).isTrue();
        assertThat(trimorphicNumber.isTrimorphic(5)).isTrue();
        assertThat(trimorphicNumber.isTrimorphic(24)).isTrue();
        assertThat(trimorphicNumber.isTrimorphic(10)).isFalse();
    }
}
