class Solution {

    boolean isSourceMatchingWithTarget(
        HashMap<Character, Integer> sourceMap, HashMap<Character, Integer> targetMap
    ) {
        for(Map.Entry<Character, Integer> entry : targetMap.entrySet()) {
            Character targetKey = entry.getKey();
            Integer targetValue = entry.getValue();
            
            if(!sourceMap.containsKey(targetKey) || sourceMap.get(targetKey) < targetValue) {
                return false;
            }
        }

        return true;
    }

    public String minWindow(String s, String t) {
        if(t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> targetMap = new HashMap<>();
        HashMap<Character, Integer> sourceMap = new HashMap<>();
        int left = 0;
        int right = 0;
        String ans = "";
        int minSubsStrLen = Integer.MAX_VALUE;

        for(int i = 0; i < t.length(); i++) {
            targetMap.put(t.charAt(i), targetMap.getOrDefault(t.charAt(i), 0) + 1);
        }

        while(left < s.length() && right < s.length()) {
            char currentChar = s.charAt(right);

            if(!targetMap.containsKey(currentChar)) {
                right++;
                continue;
            }

            sourceMap.put(currentChar, sourceMap.getOrDefault(currentChar, 0) + 1);

            while(isSourceMatchingWithTarget(sourceMap, targetMap)) {
                int subsStrLength = right - left + 1;

                if(subsStrLength < minSubsStrLen) {
                    ans = s.substring(left, right + 1);
                    minSubsStrLen = subsStrLength;
                }

                char currentLeftChar = s.charAt(left);
                sourceMap.computeIfPresent(currentLeftChar, (key, val) -> val - 1);
                left++;
            }

            right++;
        }

        return ans;
    }
}
