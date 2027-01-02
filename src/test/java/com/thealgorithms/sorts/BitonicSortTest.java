package com.thealgorithms.sorts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

public class BitonicSortTest extends SortingAlgorithmTest {
    @Override
    SortAlgorithm getSortAlgorithm() {
        return new BitonicSort();
    }

    @Test
    void shouldRejectNullArray() {
        assertThrows(IllegalArgumentException.class, () -> getSortAlgorithm().sort((Integer[]) null));
    }

    @Test
    void shouldKeepDistinctMaximaThatCompareAsEqual() {
        BigDecimal one = BigDecimal.ONE;
        BigDecimal oneWithScale = new BigDecimal("1.0");
        BigDecimal zero = new BigDecimal("0.00");

        BigDecimal[] sorted = getSortAlgorithm().sort(new BigDecimal[] {one, oneWithScale, zero});

        assertThat(sorted).isSorted().containsExactlyInAnyOrder(zero, one, oneWithScale);
    }
}
