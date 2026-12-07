
/*
 * LeetCode 1700 - Number of Students Unable to Eat Lunch
 *
 * Approach: Queue Simulation
 * Add all students to a queue.
 * If the front student's preference matches the sandwich,
 * remove the student and move to the next sandwich.
 * Otherwise, move the student to the back of the queue.
 * Track consecutive rotations to detect when nobody wants
 * the current sandwich.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n)
 */

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();

        for (int student : students) {
            q.offer(student);
        }

        int i = 0;
        int rotations = 0;

        while (!q.isEmpty() && i < sandwiches.length) {
            if (q.peek() == sandwiches[i]) {
                q.poll();
                i++;
                rotations = 0;
            }
            else {
                q.offer(q.poll());
                rotations++;

                if (rotations == q.size()) {
                    return q.size();
                }
            }
        }

        return q.size();
    }
}
