class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length - 1;
        int max = 0;
        while(start < end){
            int h1 = heights[start];
            int h2 = heights[end];
            int len = end - start;
            int breadth = (h1 > h2) ? h2 : h1;
            max = Math.max(max,len*breadth);
            if(h1 <= h2){
                start++;
            }
            else{
                end--;
            }

        }
        return max;
    }
}
