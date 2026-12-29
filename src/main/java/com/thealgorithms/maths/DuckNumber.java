package com.thealgorithms.maths;

/**
 * Class to check if a number is a Duck number.
 * A Duck number is a positive number which has zeros present in it, but should not begin with zero.
 */
public class DuckNumber {

    /**
     * Checks whether a given number is a Duck number.
     *
     * @param number the number to check
     * @return true if the number is a duck number, false otherwise
     */
    public boolean isDuck(int number) {
        if (number <= 0) {
            return false;
        }
        String str = String.valueOf(number);
        return str.contains("0") && !str.startsWith("0");
    }
}
