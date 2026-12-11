class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        if(nums[0] <= nums[nums.length - 1]) {
            return nums[0];
        }

        while(start <= end) {
            int mid = start + (end - start) / 2;

            int nextIndex = (mid + 1) % nums.length;

            if(nums[mid] > nums[nextIndex]) {
                return nums[nextIndex];
            }

            if(nums[mid] > nums[nums.length - 1]) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return -1;
    }
}
