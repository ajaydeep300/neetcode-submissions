class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[] result = new int[queries.length];
        int index = 0;
        for(int q : queries){
            int cur = -1;
            for(int[] interval : intervals){
                int left = interval[0];
                int right = interval[1];
                if(left <= q && q <= right){
                    if(cur == -1 || right - left + 1 < cur){
                        cur = right - left + 1;
                    }
                }
            }

            result[index] = cur;
            index++;
        }

        return result;
    }
}
