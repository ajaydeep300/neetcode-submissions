class Solution {
    public int trap(int[] height) {
        int ret = 0;
        int start = 0;
        int end = height.length - 1;
        int sh = height[start];
        int eh = height[end];
        while(start < end){
            if(sh < eh){
                start++;
                sh = Math.max(sh, height[start]);
                ret += sh - height[start];
            }
            else{
                end--;
                eh = Math.max(eh, height[end]);
                ret += eh - height[end];
            }
        }

        return ret;
    }
}
