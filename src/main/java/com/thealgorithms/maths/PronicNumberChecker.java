package com.thealgorithms.maths;

/**
 * Class to check if a number is a Pronic number (Heteromecic number).
 * A pronic number is a number which is the product of two consecutive integers, i.e., n(n + 1).
 */
public class PronicNumberChecker {

    /**
     * Checks whether a given number is a Pronic number.
     *
     * @param number the number to check
     * @return true if the number is pronic, false otherwise
     */
    public boolean isPronic(int number) {
        if (number < 0) {
            return false;
        }
        for (int i = 0; i * (i + 1) <= number; i++) {
            if (i * (i + 1) == number) {
                return true;
            }
        }
        return false;
    }
}
