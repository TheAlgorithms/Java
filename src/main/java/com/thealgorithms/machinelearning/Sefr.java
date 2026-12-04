package com.thealgorithms.machinelearning;

import java.util.Arrays;

/**
 * SEFR (Simple, Effective and Fast linear classifieR).
 *
 * <p>SEFR trains a linear classifier in a single pass over the data, with no
 * iterations, no learning rate and no hyperparameters. It was designed for
 * training on very small devices such as microcontrollers.
 *
 * <p>For two classes, every feature is first min-max scaled to [0, 1] with the
 * training data. With {@code p[j]} and {@code n[j]} the means of feature
 * {@code j} over the positive and the negative samples, the weight is
 * {@code w[j] = (p[j] - n[j]) / (p[j] + n[j])}, so every weight lies in
 * [-1, 1]. The threshold {@code b} is the average of the two class mean scores
 * {@code w . x}, weighted by the size of the opposite class. A sample is
 * positive when {@code w . x - b > 0}.
 *
 * <p>Labels may be any integers. With two distinct labels, the larger one is
 * treated as the positive class. With more labels, one weight vector is
 * trained per label (one-vs-rest) and the label with the largest score
 * {@code w . x - b} is predicted.
 *
 * <p>Training takes O(samples * features + classes * features) time and the
 * model takes O(classes * features) space.
 *
 * @see <a href="https://arxiv.org/abs/2006.04620">SEFR: A Fast Linear-Time
 *      Classifier for Ultra-Low Power Devices</a>
 */
public final class Sefr {
    private int[] classes;
    private double[][] weights;
    private double[] bias;
    private double[] featureMin;
    private double[] featureRange;

    /**
     * Fits the classifier.
     *
     * @param features training samples, one row per sample, all rows of equal
     *                 length
     * @param labels class label of each row of {@code features}
     * @throws IllegalArgumentException if the inputs are empty, of different
     *                                  lengths, not finite, or hold fewer than
     *                                  two distinct labels
     */
    public void fit(double[][] features, int[] labels) {
        if (features == null || labels == null || features.length == 0 || features.length != labels.length) {
            throw new IllegalArgumentException("features and labels must be non-empty and of equal length");
        }
        final int numFeatures = features[0].length;
        if (numFeatures == 0) {
            throw new IllegalArgumentException("samples must have at least one feature");
        }
        for (double[] row : features) {
            checkRow(row, numFeatures);
        }
        final int[] sortedLabels = Arrays.stream(labels).distinct().sorted().toArray();
        if (sortedLabels.length < 2) {
            throw new IllegalArgumentException("SEFR needs at least two distinct labels");
        }

        final double[] min = features[0].clone();
        final double[] range = features[0].clone();
        for (double[] row : features) {
            for (int j = 0; j < numFeatures; j++) {
                min[j] = Math.min(min[j], row[j]);
                range[j] = Math.max(range[j], row[j]);
            }
        }
        for (int j = 0; j < numFeatures; j++) {
            range[j] -= min[j];
            if (range[j] == 0.0) {
                range[j] = 1.0;
            }
        }

        // Two classes need a single weight vector, scored for the larger label.
        final int[] positives = sortedLabels.length == 2 ? new int[] {sortedLabels[1]} : sortedLabels;
        final double[][] scaled = new double[features.length][];
        for (int i = 0; i < features.length; i++) {
            scaled[i] = scale(features[i], min, range);
        }
        final double[][] w = new double[positives.length][];
        final double[] b = new double[positives.length];
        for (int k = 0; k < positives.length; k++) {
            w[k] = trainWeights(scaled, labels, positives[k]);
            b[k] = trainBias(scaled, labels, positives[k], w[k]);
        }

        this.classes = sortedLabels;
        this.featureMin = min;
        this.featureRange = range;
        this.weights = w;
        this.bias = b;
    }

