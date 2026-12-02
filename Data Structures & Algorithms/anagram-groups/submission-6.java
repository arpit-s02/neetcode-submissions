class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> anagrams = new HashMap<>();

        for(String word : strs) {
            List<Integer> charCount = new ArrayList<>();

            for(int i = 0; i < 26; i++) {
                charCount.add(0);
            }

            for(int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                charCount.set(index, charCount.get(index) + 1);
            }

            anagrams.computeIfAbsent(
                charCount.toString(),
                k -> new ArrayList<String>()
            )
            .add(word);
        }

        for(List<String> anagramList : anagrams.values()) {
            result.add(anagramList);
        }

        return result;
    }
}
