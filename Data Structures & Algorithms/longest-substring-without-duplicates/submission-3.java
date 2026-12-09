class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> seen = new HashMap<>();
        int left = 0;
        int right = 0;
        int ans = 0;

        while(left < s.length() && right < s.length()) {
            while(
                right < s.length() && 
                (!seen.containsKey(s.charAt(right)) || seen.get(s.charAt(right)) < left)
            ) {
                ans = Math.max(ans, right - left + 1);
                seen.put(s.charAt(right), right);
                right++;
            }

            if(right < s.length() && seen.containsKey(s.charAt(right))) {
                left = seen.get(s.charAt(right)) + 1;
                seen.remove(s.charAt(right));
            }
        }

        return ans;
    }
}
