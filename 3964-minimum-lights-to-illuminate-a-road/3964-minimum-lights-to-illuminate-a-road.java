
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                ans++;

                // Install an additional bulb at i + 1
                int pos = Math.min(i + 1, n - 1);

                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                diff[l]++;
                diff[r + 1]--;
                
                // Update current coverage immediately
                active++;
            }
        }

        return ans;
    }
}
