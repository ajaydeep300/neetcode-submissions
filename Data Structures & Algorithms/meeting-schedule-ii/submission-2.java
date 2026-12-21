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
        if(intervals.size() < 1){
            return 0;
        }
        if(intervals.size() == 1){
            return 1;
        }
        Collections.sort(intervals, (a,b) -> (Integer.compare(a.start,b.start)));
        PriorityQueue<Integer> heap =new PriorityQueue<>();

        for(Interval i : intervals){
            if(!heap.isEmpty() && heap.peek() <= i.start){
                heap.poll();
            }
            heap.offer(i.end);
        }
        return heap.size();
    }
}
