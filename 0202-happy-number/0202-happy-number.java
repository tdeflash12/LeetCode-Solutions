
class Solution {
    public boolean isHappy(int n) {

        // Function to calculate sum of squares
        // Java does not allow defining a method inside another method.

        int slow = n;
        int fast = n;

        while (fast != 1) {

            // Slow moves one step
            slow = fun(slow);

            // Fast moves two steps
            fast = fun(fast);
            fast = fun(fast);

            // If both meet and are not 1, cycle exists
            if (slow == fast && slow != 1) {
                return false;
            }
        }

        return true;
    }

    // Separate function
    public int fun(int n) {

        int sum = 0;

        while (n > 0) {
            int d = n % 10;
            n = n / 10;
            sum = sum + d * d;
        }

        return sum;
    }
}
