package com.thealgorithms.maths;

public record ADTFraction(int numerator, int denominator) {
    /**
     * Initializes a newly created {@code ADTFraction} object so that it represents
     * a fraction with the {@code numerator} and {@code denominator} provided as arguments.
     *
     * <p>The fraction is stored in its canonical form so that mathematically equal fractions are
     * also equal objects: both parts are divided by their greatest common divisor and the sign is
     * kept in the numerator, which makes the denominator positive. For example, {@code 2/-4} is
     * stored as {@code -1/2}.
     *
     * @param numerator   The fraction numerator
     * @param denominator The fraction denominator
     * @throws IllegalArgumentException if {@code denominator} is 0
     * @throws ArithmeticException      if the canonical form of the fraction does not fit into an
     *                                  {@code int}, which happens for {@code Integer.MIN_VALUE}
     *                                  denominators that cannot be reduced
     */
    public ADTFraction {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be 0");
        }
        CanonicalForm form = canonicalForm(numerator, denominator);
        numerator = (int) form.numerator();
        denominator = (int) form.denominator();
    }

    /**
     * Add two fractions.
     *
     * <p>The denominators are replaced by their least common multiple before the numerators are
     * added, so the intermediate values stay small and a sum that has a small canonical form is not
     * lost to {@code int} overflow on the way.
     *
     * @param fraction the {@code ADTFraction} to add
     * @return A new {@code ADTFraction} containing the result of the operation
     * @throws ArithmeticException if the canonical form of the sum does not fit into an {@code int}
     */
    public ADTFraction plus(ADTFraction fraction) {
        long thisDenominator = denominator;
        long otherDenominator = fraction.denominator;
        long divisor = gcd(thisDenominator, otherDenominator);
        long thisMultiplier = otherDenominator / divisor;
        long otherMultiplier = thisDenominator / divisor;
        long sumNumerator = this.numerator * thisMultiplier + fraction.numerator * otherMultiplier;
        long commonDenominator = thisDenominator * thisMultiplier;
        return of(sumNumerator, commonDenominator);
    }

    /**
     * Multiply fraction by a number.
     *
     * @param number the number to multiply
     * @return A new {@code ADTFraction} containing the result of the operation
     */
    public ADTFraction times(int number) {
        return times(new ADTFraction(number, 1));
    }

    /**
     * Multiply two fractions.
     *
     * <p>Each numerator is cancelled against the opposite denominator before the multiplication, so
     * the factors that would only be reduced away again never reach the product.
     *
     * @param fraction the {@code ADTFraction} to multiply
     * @return A new {@code ADTFraction} containing the result of the operation
     * @throws ArithmeticException if the canonical form of the product does not fit into an
     *                             {@code int}
     */
    public ADTFraction times(ADTFraction fraction) {
        long thisNumerator = numerator;
        long otherNumerator = fraction.numerator;
        long thisDenominator = denominator;
        long otherDenominator = fraction.denominator;
        long numeratorDivisor = gcd(Math.abs(thisNumerator), otherDenominator);
        long denominatorDivisor = gcd(Math.abs(otherNumerator), thisDenominator);
        long productNumerator = thisNumerator / numeratorDivisor * (otherNumerator / denominatorDivisor);
        long productDenominator = thisDenominator / denominatorDivisor * (otherDenominator / numeratorDivisor);
        return of(productNumerator, productDenominator);
    }

    /**
     * Generates the reciprocal of the fraction.
     *
     * @return A new {@code ADTFraction} with the {@code numerator} and {@code denominator} switched
     * @throws IllegalArgumentException if this fraction is 0
     * @throws ArithmeticException      if the canonical form of the reciprocal does not fit into an
     *                                  {@code int}
     */
    public ADTFraction reciprocal() {
        return of(denominator, numerator);
    }

    /**
     * Calculates the result of the fraction.
     *
     * @return The numerical result of the division between {@code numerator} and {@code
     *     denominator}
     */
    public float value() {
        return (float) this.numerator / this.denominator;
    }

    /**
     * Returns a string representation of this {@code ADTFraction} in the format
     * {@code numerator}/{@code denominator}.
     *
     * @return A string representation of this {@code ADTFraction}
     */
    @Override
    public String toString() {
        return String.format("%d/%d", this.numerator, this.denominator);
    }

    /**
     * Reduces a fraction to its canonical form and checks that it still fits into an {@code int}.
     *
     * <p>The parts are handled as {@code long} values because neither the absolute value nor the
     * sign change of {@link Integer#MIN_VALUE} is representable as an {@code int}.
     *
     * @param numerator   the numerator to reduce
     * @param denominator the denominator to reduce, which must not be 0
     * @return the reduced fraction with a positive denominator
     * @throws ArithmeticException if the reduced parts do not fit into an {@code int}
     */
    private static CanonicalForm canonicalForm(long numerator, long denominator) {
        long divisor = gcd(Math.abs(numerator), Math.abs(denominator));
        long reducedNumerator = numerator / divisor;
        long reducedDenominator = denominator / divisor;
        if (reducedDenominator < 0) {
            reducedNumerator = -reducedNumerator;
            reducedDenominator = -reducedDenominator;
        }
        if (reducedNumerator < Integer.MIN_VALUE || reducedNumerator > Integer.MAX_VALUE || reducedDenominator > Integer.MAX_VALUE) {
            throw new ArithmeticException(String.format("The fraction %d/%d does not fit into an int", reducedNumerator, reducedDenominator));
        }
        return new CanonicalForm(reducedNumerator, reducedDenominator);
    }

    /**
     * Creates a fraction from parts that may exceed the {@code int} range.
     *
     * @param numerator   the numerator of the new fraction
     * @param denominator the denominator of the new fraction, which must not be 0
     * @return the fraction in its canonical form
     * @throws ArithmeticException if the canonical form does not fit into an {@code int}
     */
    private static ADTFraction of(long numerator, long denominator) {
        CanonicalForm form = canonicalForm(numerator, denominator);
        return new ADTFraction((int) form.numerator(), (int) form.denominator());
    }

    /**
     * Calculates the greatest common divisor of two non negative numbers.
     *
     * @param first  a non negative number
     * @param second a non negative number
     * @return the greatest common divisor of both arguments, or 0 only if both are 0
     */
    private static long gcd(long first, long second) {
        long left = first;
        long right = second;
        while (right != 0) {
            long remainder = left % right;
            left = right;
            right = remainder;
        }
        return left;
    }

    /**
     * A reduced fraction with a positive denominator whose parts may still be wider than an
     * {@code int}.
     *
     * @param numerator   the reduced numerator
     * @param denominator the reduced denominator, which is positive
     */
    private record CanonicalForm(long numerator, long denominator) {
    }
}
