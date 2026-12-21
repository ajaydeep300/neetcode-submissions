class Solution {
    public int trap(int[] height) {
        int result = 0;
        int start = 0;
        int end = height.length - 1;
        int sHeight = height[0];
        int eHeight = height[end];

        while(start < end){
            if(sHeight < eHeight){
                start++;
                sHeight = Math.max(sHeight, height[start]);
                result += sHeight - height[start];
            }
            else{
                end--;
                eHeight =  Math.max(eHeight,height[end]);
                result += eHeight - height[end];
            }
        }

        return result;
    }
}
