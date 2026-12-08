
/*
 * LeetCode 2256 - Minimum Average Difference
 *
 * Approach: Prefix Sum
 *
 * 1. Calculate the total sum of the array.
 * 2. Maintain the left sum while traversing the array.
 * 3. Calculate right sum using total sum - left sum.
 * 4. Calculate left and right averages.
 * 5. Find the minimum average difference and its index.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        long LS = 0;
        long result = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {

            LS += nums[i];
            long RS = sum - LS;

            int n1 = i + 1;
            int n2 = n - n1;

            long left_avg = LS / n1;
            long right_avg = (n2 == 0) ? 0 : RS / n2;

            long diff = Math.abs(left_avg - right_avg);

            if (result > diff) {
                result = diff;
                idx = i;
            }
        }

        return idx;
    }
}
