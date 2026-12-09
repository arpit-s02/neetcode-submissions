class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> seen = new HashSet<>();
        int left = 0;
        int right = 0;
        int ans = 0;

        while(left < s.length() && right < s.length()) {
            while(right < s.length() && !seen.contains(s.charAt(right))) {
                ans = Math.max(ans, right - left + 1);
                seen.add(s.charAt(right));
                right++;
            }

            while(right < s.length() && seen.contains(s.charAt(right))) {
                seen.remove(s.charAt(left));
                left++;
            }
        }

        return ans;
    }
}
