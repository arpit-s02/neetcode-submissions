class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int[] curr = intervals[0];

        for(int i = 0; i < intervals.length; i++) {
            if(intervals[i][0] > curr[1]) {
                curr = intervals[i];
            }
            else {
                curr[0] = Math.min(intervals[i][0], curr[0]);
                curr[1] = Math.max(intervals[i][1], curr[1]);
            }

            if(i == intervals.length - 1 || intervals[i + 1][0] > curr[1]) {
                result.add(curr);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
