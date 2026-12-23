
class Solution {

    public int maxSubArray(int[] nums) {

        // Store the length of the array
        int n = nums.length;

        // bestending stores the maximum subarray sum
        // ending at the current index
        int bestending = nums[0];

        // ans stores the maximum subarray sum found so far
        int ans = nums[0];

        // Start traversing from index 1
        for (int i = 1; i < n; i++) {

            // Option 1: Extend the previous subarray
            int v1 = bestending + nums[i];

            // Option 2: Start a new subarray from current element
            int v2 = nums[i];

            // Choose the maximum between extending and starting new
            bestending = Math.max(v1, v2);

            // Update the overall maximum subarray sum
            ans = Math.max(ans, bestending);
        }

        // Return the maximum subarray sum
        return ans;
    }
}
