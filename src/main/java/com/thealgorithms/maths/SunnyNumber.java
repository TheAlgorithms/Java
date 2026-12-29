package com.thealgorithms.maths;

/**
 * Class to check if a number is a Sunny number.
 * A number N is a sunny number if the square root of N + 1 is an integer.
 * For example, 8 is a sunny number because 8 + 1 = 9, and sqrt(9) = 3.
 */
public class SunnyNumber {

    /**
     * Checks whether a given number is a Sunny number.
     *
     * @param number the number to check
     * @return true if the number is sunny, false otherwise
     */
    public boolean isSunny(int number) {
        if (number < 0) {
            return false;
        }
        long nextNum = (long) number + 1;
        long sqrt = (long) Math.sqrt(nextNum);
        return sqrt * sqrt == nextNum;
    }
}
