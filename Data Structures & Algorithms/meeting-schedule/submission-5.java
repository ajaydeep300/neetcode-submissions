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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.size() <= 1){
            return true;
        }
        Collections.sort(intervals, (a,b) -> a.start - b.start);
        int start = intervals.get(0).start;
        int end = intervals.get(0).end;

        for(int i = 1; i < intervals.size(); i++){
            int left = intervals.get(i).start;
            int right = intervals.get(i).end;
            if(left < end){
                return false;
            }
            else{
                end = Math.max(right, end);
            }
        }
        return true;
    }
}
