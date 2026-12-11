class Solution {
    public boolean haveSameCharCounts(int[] charMap1, int[] charMap2) {
        for(int i = 0; i < 26; i++) {
            if(charMap1[i] != charMap2[i]) {
                return false;
            }
        }

        return true;
    }

    public int[] getCharMap(String str, int start, int end) {
        int[] charMap = new int[26];

        for(int i = start; i <= end; i++) {
            int index = str.charAt(i) - 'a';
            charMap[index]++;
        }

        return charMap;
    }
    
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        int left = 0;
        int right = s1.length() - 1;
        int[] charMapS1 = getCharMap(s1, 0, s1.length() - 1);
        int[] charMapS2 = getCharMap(s2, left, right - 1);

        while(right < s2.length()) {
            charMapS2[s2.charAt(right) - 'a']++;
            
            if(haveSameCharCounts(charMapS1, charMapS2)) {
                return true;
            }

            charMapS2[s2.charAt(left) - 'a']--;
            left++;
            right++;
        }

        return false;
    }
}
