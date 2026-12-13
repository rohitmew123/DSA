
/*
 * LeetCode 1844 - Replace All Digits with Characters
 *
 * Approach: StringBuilder + Character Arithmetic
 *
 * 1. Traverse the string.
 * 2. If the index is even, append the original character.
 * 3. If the index is odd, add the digit to the previous character.
 * 4. Append the resulting character to StringBuilder.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                sb.append(s.charAt(i));
            } else {
                char prev = s.charAt(i - 1);
                int digit = s.charAt(i) - '0';

                char newchar = (char)(prev + digit);

                sb.append(newchar);
            }
        }

        return sb.toString();
    }
}
