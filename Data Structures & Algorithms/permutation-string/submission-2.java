class Solution {
    public int getMatchingCounts(int[] charMap1, int[] charMap2) {
        int matches = 0;

        for(int i = 0; i < 26; i++) {
            if(charMap1[i] == charMap2[i]) {
                matches++;;
            }
        }

        return matches;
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
        int[] charMapS2 = getCharMap(s2, left, right);
        int matchingCounts = getMatchingCounts(charMapS1, charMapS2);

        while(right < s2.length()) {
            if(matchingCounts == 26) {
                return true;
            }

            int leftIndex = s2.charAt(left) - 'a';

            if(charMapS1[leftIndex] == charMapS2[leftIndex]) {
                matchingCounts--;
            }

            charMapS2[leftIndex]--;

            if(charMapS1[leftIndex] == charMapS2[leftIndex]) {
                matchingCounts++;
            }

            left++;
            right++;

            if(right >= s2.length()) return false;

            int rightIndex = s2.charAt(right) - 'a';

            if(charMapS1[rightIndex] == charMapS2[rightIndex]) {
                matchingCounts--;
            }

            charMapS2[rightIndex]++;

            if(charMapS1[rightIndex] == charMapS2[rightIndex]) {
                matchingCounts++;
            }
        }

        return false;
    }
}
