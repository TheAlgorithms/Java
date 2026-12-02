package com.thealgorithms.maths;

import java.math.BigInteger;
import java.util.Objects;

/**
 * Provides overflow-safe methods to compute the Least Common Multiple (LCM)
 * of integers in {@code O(log(min(a, b)))} time via the Euclidean GCD
 * algorithm.
 *
 * <p>Unlike {@code Math.abs(a * b) / gcd(a, b)}, these methods divide before
 * multiplying and throw {@link ArithmeticException} if the exact result
 * overflows {@code int} or {@code long}.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Least_common_multiple">Least common multiple</a>
 */
public final class LeastCommonMultiple {

    private LeastCommonMultiple() {
    }

    /**
     * Finds the non-negative least common multiple of two {@code int} values.
     *
     * <p>Returns {@code 0} if either {@code num1} or {@code num2} is {@code 0}.
     *
     * @param num1 the first number
     * @param num2 the second number
     * @return the least common multiple of {@code num1} and {@code num2}
     * @throws ArithmeticException if the exact result overflows {@code int}
     */
    public static int lcm(int num1, int num2) {
        if (num1 == 0 || num2 == 0) {
            return 0;
        }
        long absA = Math.abs((long) num1);
        long absB = Math.abs((long) num2);
        long gcd = gcdLong(absA, absB);
        // absA and absB are at most 2^31, so (absA / gcd) * absB <= 2^62 < Long.MAX_VALUE.
        long result = (absA / gcd) * absB;
        return Math.toIntExact(result);
    }

    /**
     * Finds the non-negative least common multiple of one or more {@code int} values.
     *
     * <p>Returns {@code 0} if any element in {@code numbers} is {@code 0}.
     *
     * @param numbers non-empty array of integers
     * @return the least common multiple of all elements
     * @throws NullPointerException     if {@code numbers} is {@code null}
     * @throws IllegalArgumentException if {@code numbers} is empty
     * @throws ArithmeticException      if the exact result overflows {@code int}
     */
    public static int lcm(int... numbers) {
        Objects.requireNonNull(numbers, "Input array must not be null.");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required.");
        }
        for (int number : numbers) {
            if (number == 0) {
                return 0;
            }
        }
        int result = Math.toIntExact(Math.abs((long) numbers[0]));
        for (int i = 1; i < numbers.length; i++) {
            result = lcm(result, numbers[i]);
        }
        return result;
    }

    /**
     * Finds the non-negative least common multiple of two {@code long} values.
     *
     * <p>Returns {@code 0L} if either {@code num1} or {@code num2} is {@code 0L}.
     *
     * @param num1 the first number
     * @param num2 the second number
     * @return the least common multiple of {@code num1} and {@code num2}
     * @throws ArithmeticException if the exact result overflows {@code long}
     */
    public static long lcm(long num1, long num2) {
        if (num1 == 0L || num2 == 0L) {
            return 0L;
        }
        if (num1 == Long.MIN_VALUE || num2 == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        long absA = Math.abs(num1);
        long absB = Math.abs(num2);
        long gcd = gcdLong(absA, absB);
        return Math.multiplyExact(absA / gcd, absB);
    }

    /**
     * Finds the non-negative least common multiple of one or more {@code long} values.
     *
     * <p>Returns {@code 0L} if any element in {@code numbers} is {@code 0L}.
     *
     * @param numbers non-empty array of {@code long} values
     * @return the least common multiple of all elements
     * @throws NullPointerException     if {@code numbers} is {@code null}
     * @throws IllegalArgumentException if {@code numbers} is empty
     * @throws ArithmeticException      if the exact result overflows {@code long}
     */
    public static long lcm(long... numbers) {
        Objects.requireNonNull(numbers, "Input array must not be null.");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required.");
        }
        for (long number : numbers) {
            if (number == 0L) {
                return 0L;
            }
        }
        if (numbers[0] == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        long result = Math.abs(numbers[0]);
        for (int i = 1; i < numbers.length; i++) {
            result = lcm(result, numbers[i]);
        }
        return result;
    }

    /**
     * Finds the non-negative least common multiple of two {@link BigInteger} values.
     *
     * @param num1 the first number
     * @param num2 the second number
     * @return the least common multiple of {@code num1} and {@code num2}
     * @throws NullPointerException if either argument is {@code null}
     */
    public static BigInteger lcm(BigInteger num1, BigInteger num2) {
        Objects.requireNonNull(num1, "First number must not be null.");
        Objects.requireNonNull(num2, "Second number must not be null.");
        if (num1.signum() == 0 || num2.signum() == 0) {
            return BigInteger.ZERO;
        }
        BigInteger absA = num1.abs();
        BigInteger absB = num2.abs();
        return absA.divide(absA.gcd(absB)).multiply(absB);
    }

    /**
     * Finds the non-negative least common multiple of one or more {@link BigInteger} values.
     *
     * @param numbers non-empty array of non-null {@link BigInteger} values
     * @return the least common multiple of all elements
     * @throws NullPointerException     if {@code numbers} or any element is {@code null}
     * @throws IllegalArgumentException if {@code numbers} is empty
     */
    public static BigInteger lcm(BigInteger... numbers) {
        Objects.requireNonNull(numbers, "Input array must not be null.");
        if (numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required.");
        }
        boolean hasZero = false;
        for (BigInteger number : numbers) {
            Objects.requireNonNull(number, "Elements must not be null.");
            if (number.signum() == 0) {
                hasZero = true;
            }
        }
        if (hasZero) {
            return BigInteger.ZERO;
        }
        BigInteger result = numbers[0].abs();
        for (int i = 1; i < numbers.length; i++) {
            result = lcm(result, numbers[i]);
        }
        return result;
    }

    private static long gcdLong(long a, long b) {
        long curA = a;
        long curB = b;
        while (curB != 0L) {
            long remainder = curA % curB;
            curA = curB;
            curB = remainder;
        }
        return curA;
    }
}
