class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b) -> (a[0] - b[0]));
        int start = intervals[0][0];
        int end = intervals[0][1];

        List<int[]> list = new ArrayList<>();
        for(int[] i : intervals){
            if(i[0] <= end){
                end = Math.max(end, i[1]);
            }else{
                list.add(new int[] {start, end});
                start = i[0];
                end = i[1];
            }
        }
        list.add(new int[] {start,end});

        return list.toArray(new int[list.size()][2]);
    }
}



