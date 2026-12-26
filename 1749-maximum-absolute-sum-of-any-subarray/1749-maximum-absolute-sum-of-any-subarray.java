class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxEnding = 0, minEnding = 0;
        int maxSum = 0, minSum = 0;

        for (int num : nums) {
            // Maximum sum ending at the current index
            maxEnding = Math.max(num, maxEnding + num);

            // Minimum sum ending at the current index
            minEnding = Math.min(num, minEnding + num);

            // Update overall maximum and minimum
            maxSum = Math.max(maxSum, maxEnding);
            minSum = Math.min(minSum, minEnding);
        }

        return Math.max(maxSum, Math.abs(minSum));
    }
}