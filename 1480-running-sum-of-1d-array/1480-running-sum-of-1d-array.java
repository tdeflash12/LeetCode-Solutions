class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int[] score = new int[n];

        score[0] = nums[0];

        for (int i = 1; i < n; i++) {
            score[i] = score[i - 1] + nums[i];
        }

        return score;
    }
}