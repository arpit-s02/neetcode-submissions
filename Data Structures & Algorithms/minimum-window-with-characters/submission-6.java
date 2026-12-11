class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> targetMap = new HashMap<>();
        HashMap<Character, Integer> sourceMap = new HashMap<>();
        int left = 0;
        int right = 0;
        int minSubsStrLen = Integer.MAX_VALUE;
        int start = 0;
        int end = -1;

        for(int i = 0; i < t.length(); i++) {
            targetMap.put(t.charAt(i), targetMap.getOrDefault(t.charAt(i), 0) + 1);
        }

        int requiredMatches = targetMap.size();
        int matches = 0;

        while(left < s.length() && right < s.length()) {
            char currentChar = s.charAt(right);

            if(!targetMap.containsKey(currentChar)) {
                right++;
                continue;
            }

            sourceMap.put(currentChar, sourceMap.getOrDefault(currentChar, 0) + 1);

            if(sourceMap.get(currentChar).intValue() == targetMap.get(currentChar).intValue()) {
                matches++;
            }

            while(matches == requiredMatches) {
                int subsStrLength = right - left + 1;

                if(subsStrLength < minSubsStrLen) {
                    minSubsStrLen = subsStrLength;
                    start = left;
                    end = right;
                }

                char currentLeftChar = s.charAt(left);

                if(sourceMap.containsKey(currentLeftChar) && sourceMap.get(currentLeftChar).intValue() == targetMap.get(currentLeftChar).intValue()) {
                    matches--;
                }

                sourceMap.computeIfPresent(currentLeftChar, (key, val) -> val - 1);
                left++;
            }

            right++;
        }


        return end == -1 
            ? ""
            : s.substring(start, end + 1);
    }
}
