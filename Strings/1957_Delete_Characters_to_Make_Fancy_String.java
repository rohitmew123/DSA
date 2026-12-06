
/*
 * LeetCode 1957 - Delete Characters to Make Fancy String
 *
 * Approach: StringBuilder + Counting
 *
 * 1. Traverse the input string.
 * 2. Count consecutive occurrences of each character.
 * 3. Reset count to 1 when a different character appears.
 * 4. Append the character only if count <= 2.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String makeFancyString(String s) {
        StringBuilder sb = new StringBuilder();

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (i > 0 && ch == s.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            if (count <= 2) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
