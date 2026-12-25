class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int[] prev = new int[2];
        int[] curr = new int[2];

        for(int i = 0; i < intervals.length; i++) {
            curr = intervals[i];

            if(curr[0] <= prev[1]) {
                curr[0] = Math.min(prev[0], curr[0]);
                curr[1] = Math.max(prev[1], curr[1]);
            }

            if(i == intervals.length - 1 || intervals[i + 1][0] > curr[1]) {
                result.add(curr);
            }

            prev = curr;
        }

        return result.toArray(new int[result.size()][]);
    }
}
