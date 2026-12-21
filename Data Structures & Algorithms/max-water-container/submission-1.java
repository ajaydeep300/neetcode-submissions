class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length - 1;
        int max = Integer.MIN_VALUE;
        while(start < end){
            int height = 0;
            int len = 0;
            if(heights[start] <= heights[end]){
                height = heights[start];
                len = end - start;
                start++;
            }else{
                height = heights[end];
                len = end - start;
                end--;
            }
            max = Math.max(max, height * len);
        }
        return max;
    }
}
