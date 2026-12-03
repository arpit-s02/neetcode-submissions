class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> uniqueVal = new HashSet<>();
        int maxCount = 0;

        for(int num : nums) {
            uniqueVal.add(num);
        }

        for(int num : nums) {
            boolean isBeginning = !uniqueVal.contains(num - 1);

            if(!isBeginning) {
                maxCount = Math.max(1, maxCount);
                continue;
            }

            int nextNum = num + 1;
            int count = 1;

            while(uniqueVal.contains(nextNum)) {
                count++;
                nextNum++;
            }

            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}
