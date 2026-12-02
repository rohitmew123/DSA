
/*
 * LeetCode 54: Spiral Matrix
 *
 * Approach: Boundary Traversal
 *
 * 1. Traverse left to right using startRow.
 * 2. Traverse top to bottom using endCol.
 * 3. Traverse right to left using endRow.
 * 4. Traverse bottom to top using startCol.
 *
 * Update boundaries after each traversal.
 * Use conditions to avoid duplicate elements.
 *
 * Time Complexity: O(n * m)
 * Space Complexity: O(1) auxiliary space
 * (Excluding the output list)
 */

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        int startRow = 0;
        int startCol = 0;
        int endRow = n - 1;
        int endCol = m - 1;

        List<Integer> ans = new ArrayList<>();

        while (startRow <= endRow && startCol <= endCol) {

            // Left to Right
            for (int j = startCol; j <= endCol; j++) {
                ans.add(matrix[startRow][j]);
            }
            startRow++;

            // Top to Bottom
            for (int i = startRow; i <= endRow; i++) {
                ans.add(matrix[i][endCol]);
            }
            endCol--;

            // Right to Left
            if (startRow <= endRow) {
                for (int j = endCol; j >= startCol; j--) {
                    ans.add(matrix[endRow][j]);
                }
                endRow--;
            }

            // Bottom to Top
            if (startCol <= endCol) {
                for (int i = endRow; i >= startRow; i--) {
                    ans.add(matrix[i][startCol]);
                }
                startCol++;
            }
        }

        return ans;
    }
}
