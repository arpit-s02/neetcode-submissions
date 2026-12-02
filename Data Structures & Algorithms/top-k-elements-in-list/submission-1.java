class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        int[] result = new int[k];

        for(int j = 0; j < nums.length; j++) {
            freq.putIfAbsent(nums[j], 0);
            freq.put(nums[j], freq.get(nums[j]) + 1);
        }

        List<Map.Entry<Integer, Integer>> entries = new ArrayList(freq.entrySet());
        entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        int idx = 0;
        for(Map.Entry<Integer, Integer> entry : entries) {
            int key = entry.getKey();

            result[idx] = key;
            idx++;
            if(idx >= k) break;
        }

        return result;
    }
}
