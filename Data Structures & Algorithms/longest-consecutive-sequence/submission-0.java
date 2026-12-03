class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int count = 1;
        int maxCount = 1;
        Arrays.sort(nums);

        for(int i = 1; i < nums.length; i++) {
            int difference = nums[i] - nums[i - 1];

            if (difference == 1) {
                count++;
            } else if (difference > 1) {
                count = 1;
            }

            maxCount = count > maxCount ? count : maxCount;
        }

        return maxCount;
    }
}
