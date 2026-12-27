class NumArray {

    int[] score;

    public NumArray(int[] nums) {
        int n = nums.length;

        score = new int[n];

        score[0] = nums[0];

        for (int i = 1; i < n; i++) {
            score[i] = score[i - 1] + nums[i];
        }
    }

    public int sumRange(int left, int right) {

        if (left == 0) {
            return score[right];
        }

        return score[right] - score[left - 1];
    }
}