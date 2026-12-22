
class Solution {
    public int findDuplicate(int[] a) {

        // Initialize slow and fast pointers at index 0
        int slow = 0;
        int fast = 0;

        // Step 1: Find the meeting point
        while (true) {

            // Slow moves one step
            slow = a[slow];

            // Fast moves two steps
            fast = a[fast];
            fast = a[fast];

            // If both pointers meet, cycle is detected
            if (slow == fast) {

                // Step 2: Reset slow to starting index
                slow = 0;

                // Step 3: Find the starting point of cycle
                while (slow != fast) {

                    // Move both pointers one step
                    slow = a[slow];
                    fast = a[fast];
                }

                // Step 4: Return duplicate number
                return slow;
            }
        }
    }
}
