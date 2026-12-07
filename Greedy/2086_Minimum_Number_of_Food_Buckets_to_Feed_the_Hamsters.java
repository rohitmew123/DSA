
/*
 * LeetCode 2086 - Minimum Number of Food Buckets to Feed the Hamsters
 *
 * Approach: Greedy
 * Place a bucket on the right whenever possible.
 * Otherwise, use the bucket on the left if available.
 * If neither side is available, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    count++;
                    i += 3;
                }
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    count++;
                    i++;
                }
                else {
                    return -1;
                }
            }
            else {
                i++;
            }
        }

        return count;
    }
}
