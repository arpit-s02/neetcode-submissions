class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> seen = new HashMap<>();
        int left = 0;
        int right = 0;
        int ans = 0;

        while(left < s.length() && right < s.length()) {
            if(seen.containsKey(s.charAt(right)) && seen.get(s.charAt(right)) >= left) {
                left = seen.get(s.charAt(right)) + 1;
            }

            ans = Math.max(ans, right - left + 1);
            seen.put(s.charAt(right), right);
            right++;
        }

        return ans;
    }
}
