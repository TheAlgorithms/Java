package com.thealgorithms.maths;

/**
 * Class to check if a number is a Fascinating number.
 * When a 3 or more digit number is multiplied by 2 and 3, and the products are concatenated with the original number,
 * if the resulting string contains all digits from 1 to 9 exactly once, it is a Fascinating number.
 * For example: 192 -> 192, 192*2=384, 192*3=576 -> Concatenated: 192384576 (contains 1-9 once).
 */
public class FascinatingNumber {

    /**
     * Checks whether a given number is a Fascinating number.
     *
     * @param number the number to check
     * @return true if the number is fascinating, false otherwise
     */
    public boolean isFascinating(int number) {
        if (number < 100) {
            return false;
        }
        String concatStr = "" + number + (number * 2) + (number * 3);
        if (concatStr.length() != 9) {
            return false;
        }
        for (char c = '1'; c <= '9'; c++) {
            if (concatStr.indexOf(c) == -1 || concatStr.indexOf(c) != concatStr.lastIndexOf(c)) {
                return false;
            }
        }
        return true;
    }
}
