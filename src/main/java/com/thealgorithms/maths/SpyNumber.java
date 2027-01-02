package com.thealgorithms.maths;

/**
 * Class to check if a number is a Spy number.
 * A Spy number is a number where the sum of its digits equals the product of its digits.
 * For example, 1124: sum = 1 + 1 + 2 + 4 = 8, product = 1 * 1 * 2 * 4 = 8.
 *
 * @see <a href="https://oeis.org/A034710">OEIS A034710</a>
 */
public final class SpyNumber {

    private SpyNumber() {
    }

    /**
     * Checks whether a given number is a Spy number.
     *
     * @param number the number to check
     * @return true if the number is a Spy number, false otherwise
     */
    public static boolean isSpy(int number) {
        if (number < 0) {
            return false;
        }
        int sum = 0;
        int product = 1;
        int temp = number;

        do {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        } while (temp > 0);

        return sum == product;
    }
}
