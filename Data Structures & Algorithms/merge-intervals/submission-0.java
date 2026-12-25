class Solution {
    public int[][] merge(int[][] intervals) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();

        for(int i = 0; i < intervals.length; i++) {
            minHeap.add(intervals[i]);
        }

        int[] prev = new int[2];
        int[] curr = new int[2];

        while(!minHeap.isEmpty()) {
            curr = minHeap.poll();

            if(curr[0] <= prev[1]) {
                curr[0] = Math.min(prev[0], curr[0]);
                curr[1] = Math.max(prev[1], curr[1]);
            }

            if(minHeap.isEmpty() || minHeap.peek()[0] > curr[1]) {
                result.add(curr);
            }

            prev = curr;
        }

        return result.toArray(new int[result.size()][]);
    }
}
