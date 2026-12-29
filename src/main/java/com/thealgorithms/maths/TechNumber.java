package com.thealgorithms.maths;

/**
 * Class to check if a number is a Tech number.
 * A Tech number is a number with an even number of digits such that when the number is split into two equal halves,
 * the square of the sum of these two halves is equal to the original number.
 * For example, 2025: 20 + 25 = 45, and 45^2 = 2025.
 */
public class TechNumber {

    /**
     * Checks whether a given number is a Tech number.
     *
     * @param number the number to check
     * @return true if the number is a tech number, false otherwise
     */
    public boolean isTech(int number) {
        if (number < 0) {
            return false;
        }
        String s = String.valueOf(number);
        int len = s.length();
        if (len % 2 != 0) {
            return false;
        }
        int half = len / 2;
        int firstHalf = Integer.parseInt(s.substring(0, half));
        int secondHalf = Integer.parseInt(s.substring(half));
        int sum = firstHalf + secondHalf;
        return sum * sum == number;
    }
}
