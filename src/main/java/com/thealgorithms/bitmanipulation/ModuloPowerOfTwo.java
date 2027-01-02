package com.thealgorithms.bitmanipulation;

/**
 * This class provides a method to compute the remainder
 * of a number when divided by a power of two (2^n)
 * without using division or modulo operations.
 *
 * @author Hardvan
 */
public final class ModuloPowerOfTwo {
    private ModuloPowerOfTwo() {
    }

    /**
     * Computes the remainder of a given integer when divided by 2^n.
     *
     * @param x the input number
     * @param n the exponent in the range [1, 31]
     * @return the remainder of x divided by 2^n
     * @throws IllegalArgumentException if the exponent is outside the supported range
     */
    public static int moduloPowerOfTwo(int x, int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("The exponent must be positive");
        }
        if (n > 31) {
            throw new IllegalArgumentException("The exponent must not exceed 31");
        }

        return x & (int) ((1L << n) - 1);
    }
}
