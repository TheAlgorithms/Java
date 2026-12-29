package com.thealgorithms.maths;

/**
 * Class to check if a number is a Trimorphic number.
 * A Trimorphic number is a number whose cube ends in the same number itself.
 * For example, 4 -> 4^3 = 64 (ends in 4).
 * 24 -> 24^3 = 13824 (ends in 24).
 */
public class TrimorphicNumber {

    /**
     * Checks whether a given number is a Trimorphic number.
     *
     * @param number the number to check
     * @return true if the number is trimorphic, false otherwise
     */
    public boolean isTrimorphic(int number) {
        if (number < 0) {
            return false;
        }
        long cube = (long) number * number * number;
        String numStr = String.valueOf(number);
        String cubeStr = String.valueOf(cube);
        return cubeStr.endsWith(numStr);
    }
}
