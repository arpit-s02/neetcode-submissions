class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> anagrams = new HashMap<>();

        for(String word : strs) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedWord = new String(chars);

            anagrams.computeIfAbsent(
                sortedWord,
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
