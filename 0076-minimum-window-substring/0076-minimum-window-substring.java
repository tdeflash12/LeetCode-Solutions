
class Solution {
    public String minWindow(String s, String t) {

        if (s.length() == 0 || t.length() == 0) {
            return "";
        }

        // Frequency map for characters in t
        int[] freq = new int[128];

        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0, right = 0;
        int required = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {

            char r = s.charAt(right);

            // Include the right character
            if (freq[r] > 0) {
                required--;
            }

            freq[r]--;
            right++;

            // All required characters are found
            while (required == 0) {

                // Update minimum window
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                // Remove left character
                char l = s.charAt(left);

                freq[l]++;

                // Check if removing it makes window invalid
                if (freq[l] > 0) {
                    required++;
                }

                left++;
            }
        }

        // Return minimum substring
        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
