package com.thealgorithms.misc;

public final class MedianOfRunningArrayFloat extends MedianOfRunningArray<Float> {
    @Override
    public Float calculateAverage(final Float a, final Float b) {
        final double sum = (double) a + b;
        return (float) (sum / 2.0);
    }
}
