package com.thealgorithms.maths;

/**
 * Class to check if a number is a Triangular number.
 * A triangular number counts objects arranged in an equilateral triangle.
 * The nth triangular number is the sum of the first n natural numbers: n(n+1)/2.
 */
public class TriangularNumber {

    /**
     * Checks whether a given number is a Triangular number.
     *
     * @param number the number to check
     * @return true if the number is triangular, false otherwise
     */
    public boolean isTriangular(int number) {
        if (number < 0) {
            return false;
        }
        int sum = 0;
        for (int n = 1; sum < number; n++) {
            sum += n;
            if (sum == number) {
                return true;
            }
        }
        return number == 0;
    }
}
