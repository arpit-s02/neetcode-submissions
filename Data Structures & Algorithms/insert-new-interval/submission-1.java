class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int index = 0;
        int[] additionalInterval = newInterval;

        while(index < intervals.length && intervals[index][1] < additionalInterval[0]) {
            result.add(intervals[index]);
            index++;
        }

        while(index < intervals.length && intervals[index][0] <= additionalInterval[1]) {
            additionalInterval[0] = Math.min(intervals[index][0], additionalInterval[0]);
            additionalInterval[1] = Math.max(intervals[index][1], additionalInterval[1]);
            index++;
        }

        result.add(additionalInterval);

        while(index < intervals.length) {
            result.add(intervals[index]);
            index++;
        }

        return result.toArray(new int[result.size()][]);
    }
}
