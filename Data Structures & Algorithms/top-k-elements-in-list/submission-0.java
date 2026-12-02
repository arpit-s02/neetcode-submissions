class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Set<Integer> mostFrequents = new HashSet<>();
        int[] result = new int[k];

        for(int i = 0; i < k; i++) {
            HashMap<Integer, Integer> freq = new HashMap<>();
            int maxFreq = -1;
            int num = -1;

            for(int j = 0; j < nums.length; j++) {
                if(mostFrequents.contains(nums[j])) {
                    continue;
                }

                freq.putIfAbsent(nums[j], 0);
                freq.put(nums[j], freq.get(nums[j]) + 1);

                if(freq.get(nums[j]) > maxFreq) {
                    maxFreq = freq.get(nums[j]);
                    num = nums[j];
                }
            }

            mostFrequents.add(num);
        }

        int idx = 0;
        for(Integer value : mostFrequents) {
            result[idx] = value;
            idx++;
        }

        return result;
    }
}
