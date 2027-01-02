package com.thealgorithms.maths;

import java.math.BigInteger;

/**
 * Class to check if a number is a Trimorphic number.
 * A Trimorphic number is a number whose cube ends in the same number itself.
 * For example, 4 -> 4^3 = 64 (ends in 4).
 * 24 -> 24^3 = 13824 (ends in 24).
 *
 * @see <a href="https://mathworld.wolfram.com/TrimorphicNumber.html">Trimorphic number</a>
 */
public final class TrimorphicNumber {

    private TrimorphicNumber() {
    }

    /**
     * Checks whether a given number is a Trimorphic number.
     *
     * @param number the number to check
     * @return true if the number is trimorphic, false otherwise
     */
    public static boolean isTrimorphic(int number) {
        if (number < 0) {
            return false;
        }
        BigInteger cube = BigInteger.valueOf(number).pow(3);
        return cube.toString().endsWith(Integer.toString(number));
    }
}