    /**
     * Returns the score {@code w . x - b} of one sample for each weight vector.
     * With two classes there is a single score, positive for the larger label.
     *
     * @param sample feature vector with as many values as the training rows
     * @return one score per weight vector
     * @throws IllegalStateException if the classifier has not been fitted
     * @throws IllegalArgumentException if the sample has the wrong length or is
     *                                  not finite
     */
    public double[] decisionFunction(double[] sample) {
        if (weights == null) {
            throw new IllegalStateException("classifier has not been fitted");
        }
        checkRow(sample, featureMin.length);
        final double[] z = scale(sample, featureMin, featureRange);
        final double[] scores = new double[weights.length];
        for (int k = 0; k < weights.length; k++) {
            scores[k] = dot(weights[k], z) - bias[k];
        }
        return scores;
    }

    /**
     * Predicts the label of one sample.
     *
     * @param sample feature vector with as many values as the training rows
     * @return the predicted label
     */
    public int predict(double[] sample) {
        final double[] scores = decisionFunction(sample);
        if (classes.length == 2) {
            return scores[0] > 0.0 ? classes[1] : classes[0];
        }
        int best = 0;
        for (int k = 1; k < scores.length; k++) {
            if (scores[k] > scores[best]) {
                best = k;
            }
        }
        return classes[best];
    }

    /**
     * Predicts the labels of several samples.
     *
     * @param samples feature vectors, one row per sample
     * @return the predicted label of each row
     */
    public int[] predict(double[][] samples) {
        final int[] predictions = new int[samples.length];
        for (int i = 0; i < samples.length; i++) {
            predictions[i] = predict(samples[i]);
        }
        return predictions;
    }

    /**
     * Returns a copy of the weight vectors, one row per weight vector, in the
     * min-max scaled feature space.
     *
     * @return the weights
     * @throws IllegalStateException if the classifier has not been fitted
     */
    public double[][] getWeights() {
        if (weights == null) {
            throw new IllegalStateException("classifier has not been fitted");
        }
        final double[][] copy = new double[weights.length][];
        for (int k = 0; k < weights.length; k++) {
            copy[k] = weights[k].clone();
        }
        return copy;
    }

    private static double[] trainWeights(double[][] scaled, int[] labels, int positive) {
        final int numFeatures = scaled[0].length;
        final double[] posSum = new double[numFeatures];
        final double[] negSum = new double[numFeatures];
        int numPos = 0;
        for (int i = 0; i < scaled.length; i++) {
            final double[] target = labels[i] == positive ? posSum : negSum;
            if (labels[i] == positive) {
                numPos++;
            }
            for (int j = 0; j < numFeatures; j++) {
                target[j] += scaled[i][j];
            }
        }
        final int numNeg = scaled.length - numPos;
        final double[] w = new double[numFeatures];
        for (int j = 0; j < numFeatures; j++) {
            final double p = posSum[j] / numPos;
            final double n = negSum[j] / numNeg;
            w[j] = p + n > 0.0 ? (p - n) / (p + n) : 0.0;
        }
        return w;
    }

    private static double trainBias(double[][] scaled, int[] labels, int positive, double[] w) {
        double posScore = 0.0;
        double negScore = 0.0;
        int numPos = 0;
        for (int i = 0; i < scaled.length; i++) {
            final double s = dot(w, scaled[i]);
            if (labels[i] == positive) {
                posScore += s;
                numPos++;
            } else {
                negScore += s;
            }
        }
        final int numNeg = scaled.length - numPos;
        // Mean scores of each class, weighted by the size of the opposite class.
        return (numNeg * (posScore / numPos) + numPos * (negScore / numNeg)) / scaled.length;
    }

    private static double[] scale(double[] row, double[] min, double[] range) {
        final double[] z = new double[row.length];
        for (int j = 0; j < row.length; j++) {
            z[j] = (row[j] - min[j]) / range[j];
        }
        return z;
    }

    private static double dot(double[] a, double[] b) {
        double s = 0.0;
        for (int j = 0; j < a.length; j++) {
            s += a[j] * b[j];
        }
        return s;
    }

    private static void checkRow(double[] row, int numFeatures) {
        if (row == null || row.length != numFeatures) {
            throw new IllegalArgumentException("every sample must have " + numFeatures + " features");
        }
        for (double v : row) {
            if (!Double.isFinite(v)) {
                throw new IllegalArgumentException("features must be finite numbers");
            }
        }
    }
}
