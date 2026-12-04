
/*
LeetCode 3884 - First Matching Index

Approach:
Two Pointers

Compare characters from both ends of the string.
If both characters match, return the left index.
Otherwise, move both pointers towards the center.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        int left = 0;
        int right = n - 1;

        while (left <= right) {

            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}
