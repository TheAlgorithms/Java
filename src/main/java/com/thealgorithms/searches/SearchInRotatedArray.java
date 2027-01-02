package com.thealgorithms.searches;

/**
 * Searches for a target in a rotated sorted array
 * containing distinct elements using modified binary search.
 *
 * Time Complexity: O(log N)
 * Space Complexity: O(1)
 *
 * @see <a href="https://leetcode.com/problems/search-in-rotated-sorted-array/">
 * Search in Rotated Sorted Array</a>
 */
public final class SearchInRotatedArray {

    private SearchInRotatedArray() {
    }

    /**
     * Searches for the target in a rotated sorted array.
     *
     * @param nums the rotated sorted array
     * @param target the element to search for
     * @return the index of the target, or -1 if not found
     */
    public static int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        int n = nums.length;
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}
