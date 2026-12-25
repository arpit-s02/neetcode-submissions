class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        if(intervals.length == 0) {
            int[][] result = new int[1][];
            result[0] = newInterval;
            return result;
        }

        int[] prev = new int[2];
        int[] curr = new int[2];
        List<int[]> result = new ArrayList<>();
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        for(int i = 0; i < intervals.length; i++) {
            minHeap.add(intervals[i]);
        }

        minHeap.add(newInterval);

        while(!minHeap.isEmpty()) {
            curr = minHeap.poll();

            if(curr[0] <= prev[1]) {
                curr = new int[]{Math.min(prev[0], curr[0]), Math.max(prev[1], curr[1])};
            }

            if(minHeap.isEmpty() || minHeap.peek()[0] > curr[1]) {
                result.add(curr);
            }

            prev = curr;
        }

        return result.toArray(new int[result.size()][]);
    }
}
