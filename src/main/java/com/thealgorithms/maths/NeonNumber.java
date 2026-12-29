package com.thealgorithms.maths;

/**
 * Class to check if a number is a Neon number.
 * A Neon number is a number where the sum of digits of the square of the number is equal to the number itself.
 * For example, 9 is a neon number: 9^2 = 81, and 8 + 1 = 9.
 */
public class NeonNumber {

    /**
     * Checks whether a given number is a Neon number.
     *
     * @param number the number to check
     * @return true if the number is a Neon number, false otherwise
     */
    public boolean isNeon(int number) {
        if (number < 0) {
            return false;
        }
        int square = number * number;
        int sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }
}
