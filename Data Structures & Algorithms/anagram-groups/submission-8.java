class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> anagrams = new HashMap<>();

        for(String word : strs) {
            int[] charCount = new int[26];

            for(int i = 0; i < word.length(); i++) {
                int index = word.charAt(i) - 'a';
                charCount[index]++;
            }

            anagrams.computeIfAbsent(
                Arrays.toString(charCount),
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
