package com.thealgorithms.misc;

public final class MedianOfRunningArrayDouble extends MedianOfRunningArray<Double> {
    @Override
    public Double calculateAverage(final Double a, final Double b) {
        // Halving first avoids overflow but can round subnormal inputs to zero.
        final double sum = a + b;
        return Double.isInfinite(sum) ? a / 2.0 + b / 2.0 : sum / 2.0;
    }
}
