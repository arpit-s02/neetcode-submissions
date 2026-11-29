class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> mp = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            if(mp.get(s.charAt(i)) == null) {
                mp.put(s.charAt(i), 0);
            }

            if(mp.get(t.charAt(i)) == null) {
                mp.put(t.charAt(i), 0);
            }

            mp.put(s.charAt(i), mp.get(s.charAt(i)) + 1);
            mp.put(t.charAt(i), mp.get(t.charAt(i)) - 1);
        }

        for(Integer count : mp.values()) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
