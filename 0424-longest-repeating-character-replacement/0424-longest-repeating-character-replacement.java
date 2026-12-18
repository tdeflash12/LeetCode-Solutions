
class Solution {

    // Find the maximum frequency in the frequency array
    int find(int[] a) {
        int maximum = -1;

        for (int i = 0; i < 256; i++) {
            maximum = Math.max(maximum, a[i]);
        }

        return maximum;
    }

    public int characterReplacement(String s, int k) {

        int n = s.length();

        int[] f = new int[256];

        int low = 0;
        int res = 0;

        for (int high = 0; high < n; high++) {

            // Increase frequency of current character
            f[s.charAt(high)]++;

            // Find maximum character frequency
            int maxcnt = find(f);

            int len = high - low + 1;
            int diff = len - maxcnt;

            // Shrink window if replacements exceed k
            while (diff > k) {

                f[s.charAt(low)]--;
                low++;

                maxcnt = find(f);

                len = high - low + 1;
                diff = len - maxcnt;
            }

            // Update maximum window length
            len = high - low + 1;
            res = Math.max(res, len);
        }

        return res;
    }
}
