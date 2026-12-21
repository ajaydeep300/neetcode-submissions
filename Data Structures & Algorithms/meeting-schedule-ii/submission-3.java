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
        if(intervals.size() == 0){
            return 0;
        }
        if(intervals.size() == 1){
            return 1;
        }   
        int[] startTime = new int[intervals.size()];
        int[] endTime = new int[intervals.size()];

        for(int i = 0 ; i < intervals.size(); i++){
            startTime[i] = intervals.get(i).start;
            endTime[i] = intervals.get(i).end;
        }

        Arrays.sort(startTime);
        Arrays.sort(endTime);

        int result = 0;
        int count = 0;
        int i = 0;
        int j = 0;
        while(i < startTime.length){
            if(startTime[i] < endTime[j]){
                i++;
                count++;
            }else{
                j++;
                count--;
            }

            result = Math.max(result, count);
        }

        return result;
    }
}
