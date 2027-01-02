package com.thealgorithms.maths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ADTFractionTest {

    private final ADTFraction fraction1 = new ADTFraction(3, 5);
    private final ADTFraction fraction2 = new ADTFraction(7, 8);

    @Test
    void testConstructorWithDenominatorEqualToZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new ADTFraction(1, 0));
        assertEquals("Denominator cannot be 0", exception.getMessage());
    }

    @Test
    void testConstructorReducesFractionToLowestTerms() {
        ADTFraction fraction = new ADTFraction(6, 8);
        assertEquals(3, fraction.numerator());
        assertEquals(4, fraction.denominator());
        assertEquals("3/4", fraction.toString());
    }

    @Test
    void testConstructorReducesFractionWithLargeCommonDivisor() {
        assertEquals(new ADTFraction(1, 1), new ADTFraction(Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertEquals(new ADTFraction(1, 3), new ADTFraction(715827882, 2147483646));
    }

    @Test
    void testConstructorNormalizesZeroNumerator() {
        ADTFraction fraction = new ADTFraction(0, -5);
        assertEquals(0, fraction.numerator());
        assertEquals(1, fraction.denominator());
        assertEquals("0/1", fraction.toString());
    }

    @Test
    void testConstructorMovesSignToNumerator() {
        ADTFraction fraction = new ADTFraction(1, -2);
        assertEquals(-1, fraction.numerator());
        assertEquals(2, fraction.denominator());
        assertEquals("-1/2", fraction.toString());
    }

    @Test
    void testConstructorNormalizesTwoNegatives() {
        assertEquals(new ADTFraction(1, 2), new ADTFraction(-1, -2));
        assertEquals("1/2", new ADTFraction(-2, -4).toString());
    }

    @Test
    void testEquivalentFractionsAreEqual() {
        assertEquals(new ADTFraction(1, 2), new ADTFraction(2, 4));
        assertEquals(new ADTFraction(1, 2).hashCode(), new ADTFraction(2, 4).hashCode());
        assertEquals(new ADTFraction(-1, 2), new ADTFraction(1, -2));
        assertEquals(new ADTFraction(-1, 2).hashCode(), new ADTFraction(1, -2).hashCode());
        assertNotEquals(new ADTFraction(1, 2), new ADTFraction(1, 3));
    }

    @Test
    void testFractionEquivalenceAndSignNormalizationFromIssue() {
        ADTFraction half = new ADTFraction(1, 2);
        ADTFraction twoQuarters = new ADTFraction(2, 4);
        assertEquals(half, twoQuarters, "Equivalent fractions should be equal");

        ADTFraction neg1 = new ADTFraction(-1, 2);
        ADTFraction neg2 = new ADTFraction(1, -2);
        assertEquals(neg1, neg2, "Fractions with negative signs in numerator or denominator should be equal");
    }

    @Test
    void testConstructorHandlesIntegerMinValueDenominatorWhenReducible() {
        ADTFraction fraction = new ADTFraction(2, Integer.MIN_VALUE);
        assertEquals(-1, fraction.numerator());
        assertEquals(1 << 30, fraction.denominator());
    }

    @Test
    void testConstructorHandlesIntegerMinValueNumeratorWhenReducible() {
        ADTFraction fraction = new ADTFraction(Integer.MIN_VALUE, 2);
        assertEquals(Integer.MIN_VALUE / 2, fraction.numerator());
        assertEquals(1, fraction.denominator());
    }

    @Test
    void testConstructorRejectsCanonicalFormOutsideIntegerRange() {
        assertThrows(ArithmeticException.class, () -> new ADTFraction(1, Integer.MIN_VALUE));
        assertThrows(ArithmeticException.class, () -> new ADTFraction(Integer.MIN_VALUE, -3));
    }

    @Test
    public void testPlus() {
        assertEquals(new ADTFraction(59, 40), fraction1.plus(fraction2));
    }

    @Test
    void testPlusReducesResult() {
        assertEquals(new ADTFraction(1, 1), new ADTFraction(1, 2).plus(new ADTFraction(1, 2)));
        assertEquals(new ADTFraction(1, 1), new ADTFraction(1, 3).plus(new ADTFraction(2, 3)));
        assertEquals(new ADTFraction(5, 12), new ADTFraction(1, 6).plus(new ADTFraction(1, 4)));
        assertEquals(new ADTFraction(-1, 2), new ADTFraction(1, 2).plus(new ADTFraction(-1, 1)));
    }

    @Test
    void testPlusWithZero() {
        assertEquals(fraction1, fraction1.plus(new ADTFraction(0, 7)));
        assertEquals(fraction1, new ADTFraction(0, 7).plus(fraction1));
    }

    @Test
    void testPlusDoesNotOverflowForReducibleDenominators() {
        ADTFraction tenthOfThousandth = new ADTFraction(1, 100000);
        assertEquals(new ADTFraction(1, 50000), tenthOfThousandth.plus(tenthOfThousandth));
    }

    @Test
    void testPlusWithOppositeFractionsGivesZero() {
        assertEquals(new ADTFraction(0, 1), new ADTFraction(Integer.MAX_VALUE, 3).plus(new ADTFraction(-Integer.MAX_VALUE, 3)));
    }

    @Test
    void testPlusThrowsWhenResultDoesNotFitIntoInteger() {
        ADTFraction largest = new ADTFraction(Integer.MAX_VALUE, 1);
        assertThrows(ArithmeticException.class, () -> largest.plus(largest));
    }

    @Test
    public void testTimes() {
        assertEquals(new ADTFraction(12, 5), fraction1.times(4));
        assertEquals(new ADTFraction(21, 40), fraction1.times(fraction2));
    }

    @Test
    void testTimesReducesResult() {
        assertEquals(new ADTFraction(1, 2), new ADTFraction(2, 3).times(new ADTFraction(3, 4)));
        assertEquals(new ADTFraction(1, 2), new ADTFraction(-2, 3).times(new ADTFraction(-3, 4)));
        assertEquals(new ADTFraction(-1, 2), new ADTFraction(-2, 3).times(new ADTFraction(3, 4)));
        assertEquals(new ADTFraction(-6, 5), new ADTFraction(-3, 5).times(2));
    }

    @Test
    void testTimesByZero() {
        assertEquals(new ADTFraction(0, 1), fraction1.times(0));
        assertEquals(new ADTFraction(0, 1), new ADTFraction(0, 7).times(fraction1));
        assertEquals(new ADTFraction(0, 1), fraction1.times(new ADTFraction(0, 7)));
    }

    @Test
    void testTimesDoesNotOverflowWhenFactorsCancel() {
        assertEquals(new ADTFraction(1, 1), new ADTFraction(Integer.MAX_VALUE, 3).times(new ADTFraction(3, Integer.MAX_VALUE)));
        assertEquals(new ADTFraction(1, 1), new ADTFraction(46368, 75025).times(new ADTFraction(75025, 46368)));
    }

    @Test
    void testTimesThrowsWhenResultDoesNotFitIntoInteger() {
        assertThrows(ArithmeticException.class, () -> new ADTFraction(Integer.MAX_VALUE, 1).times(2));
    }

    @Test
    void testRepeatedAdditionStaysExact() {
        ADTFraction sum = new ADTFraction(0, 1);
        for (int i = 0; i < 1000; i++) {
            sum = sum.plus(new ADTFraction(1, 1000));
        }
        assertEquals(new ADTFraction(1, 1), sum);
    }

    @Test
    public void testReciprocal() {
        assertEquals(new ADTFraction(5, 3), fraction1.reciprocal());
    }

    @Test
    void testReciprocalOfNegativeFraction() {
        assertEquals(new ADTFraction(-5, 3), new ADTFraction(3, -5).reciprocal());
    }

    @Test
    void testReciprocalOfZeroThrows() {
        ADTFraction zero = new ADTFraction(0, 1);
        Exception exception = assertThrows(IllegalArgumentException.class, zero::reciprocal);
        assertEquals("Denominator cannot be 0", exception.getMessage());
    }

    @Test
    public void testValue() {
        assertEquals(0.6F, fraction1.value());
    }

    @Test
    void testValueOfNegativeFraction() {
        assertEquals(-0.5F, new ADTFraction(1, -2).value());
    }

    @Test
    public void testEqualsAndHashCode() {
        ADTFraction fraction3 = new ADTFraction(3, 5);
        assertTrue(fraction1.equals(fraction3) && fraction3.equals(fraction1));
        assertEquals(fraction1.hashCode(), fraction3.hashCode());
    }

    @Test
    public void testToString() {
        assertEquals("3/5", fraction1.toString());
    }
}
