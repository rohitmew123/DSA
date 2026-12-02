
/*
 * LeetCode 1351: Count Negative Numbers in a Sorted Matrix
 *
 * Approach: Two Pointers (Staircase Technique)
 *
 * 1. Start from the top-right corner.
 * 2. If the current element is negative:
 *    - All elements below it in the same column are negative.
 *    - Add (n - i) to count.
 *    - Move left (j--).
 * 3. Otherwise, move down (i++).
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(1)
 */

class Solution {
    public int countNegatives(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        int count = 0;
        int i = 0;
        int j = m - 1;

        while (i < n && j >= 0) {

            if (grid[i][j] < 0) {
                count += n - i;
                j--;
            } else {
                i++;
            }
        }

        return count;
    }
}
