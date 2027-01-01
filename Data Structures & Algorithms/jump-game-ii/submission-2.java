class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int left = 0;
        int right = 0;

        while(right < nums.length - 1) {
            jumps++;
            int farthest = left;

            for(int i = left; i <= right; i++) {
                farthest = Math.max(farthest, i + nums[i]);
            }

            left = right + 1;
            right = farthest;
        }

        return jumps;
    }
}
