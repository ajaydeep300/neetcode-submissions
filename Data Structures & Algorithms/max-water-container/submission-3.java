class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int start = 0;
        int end = heights.length - 1;

        while(start < end){
            int h1 = heights[start];
            int h2 = heights[end];
            if(h1 < h2){
                max = Math.max(max, (end - start) * h1);
                start++;
            }
            else{
                max = Math.max(max, (end - start) * h2);
                end--;
            }
        }
        return max;
    }
}
