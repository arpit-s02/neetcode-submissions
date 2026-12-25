/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> a.start - b.start);
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        int rooms = 0;

        for(Interval interval : intervals) {
            while(!endTimes.isEmpty() && interval.start >= endTimes.peek()) {
                endTimes.poll();
            }

            if(endTimes.size() == rooms) {
                rooms++;
            }

            endTimes.add(interval.end);
        }

        return rooms;
    }
}
