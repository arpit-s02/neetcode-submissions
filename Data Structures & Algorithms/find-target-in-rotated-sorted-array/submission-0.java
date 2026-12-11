class Solution {
    public int findMinIndex(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        if(nums[0] <= nums[nums.length - 1]) {
            return 0;
        }

        while(start <= end) {
            int mid = start + (end - start) / 2;

            int nextIndex = (mid + 1) % nums.length;

            if(nums[mid] > nums[nextIndex]) {
                return nextIndex;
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

    public int findTargetIndex(int[] nums, int start, int end, int target) {
        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(nums[mid] == target) {
                return mid;
            }

            if(nums[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return -1;
    }

    public int search(int[] nums, int target) {
        int minIndex = findMinIndex(nums);

        if(minIndex == -1) return -1;

        if (minIndex == 0) {
            return findTargetIndex(nums, 0, nums.length - 1, target);
        }

        if(target >= nums[minIndex] && target <= nums[nums.length - 1]) {
            return findTargetIndex(nums, minIndex, nums.length - 1, target);
        }

        return findTargetIndex(nums, 0, minIndex - 1, target);
    }
}
