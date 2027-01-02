package com.thealgorithms.bitmanipulation;

/**
 * Utility class to count total set bits from 1 to N
 * A set bit is a bit in binary representation that is 1
 *
 * @author navadeep
 */
public final class CountSetBits {

    private CountSetBits() {
        // Utility class, prevent instantiation
    }

    /**
     * Counts total number of set bits in all numbers from 1 to n
     * Time Complexity: O(log n)
     *
     * @param n the upper limit (inclusive)
     * @return total count of set bits from 1 to n
     * @throws IllegalArgumentException if n is negative
     * @throws ArithmeticException if the result exceeds the int range
     */
    public static int countSetBits(int n) {
        return Math.toIntExact(countSetBitsLong(n));
    }

    /**
     * Counts set bits from 1 to n in O(log n) time for the full nonnegative int range.
     *
     * @param n the upper limit (inclusive)
     * @return total count of set bits from 1 to n
     * @throws IllegalArgumentException if n is negative
     */
    public static long countSetBitsLong(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative");
        }

        long count = 0;
        int remaining = n;
        while (remaining > 0) {
            int highestPower = Integer.highestOneBit(remaining);
            int lowerBitPositions = Integer.numberOfTrailingZeros(highestPower);
            // Below highestPower, each lower bit is set in half of the numbers.
            count += lowerBitPositions * (highestPower / 2L);
            // At and above highestPower, count the leading bit and repeat for the suffixes.
            count += remaining - highestPower + 1L;
            remaining -= highestPower;
        }
        return count;
    }

    /**
     * Alternative naive approach - counts set bits by iterating through all numbers
     * Time Complexity: O(n log n)
     *
     * @param n the upper limit (inclusive)
     * @return total count of set bits from 1 to n
     * @throws IllegalArgumentException if n is negative
     * @throws ArithmeticException if the result exceeds the int range
     */
    public static int countSetBitsNaive(int n) {
        // Check the result range before starting the linear scan.
        countSetBits(n);

        int count = 0;
        for (int i = n; i > 0; i--) {
            count += Integer.bitCount(i);
        }
        return count;
    }
}
