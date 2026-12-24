class Solution {
    public int maxProduct(int[] a) {
        int n = a.length;
        int minending = a[0];
        int maxending = a[0];
        int res = a[0];

        for (int i = 1; i < n; i++) {
            int v1 = a[i];             // Start a new subarray
            int v2 = minending * a[i];  // Extend previous minimum
            int v3 = maxending * a[i];  // Extend previous maximum

            maxending = Math.max(v1, Math.max(v2, v3));
            minending = Math.min(v1, Math.min(v2, v3));

            res = Math.max(res, maxending);
        }

        return res;
    }
}