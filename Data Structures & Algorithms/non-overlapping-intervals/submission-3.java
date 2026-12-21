class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);

        int max = 0;
        int end = -50001;

        for(int[] interval : intervals){
            int left = interval[0];
            int right = interval[1];
            if(left < end){
                max++;
            }else{
                end = right;
            }
        }

        return max;
    }
}
