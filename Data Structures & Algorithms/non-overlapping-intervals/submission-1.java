class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(
            intervals,
            (a, b) -> {
                if(a[1] == b[1]) {
                    return a[0] - b[0];
                }

                return a[1] - b[1];
            }
        );

        int prev = -1;
        int ans = 0;

        for(int i = 0; i < intervals.length; i++) {
            if(prev >= 0 && intervals[i][0] < intervals[prev][1]) {
                ans++;
                continue;
            }

            prev = i;
        }

        return ans;
    }
}
