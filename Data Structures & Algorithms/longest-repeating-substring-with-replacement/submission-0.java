class Solution {
    boolean isReplacable(int mostFreqCount, int strLength, int k) {
        return (strLength - mostFreqCount) <= k;
    }

    int getMostFreqCount(int[] freq) {
        int result = 0;

        for(int count : freq) {
            result = Math.max(result, count);
        }

        return result;
    }

    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxSubstrLength = 0;
        int left = 0;
        int right = 0;

        while(left < s.length() && right < s.length()) {
            freq[s.charAt(right) - 'A']++;
            int subStrLength = right - left + 1;
            int mostFreqCount = getMostFreqCount(freq);

            while(left < right && !isReplacable(mostFreqCount, subStrLength, k)) {
                freq[s.charAt(left) - 'A']--;
                left++;
                mostFreqCount = getMostFreqCount(freq);
                subStrLength = right - left + 1;
            }

            maxSubstrLength = Math.max(maxSubstrLength, subStrLength);
            right++;
        }

        return maxSubstrLength;
    }
}
