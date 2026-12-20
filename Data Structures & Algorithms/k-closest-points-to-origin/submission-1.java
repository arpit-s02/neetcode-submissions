class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> (b[0] * b[0] + b[1] * b[1]) - (a[0] * a[0] + a[1] * a[1])
        );
        int[][] result = new int[k][2];

        for(int i = 0; i < points.length; i++) {
            maxHeap.add(points[i]);

            if(maxHeap.size() > k) {
                maxHeap.poll();
            }
        }

        int i = 0;
        while(!maxHeap.isEmpty()) {
            result[i] = maxHeap.poll();
            i++;
        }

        return result;
    }
}
