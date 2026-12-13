class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<List<Integer>> deque = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];
        int resultIdx = 0;
        int idx = 0;

        while(idx < k) {
            while(!deque.isEmpty() && deque.peekLast().get(0) <= nums[idx]) {
                deque.pollLast();
            }

            deque.addLast(new ArrayList<>(List.of(nums[idx], idx)));
            idx++;
        }

        result[resultIdx] = deque.peekFirst().get(0);
        resultIdx++;

        while(idx < nums.length) {
            if(deque.peekFirst().get(1) <= idx - k) {
                deque.pollFirst();
            }

            while(!deque.isEmpty() && deque.peekLast().get(0) <= nums[idx]) {
                deque.pollLast();
            }

            deque.addLast(new ArrayList<>(List.of(nums[idx], idx)));

            result[resultIdx] = deque.peekFirst().get(0);
            resultIdx++;
            idx++;
        }

        return result;
    }
}
