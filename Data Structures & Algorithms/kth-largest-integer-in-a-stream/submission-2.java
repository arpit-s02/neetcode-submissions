class KthLargest {
    PriorityQueue<Integer> pq;
    int k;

    public KthLargest(int k, int[] nums) {
        pq = new PriorityQueue<>();
        this.k = k;

        for(int i = 0; i < nums.length; i++) {
            if(i < k) {
                pq.add(nums[i]);
                continue;
            }

            if(nums[i] > pq.peek()) {
                pq.remove();
                pq.add(nums[i]);
            }
        }
    }
    
    public int add(int val) {
        if(pq.size() < k) {
            pq.add(val);
        }

        else if(val > pq.peek()) {
            pq.remove();
            pq.add(val);
        }

        return pq.peek();
    }
}
