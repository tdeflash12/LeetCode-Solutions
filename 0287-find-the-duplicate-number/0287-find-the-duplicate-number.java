
class Solution {
    public int findDuplicate(int[] nums) {

        // Step 1: Initialize slow and fast pointers
        int slow = nums[0];
        int fast = nums[0];

        // Step 2: Detect the cycle
        do {
            slow = nums[slow];          // Move 1 step
            fast = nums[nums[fast]];    // Move 2 steps
        } while (slow != fast);

        // Step 3: Find the starting point of cycle
        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        // Duplicate number is the cycle entrance
        return slow;
    }
}
