class Solution {
    public int maximumSum(int[] a) {
        int n = a.length;

        int noDel = a[0];               // Maximum sum without deletion
        int oneDel = Integer.MIN_VALUE;   // Maximum sum with one deletion
        int res = a[0];                   // Overall maximum sum

        for (int i = 1; i < n; i++) {
            int prevNoDel = noDel;

            // Case 1: Delete the current element
            // Case 2: Keep the current element after a previous deletion
            if (oneDel == Integer.MIN_VALUE) {
                oneDel = prevNoDel;
            } else {
                oneDel = Math.max(prevNoDel, oneDel + a[i]);
            }

            // Start a new subarray or extend the previous one
            noDel = Math.max(a[i], prevNoDel + a[i]);

            // Update the final answer
            res = Math.max(res, Math.max(noDel, oneDel));
        }

        return res;
    }
}