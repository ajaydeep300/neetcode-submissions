class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            int[] temp = nums1;
            nums1 = nums2;
            nums2 = temp;
        }

        int len1 = nums1.length;
        int len2 = nums2.length;
        int left = 0;
        int right = len1;



        int total = len1 + len2;
        int half = (total+1) / 2;


        while(left <= right){
            int mid1 = left + (right - left)/2;
            int mid2 = half - mid1;

            int aleft = mid1 > 0 ? nums1[mid1 - 1] : Integer.MIN_VALUE;
            int aright = mid1 < len1 ? nums1[mid1] : Integer.MAX_VALUE;
            int bleft = mid2 > 0 ? nums2[mid2 - 1] : Integer.MIN_VALUE;
            int bright = mid2 < len2 ? nums2[mid2] : Integer.MAX_VALUE;

            //partition is correct
            if(aleft <= bright && bleft <= aright){
                // odd
                if(total % 2 != 0){
                    return Math.max(bleft, aleft);
                }
                //even
                return (Math.max(aleft,bleft) + Math.min(aright,bright) ) / 2.0;
            }
            else if(aleft > bright){
                right = mid1 - 1;
            }
            else{
                left = mid1 + 1; 
            }
        }
        return -1;
    }
}
