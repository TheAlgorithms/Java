package com.thealgorithms.maths;

/**
 * Class to check if a number is a Spy number.
 * A Spy number is a number where the sum of its digits equals the product of its digits.
 * For example, 1124: sum = 1 + 1 + 2 + 4 = 8, product = 1 * 1 * 2 * 4 = 8.
 */
public class SpyNumber {

    /**
     * Checks whether a given number is a Spy number.
     *
     * @param number the number to check
     * @return true if the number is a Spy number, false otherwise
     */
    public boolean isSpy(int number) {
        if (number < 0) {
            return false;
        }
        int sum = 0;
        int product = 1;
        int temp = number;

        if (temp == 0) {
            return true; // 0: sum = 0, product = 1? Wait, for 0 product is usually treated specially or 0*0=0. Let's handle 0: 0 -> sum = 0, product = 0.
        }

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }

        return sum == product;
    }
}
