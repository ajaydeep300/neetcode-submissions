class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> ret = new ArrayList<>();

        for(int[] interval : intervals){
            if(newInterval == null || interval[1] < newInterval[0]){
                ret.add(interval);
            }else if( interval[0] > newInterval[1]){
                ret.add(newInterval);
                ret.add(interval);
                newInterval = null;
            } else{
                newInterval[0] = Math.min(newInterval[0],interval[0]);
                newInterval[1] = Math.max(newInterval[1], interval[1]);
            }
        }
        if(newInterval != null){
            ret.add(newInterval);
        }

        return ret.toArray(new int[ret.size()][2]);
    }
}
