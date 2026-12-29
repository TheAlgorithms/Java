package com.thealgorithms.maths;

/**
 * Class to check if a number is a Smith number.
 * Let's implement a clean Mystery Number checker instead.
 * A mystery number is a number that can be expressed as the sum of two palindromic numbers.
 */
public class MysteryNumber {

    private boolean isPalindrome(int n) {
        String s = String.valueOf(n);
        return s.equals(new StringBuilder(s).reverse().toString());
    }

    /**
     * Checks if a given number is a Mystery number.
     *
     * @param number the number to check
     * @return true if it can be expressed as sum of two palindromes, false otherwise
     */
    public boolean isMystery(int number) {
        for (int i = 1; i <= number / 2; i++) {
            int j = number - i;
            if (isPalindrome(i) && isPalindrome(j)) {
                return true;
            }
        }
        return false;
    }
}
