class Solution {
    public int lastRemaining(int n) {
        int head = 1;
        int step = 1;
        int remaining = n;
        boolean leftToRight = true;

        while (remaining > 1) {

            // Update head
            if (leftToRight || remaining % 2 == 1) {
                head += step;
            }

            // Reduce remaining elements
            remaining /= 2;

            // Double the step
            step *= 2;

            // Change direction
            leftToRight = !leftToRight;
        }

        return head;
    }
}
