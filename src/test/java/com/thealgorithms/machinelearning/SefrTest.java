package com.thealgorithms.machinelearning;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SefrTest {

    @Test
    void computesWeightsAndBiasByHand() {
        // Scaled to [0, 1]: class 0 rows are {0, 0} and {0, 1}, class 1 rows are {1, 0} and {1, 1}.
        // p = {1, 0.5}, n = {0, 0.5}, so w = {1, 0}; scores are 0, 0, 1, 1 and b = 0.5.
        double[][] features = {{2, 10}, {2, 20}, {4, 10}, {4, 20}};
        int[] labels = {0, 0, 1, 1};
        Sefr sefr = new Sefr();
        sefr.fit(features, labels);

        assertArrayEquals(new double[] {1.0, 0.0}, sefr.getWeights()[0], 1e-12);
        assertEquals(0.5, sefr.decisionFunction(new double[] {4, 15})[0], 1e-12);
        assertEquals(-0.5, sefr.decisionFunction(new double[] {2, 15})[0], 1e-12);
    }

    @Test
    void weightsStayWithinMinusOneAndOne() {
        double[][] features = {{1, 9, 3}, {2, 8, 3}, {7, 1, 5}, {8, 2, 4}, {3, 5, 9}};
        int[] labels = {0, 0, 1, 1, 0};
        Sefr sefr = new Sefr();
        sefr.fit(features, labels);
        for (double w : sefr.getWeights()[0]) {
            assertTrue(w >= -1.0 && w <= 1.0);
        }
    }

    @Test
    void separatesTwoClusters() {
        double[][] features = {{1, 2}, {2, 1}, {2, 3}, {8, 9}, {9, 8}, {7, 9}};
        int[] labels = {3, 3, 3, 7, 7, 7};
        Sefr sefr = new Sefr();
        sefr.fit(features, labels);

        assertArrayEquals(labels, sefr.predict(features));
        assertEquals(3, sefr.predict(new double[] {1.5, 1.5}));
        assertEquals(7, sefr.predict(new double[] {8.5, 8.5}));
    }

    @Test
    void handlesThreeClassesOneVsRest() {
        double[][] features = {{0, 0}, {1, 0}, {0, 1}, {10, 0}, {11, 1}, {10, 1}, {0, 10}, {1, 11}, {1, 10}};
        int[] labels = {0, 0, 0, 1, 1, 1, 2, 2, 2};
        Sefr sefr = new Sefr();
        sefr.fit(features, labels);

        assertEquals(3, sefr.getWeights().length);
        assertEquals(0, sefr.predict(new double[] {0.5, 0.5}));
        assertEquals(1, sefr.predict(new double[] {10.5, 0.5}));
        assertEquals(2, sefr.predict(new double[] {0.5, 10.5}));
    }

    @Test
    void constantFeatureGetsZeroWeight() {
        double[][] features = {{5, 0}, {5, 1}, {5, 9}, {5, 10}};
        int[] labels = {0, 0, 1, 1};
        Sefr sefr = new Sefr();
        sefr.fit(features, labels);

        assertEquals(0.0, sefr.getWeights()[0][0], 1e-12);
        assertEquals(1, sefr.predict(new double[] {5, 9.5}));
    }

    @Test
    void rejectsInvalidInput() {
        Sefr sefr = new Sefr();
        assertThrows(IllegalStateException.class, () -> sefr.predict(new double[] {1, 2}));
        assertThrows(IllegalStateException.class, sefr::getWeights);
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(null, new int[] {0, 1}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1}, {2}}, null));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[0][0], new int[0]));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{}, {}}, new int[] {0, 1}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1}, null}, new int[] {0, 1}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1}, {2}}, new int[] {0}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1}, {2}}, new int[] {0, 0}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1, 2}, {3}}, new int[] {0, 1}));
        assertThrows(IllegalArgumentException.class, () -> sefr.fit(new double[][] {{1}, {Double.NaN}}, new int[] {0, 1}));

        sefr.fit(new double[][] {{1, 2}, {3, 4}}, new int[] {0, 1});
        assertThrows(IllegalArgumentException.class, () -> sefr.predict(new double[] {1}));
    }
}
