
/*
 * LeetCode 3561 - Resulting String After Adjacent Removals
 *
 * Approach: Stack
 *
 * 1. Traverse the input string.
 * 2. Compare the current character with the stack's top.
 * 3. If their absolute difference is 1 or 25,
 *    remove the top character.
 * 4. Otherwise, push the current character.
 * 5. Convert the remaining stack into a String.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public String resultingString(String s) {
        Stack<Character> ss = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            if (!ss.isEmpty()) {

                int diff = Math.abs(ss.peek() - s.charAt(i));

                if (diff == 1 || diff == 25) {
                    ss.pop();
                    continue;
                }
            }

            ss.push(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : ss) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
