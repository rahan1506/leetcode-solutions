class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int left = 0;
        int maxLen = 0;
        int maxFreq = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            arr[ch - 'A']++;
            maxFreq = Math.max(maxFreq, arr[ch - 'A']);

            while ((right - left + 1) - maxFreq > k) {
                char temp = s.charAt(left);
                arr[temp - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}