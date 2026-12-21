class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        Stack<int[]> stack = new Stack<>();

        for(int i = 0; i < heights.length; i++){
            int startIndex = i;
            while(!stack.isEmpty() && stack.peek()[1] > heights[i]){
                int[] point = stack.pop();
                int index = point[0];
                int height = point[1];
                maxArea = Math.max(maxArea, height * (i - index));
                startIndex = index;
            }

            stack.push(new int[] {startIndex, heights[i]});
        }

        for(int[] val : stack){
            int index = val[0];
            int height = val[1];

            maxArea = Math.max(maxArea,height * (heights.length - index));
        }

        return maxArea;
    }
}
