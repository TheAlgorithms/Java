package com.thealgorithms.maths;

/**
 * Class to check if a number is a Triangular number.
 * A triangular number counts objects arranged in an equilateral triangle.
 * The nth triangular number is the sum of the first n natural numbers: n(n+1)/2.
 *
 * @see <a href="https://mathworld.wolfram.com/TriangularNumber.html">Triangular number</a>
 */
public final class TriangularNumber {

    private TriangularNumber() {
    }

    /**
     * Checks whether a given number is a Triangular number.
     *
     * @param number the number to check
     * @return true if the number is triangular, false otherwise
     */
    public static boolean isTriangular(int number) {
        if (number < 0) {
            return false;
        }
        // If number = n(n + 1)/2, then 8 * number + 1 = (2n + 1)^2.
        long discriminant = 8L * number + 1;
        long root = (long) Math.sqrt(discriminant);
        return root * root == discriminant;
    }
}
