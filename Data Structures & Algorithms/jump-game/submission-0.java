class Solution {
    public boolean canJump(int[] nums) {
        int target = nums.length - 1;

        for(int i = nums.length - 2; i >= 0; i--) {
            int distance = target - i;
            target = nums[i] >= distance
                ? i
                : target;
        }

        return target == 0;
    }
}
