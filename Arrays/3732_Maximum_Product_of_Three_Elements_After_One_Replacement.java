
/*
 * LeetCode 3732 - Maximum Product of Three Elements After One Replacement
 *
 * Approach: Greedy
 *
 * 1. Find the two largest absolute values in the array.
 * 2. Replace one element with the maximum allowed value (100000).
 * 3. Multiply the two largest absolute values by 100000.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val > first) {
                second = first;
                first = val;
            } else if (val > second) {
                second = val;
            }
        }

        return first * second * 100000L;
    }
}
