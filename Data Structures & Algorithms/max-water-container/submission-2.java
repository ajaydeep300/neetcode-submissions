class Solution {
    public int maxArea(int[] heights) {
        int max = Integer.MIN_VALUE;
        int start = 0;
        int end = heights.length - 1;

        while(start < end){
            int height = Math.min(heights[end], heights[start]);
            max = Math.max(max, height * (end - start));
            if(heights[end] < heights[start]){
                end--;
            }
            else{
                start++;
            }
        }
        return max;
    }
}
