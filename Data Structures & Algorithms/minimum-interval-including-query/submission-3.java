class Query {
    int time;
    int index;

    Query(int time, int index) {
        this.time = time;
        this.index = index;
    }
}

class Interval {
    int start;
    int end;
    int length;

    Interval(int start, int end, int length) {
        this.start = start;
        this.end = end;
        this.length = length;
    }
}

class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        List<Interval> intervalList = new ArrayList<>();
        List<Query> queryList = new ArrayList<>();
        PriorityQueue<Interval> minHeap = new PriorityQueue<>((a, b) -> {
            if(a.length == b.length) {
                return Integer.compare(a.end, b.end);
            }

            return Integer.compare(a.length, b.length);
        });

        for(int[] interval : intervals) {
            intervalList.add(new Interval(interval[0], interval[1], interval[1] - interval[0] + 1));
        }

        for(int i = 0; i < queries.length; i++) {
            queryList.add(new Query(queries[i], i));
        }

        intervalList.sort((a, b) -> Integer.compare(a.start, b.start));
        queryList.sort((a, b) -> Integer.compare(a.time, b.time));

        int intervalIdx = 0;
        int intervalsLength = intervalList.size();
        int[] result = new int[queries.length];

        for(Query query : queryList) {
            while(intervalIdx < intervalsLength && intervalList.get(intervalIdx).start <= query.time) {
                minHeap.add(intervalList.get(intervalIdx));
                intervalIdx++;
            }

            while(!minHeap.isEmpty() && !(query.time >= minHeap.peek().start && query.time <= minHeap.peek().end)) {
                minHeap.poll();
            }

            result[query.index] = !minHeap.isEmpty()
                ? minHeap.peek().length
                : -1;
        }

        return result;
    }
}
