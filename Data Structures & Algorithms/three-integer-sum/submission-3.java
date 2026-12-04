class Solution {
    void twoSum(int start, int end, int[] nums, int current, List<List<Integer>> result) {
        int target = 0 - current;

        while(start < end) {
            int sum = nums[start] + nums[end];
            if(sum == target) {
                result.add(new ArrayList(List.of(current, nums[start], nums[end])));
                
                start++;
                end--;

                while(start < end && nums[start] == nums[start - 1]) {
                    start++;
                }

                while(end > start && nums[end] == nums[end + 1]) {
                    end--;
                }
            }
            else if(sum < target) {
                start++;

                while(start < end && nums[start] == nums[start - 1]) {
                    start++;
                }
            }
            else {
                end--;

                while(end > start && nums[end] == nums[end + 1]) {
                    end--;
                }
            }
        }
    }

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            if(nums[i] > 0) {
                break;
            }

            twoSum(i + 1, nums.length - 1, nums, nums[i], result);
        }

        return result;
    }
}
