class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2, nums1);
        }

        int len1 = nums1.length;
        int len2 = nums2.length;

        int total = len1 + len2;
        int half = (total+1) / 2;

        int left = 0;
        int right = len1;
        while(left <= right){

            int midA = (right + left) / 2;

            int midB = half - midA;

            int Aleft = midA > 0 ? nums1[midA - 1] : Integer.MIN_VALUE;
            int Aright = midA < len1 ? nums1[midA] : Integer.MAX_VALUE;
            int Bleft = midB > 0 ? nums2[midB - 1] : Integer.MIN_VALUE;
            int Bright = midB < len2 ? nums2[midB] : Integer.MAX_VALUE;
            

            // partition is correct
            if(Aleft <= Bright && Bleft <= Aright){
                // odd
                if(total % 2 == 1){
                    return Math.max(Aleft,Bleft);
                }
                // even
                return (Math.max(Aleft,Bleft) + Math.min(Aright, Bright)) / 2.0;
            }
            else if(Aleft > Bright){
                right = midA - 1;
            }
            else{
                left = midA + 1;
            }
        }
        return -1;
    }
}
